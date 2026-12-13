package h12;

import com.fasterxml.jackson.databind.JsonNode;
import h12.DataModel.Exam;
import h12.DataModel.Lecture;
import h12.DataModel.Lecturer;
import h12.DataModel.Module;
import h12.DataModel.Student;
import h12.DataModel.StudyProgram;
import org.mockito.Mockito;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSet;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * A {@link PeliCaN} database built from the {@code "database"} object of a JSON parameter set.
 *
 * <p>Format (missing keys are treated as empty lists, references are indices):
 * <pre>
 * "lecturers":     ["Dr. Henrik Aalto", ...]
 * "modules":       [{"name": ..., "credits": ..., "lectures": [{"name": ..., "lecturer": 0, "hours": ...}]}]
 * "studyPrograms": [{"name": ..., "modules": [0, 2]}]
 * "students":      [{"name": ..., "matnr": ..., "modules": [0], "exams": [{"name": ..., "module": 0, "grade": 1.3}]}]
 * </pre>
 * Every lecture is part of its module and of the database, every exam belongs to exactly one student
 * ({@link Student#addExam(Exam)} also sets {@link Exam#getStudent()}) and is part of the database.
 *
 * <p>The lists of this record are snapshots taken while building the database, so they are not affected by
 * modifications of the submission.
 *
 * @param database            the database
 * @param modules             the modules of the database, in JSON order
 * @param lectures            the lectures of the database, in JSON order
 * @param studyPrograms       the study programs of the database, in JSON order
 * @param studyProgramModules the modules of each study program
 * @param students            the students of the database, in JSON order
 * @param studentExams        the exams of each student
 */
public record PublicPeliCaNFixture(
    PeliCaN database,
    List<Module> modules,
    List<Lecture> lectures,
    List<StudyProgram> studyPrograms,
    List<List<Module>> studyProgramModules,
    List<Student> students,
    List<List<Exam>> studentExams
) {

    /**
     * Builds the database of the given parameter set.
     *
     * @param params the parameter set containing a {@code "database"} object
     * @return the fixture
     */
    public static PublicPeliCaNFixture of(JsonParameterSet params) {
        JsonNode node = params.getRootNode().get("database");

        List<Lecturer> lecturers = new ArrayList<>();
        for (JsonNode lecturerNode : array(node, "lecturers")) {
            String name = lecturerNode.asText();
            String email = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z]+", ".") + "@example.org";
            lecturers.add(new Lecturer(name, email));
        }

        List<Module> modules = new ArrayList<>();
        List<Lecture> lectures = new ArrayList<>();
        for (JsonNode moduleNode : array(node, "modules")) {
            Module module = new Module(moduleNode.get("name").asText(), moduleNode.get("credits").asInt(), new ArrayList<>());
            for (JsonNode lectureNode : array(moduleNode, "lectures")) {
                Lecture lecture = new Lecture(
                    lectureNode.get("name").asText(),
                    module,
                    lecturers.get(lectureNode.get("lecturer").asInt()),
                    lectureNode.get("hours").asInt()
                );
                module.getLectures().add(lecture);
                lectures.add(lecture);
            }
            modules.add(module);
        }

        List<StudyProgram> studyPrograms = new ArrayList<>();
        List<List<Module>> studyProgramModules = new ArrayList<>();
        for (JsonNode programNode : array(node, "studyPrograms")) {
            List<Module> programModules = new ArrayList<>();
            for (JsonNode index : array(programNode, "modules")) {
                programModules.add(modules.get(index.asInt()));
            }
            studyPrograms.add(new StudyProgram(programNode.get("name").asText(), programModules));
            studyProgramModules.add(List.copyOf(programModules));
        }

        List<Student> students = new ArrayList<>();
        List<List<Exam>> studentExams = new ArrayList<>();
        List<Exam> exams = new ArrayList<>();
        for (JsonNode studentNode : array(node, "students")) {
            Student student = new Student(studentNode.get("name").asText(), studentNode.get("matnr").asInt(), new ArrayList<>());
            for (JsonNode index : array(studentNode, "modules")) {
                student.enrollIn(modules.get(index.asInt()));
            }
            List<Exam> ownExams = new ArrayList<>();
            for (JsonNode examNode : array(studentNode, "exams")) {
                Exam exam = new Exam(
                    examNode.get("name").asText(),
                    (float) examNode.get("grade").asDouble(),
                    modules.get(examNode.get("module").asInt())
                );
                student.addExam(exam);
                ownExams.add(exam);
            }
            students.add(student);
            studentExams.add(List.copyOf(ownExams));
            exams.addAll(ownExams);
        }

        PeliCaN database = new PeliCaN();
        database.getLecturers().addAll(lecturers);
        database.getModules().addAll(modules);
        database.getLectures().addAll(lectures);
        database.getStudyPrograms().addAll(studyPrograms);
        database.getStudents().addAll(students);
        database.getExams().addAll(exams);

        return new PublicPeliCaNFixture(
            database,
            List.copyOf(modules),
            List.copyOf(lectures),
            List.copyOf(studyPrograms),
            List.copyOf(studyProgramModules),
            List.copyOf(students),
            List.copyOf(studentExams)
        );
    }

    /**
     * Returns the students with the given indices.
     *
     * @param indices the indices, as JSON array
     * @return the students
     */
    public List<Student> students(JsonNode indices) {
        List<Student> result = new ArrayList<>();
        for (JsonNode index : indices) {
            result.add(students.get(index.asInt()));
        }
        return result;
    }

    /**
     * Returns a Mockito spy of the database whose {@link PeliCaN#examsOf(Student)} returns the exams of the student in
     * this fixture, so that tests of methods that may use it do not depend on the submitted implementation of it.
     *
     * @return the spy
     */
    public PeliCaN databaseWithFixtureExamsOf() {
        PeliCaN spy = Mockito.spy(database);
        Mockito.doAnswer(invocation -> studentExams.get(students.indexOf(invocation.<Student>getArgument(0))).stream())
            .when(spy)
            .examsOf(Mockito.any());
        return spy;
    }

    /**
     * Describes the students of the database together with their modules.
     *
     * @return one description per student
     */
    public List<String> describeStudentsWithModules() {
        return students.stream().map(PublicTestUtils::describeWithModules).toList();
    }

    /**
     * Describes the students of the database together with their exams.
     *
     * @return one description per student
     */
    public List<String> describeStudentsWithExams() {
        return students.stream().map(PublicTestUtils::describeWithExams).toList();
    }

    private static Iterable<JsonNode> array(JsonNode node, String key) {
        JsonNode array = node.get(key);
        return array == null ? List.of() : array;
    }
}
