package h12;

import org.sourcegrade.jagr.api.rubric.Criterion;
import org.sourcegrade.jagr.api.rubric.GradeResult;
import org.sourcegrade.jagr.api.rubric.Grader;
import org.sourcegrade.jagr.api.rubric.JUnitTestRef;
import org.sourcegrade.jagr.api.rubric.Rubric;
import org.sourcegrade.jagr.api.rubric.RubricProvider;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSet;

import static org.tudalgo.algoutils.tutor.general.jagr.RubricUtils.criterion;
import static org.tudalgo.algoutils.tutor.general.jagr.RubricUtils.graderPrivateOnly;

public class H12_RubricProviderPublic implements RubricProvider {

    private static final Criterion H12_1_1 = Criterion.builder()
        .shortDescription("H12.1.1 | Wie viele Vorlesungen gibt es?")
        .addChildCriteria(
            criterion("Es wird das richtige Ergebnis zurückgegeben", 3,
                JUnitTestRef.ofMethod(() -> CountLecturesPublicTests.class
                    .getDeclaredMethod("testCountLectures", JsonParameterSet.class))),
            criterionPrivate("Es wurde kein Stream verwendet", -3),
            criterionPrivate("Es wurde Rekursion oder Iteration verwendet", -3)
        ).minPoints(0)
        .build();

    private static final Criterion H12_1_2 = Criterion.builder()
        .shortDescription("H12.1.2 | Welche Module kann man belegen?")
        .addChildCriteria(
            criterion("Es wird das richtige Ergebnis zurückgegeben", 3,
                JUnitTestRef.ofMethod(() -> ModulesOfPublicTests.class
                    .getDeclaredMethod("testModulesOf", JsonParameterSet.class))),
            criterionPrivate("Es wurde Rekursion oder Iteration verwendet", -3)
        ).minPoints(0)
        .build();

    private static final Criterion H12_1 = Criterion.builder()
        .shortDescription("H12.1 | Einfache Queries")
        .addChildCriteria(H12_1_1, H12_1_2)
        .build();

    private static final Criterion H12_2_1 = Criterion.builder()
        .shortDescription("H12.2.1 | Durchsuchen der Module")
        .addChildCriteria(
            criterion("Es werden genau die Studis zurückgegeben, die ein Modul belegen, dessen Name mit dem Präfix "
                    + "beginnt", 2,
                JUnitTestRef.ofMethod(() -> StudentsAttendingModuleStartingWithPublicTests.class
                    .getDeclaredMethod("testPrefix", JsonParameterSet.class))),
            criterionPrivate("Die Groß- und Kleinschreibung wird berücksichtigt", 1),
            criterionPrivate("Jeder Studi wird höchstens einmal zurückgegeben und bei leerem Präfix wird jedes Modul "
                + "akzeptiert", 1),
            criterionPrivate("Es wurde Rekursion oder Iteration verwendet", -4)
        ).minPoints(0)
        .build();

    private static final Criterion H12_2_2 = Criterion.builder()
        .shortDescription("H12.2.2 | Einserstudis")
        .addChildCriteria(
            criterion("Es werden genau die Studis zurückgegeben, die in mindestens einer Prüfung eine 1,x erzielt "
                    + "haben", 2,
                JUnitTestRef.ofMethod(() -> StudentsWithGradeInFirstRangePublicTests.class
                    .getDeclaredMethod("testFirstRange", JsonParameterSet.class))),
            criterionPrivate("Die Grenzfälle 1,0, 1,7 und 2,0 werden korrekt behandelt", 1),
            criterionPrivate("Jeder Studi wird höchstens einmal zurückgegeben", 1),
            criterionPrivate("Es wurde Rekursion oder Iteration verwendet", -4)
        ).minPoints(0)
        .build();

    private static final Criterion H12_2_3 = Criterion.builder()
        .shortDescription("H12.2.3 | Zusammenlegen von Streams")
        .addChildCriteria(
            criterionPrivate("Die hasNext Methode des Iterators wurde korrekt implementiert", 1),
            criterionPrivate("Die next Methode des Iterators wurde korrekt implementiert", 1),
            criterion("Die Methode zip gibt das korrekte Ergebnis zurück", 1,
                JUnitTestRef.ofMethod(() -> ZipPublicTests.class
                    .getDeclaredMethod("testZip", JsonParameterSet.class))),
            criterion("Die Methode studentNamesWithMatriculationNumbers gibt das korrekte Ergebnis zurück", 1,
                JUnitTestRef.ofMethod(() -> StudentNamesWithMatriculationNumbersPublicTests.class
                    .getDeclaredMethod("testStudentNamesWithMatriculationNumbers", JsonParameterSet.class))),
            criterionPrivate("Die Methode studentNamesWithMatriculationNumbers verwendet dafür die Methode zip", 1),
            criterionPrivate("Es wurde Rekursion oder Iteration verwendet", -5)
        ).minPoints(0)
        .build();

    private static final Criterion H12_2_4 = Criterion.builder()
        .shortDescription("H12.2.4 | Notendurchschnitt")
        .addChildCriteria(
            criterion("Die Methode examsOf gibt das richtige Ergebnis zurück", 1,
                JUnitTestRef.ofMethod(() -> ExamsOfPublicTests.class
                    .getDeclaredMethod("testExamsOf", JsonParameterSet.class))),
            criterion("Die Methode averageGrade gibt das richtige Ergebnis zurück", 2,
                JUnitTestRef.ofMethod(() -> AverageGradePublicTests.class
                    .getDeclaredMethod("testAverageGrade", JsonParameterSet.class))),
            criterionPrivate("Wenn der Durchschnitt nicht berechnet werden kann, wird NaN zurückgegeben", 1),
            criterionPrivate("Es wurde Rekursion oder Iteration verwendet", -4)
        ).minPoints(0)
        .build();

    private static final Criterion H12_2 = Criterion.builder()
        .shortDescription("H12.2 | Kompliziertere Queries")
        .addChildCriteria(H12_2_1, H12_2_2, H12_2_3, H12_2_4)
        .build();

    private static final Criterion H12_3_1 = Criterion.builder()
        .shortDescription("H12.3.1 | Noten sind da")
        .addChildCriteria(
            criterionPrivate("Der Fall, dass einer der Parameter null ist, wird korrekt behandelt", 1),
            criterionPrivate("Der Fall, dass der Studi und die Prüfung beidseitig nicht zusammenhängen, wird korrekt "
                + "behandelt", 1),
            criterionPrivate("Die Methode setStudent wird korrekt verwendet", 1),
            criterion("Die Note wird, wenn möglich, korrekt gesetzt", 1,
                JUnitTestRef.ofMethod(() -> PublishGradePublicTests.class.getDeclaredMethod("testGradeIsSet"))),
            criterionPrivate("Es wurde Rekursion oder Iteration verwendet", -4)
        ).minPoints(0)
        .build();

    private static final Criterion H12_3_2 = Criterion.builder()
        .shortDescription("H12.3.2 | Willkommen Ersties")
        .addChildCriteria(
            criterionPrivate("Der von der Methode naturalNumbers zurückgegebene IntStream hat den richtigen Startwert", 1),
            criterionPrivate("Der von der Methode naturalNumbers zurückgegebene IntStream verwendet die richtige Operation "
                + "(IntStream.iterate), um Werte zu generieren", 1),
            criterionPrivate("Die neue Matrikelnummer wird mithilfe von naturalNumbers korrekt bestimmt (inkl. RuntimeException, "
                + "falls keine bestimmt werden kann)", 1),
            criterionPrivate("Der neue Studi wird korrekt in die Datenbank eingetragen", 1),
            criterionPrivate("Es wird das richtige Ergebnis zurückgegeben", 1),
            criterionPrivate("Es wurde Rekursion oder Iteration verwendet", -5)
        ).minPoints(0)
        .build();

    private static final Criterion H12_3 = Criterion.builder()
        .shortDescription("H12.3 | Schreibzugriffe")
        .addChildCriteria(H12_3_1, H12_3_2)
        .build();

    private static final Rubric RUBRIC = Rubric.builder()
        .title("H12 | PeliCaN")
        .addChildCriteria(H12_1, H12_2, H12_3)
        .build();

    @Override
    public Rubric getRubric() {
        return RUBRIC;
    }

    /**
     * A criterion that is only graded by the private tests.
     */
    private static Criterion criterionPrivate(String description, int points) {
        return Criterion.builder()
            .shortDescription(description)
            .minPoints(Math.min(points, 0))
            .maxPoints(Math.max(points, 0))
            .grader(points < 0 ? deductionPrivateOnly(-points) : graderPrivateOnly(points))
            .build();
    }

    /**
     * The grader of a deduction that is only checked by the private tests. It deducts nothing, otherwise passing all
     * public tests could not be distinguished from failing them in the minimum points, but its comment points out the
     * possible deduction.
     *
     * @param points the number of points deducted by the private tests
     */
    private static Grader deductionPrivateOnly(int points) {
        return (testCycle, criterion) -> GradeResult.of(0, 0, ("This deduction is not checked by the public tests. If it "
            + "applies to your submission, %d points are deducted in the final grading.").formatted(points));
    }
}
