package ru.yandex.practicum.gym;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TimetableTest {

    private Timetable timetable;

    private Coach coach;
    private Group childGroup;
    private Group adultGroup;

    @BeforeEach
    void setUp() {
        timetable = new Timetable();

        coach = new Coach("Васильев", "Николай", "Сергеевич");
        childGroup = new Group("Акробатика для детей", Age.CHILD, 60);
        adultGroup = new Group("Акробатика для взрослых", Age.ADULT, 90);
    }

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        TrainingSession singleTrainingSession = createTrainingSession(
                childGroup,
                coach,
                DayOfWeek.MONDAY,
                createTimeOfDay(13, 1)
        );

        timetable.addNewTrainingSession(singleTrainingSession);

        List<TrainingSession> mondaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);

        assertEquals(1, mondaySessions.size());
        assertEquals(singleTrainingSession, mondaySessions.get(0));

        List<TrainingSession> tuesdaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);

        assertTrue(tuesdaySessions.isEmpty());
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        TrainingSession thursdayAdultTrainingSession =
                createTrainingSession(
                        adultGroup,
                        coach,
                        DayOfWeek.THURSDAY,
                        createTimeOfDay(20, 0)
                );

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        TrainingSession mondayChildTrainingSession =
                createTrainingSession(
                        childGroup,
                        coach,
                        DayOfWeek.MONDAY,
                        createTimeOfDay(13, 0)
                );
        TrainingSession thursdayChildTrainingSession =
                createTrainingSession(
                        childGroup,
                        coach,
                        DayOfWeek.THURSDAY,
                        createTimeOfDay(13, 0)
                );
        TrainingSession saturdayChildTrainingSession =
                createTrainingSession(
                        childGroup,
                        coach,
                        DayOfWeek.SATURDAY,
                        createTimeOfDay(13, 0)
                );

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        List<TrainingSession> mondaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);

        assertEquals(1, mondaySessions.size());

        List<TrainingSession> thursdaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);

        assertEquals(2, thursdaySessions.size());
        assertEquals(thursdayChildTrainingSession, thursdaySessions.get(0));
        assertEquals(thursdayAdultTrainingSession, thursdaySessions.get(1));

        List<TrainingSession> tuesdaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);

        assertTrue(tuesdaySessions.isEmpty());
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        TrainingSession singleTrainingSession =
                createTrainingSession(
                        childGroup,
                        coach,
                        DayOfWeek.MONDAY,
                        createTimeOfDay(13, 0)
                );

        timetable.addNewTrainingSession(singleTrainingSession);

        List<TrainingSession> sessionsAt13 =
                timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.MONDAY,
                        new TimeOfDay(13, 0)
                );

        assertEquals(1, sessionsAt13.size());
        assertEquals(singleTrainingSession, sessionsAt13.get(0));

        List<TrainingSession> sessionsAt14 =
                timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.MONDAY,
                        new TimeOfDay(14, 0)
                );

        assertTrue(sessionsAt14.isEmpty());
    }

    @Test
    void testMultipleSessionsAtSameTime() {
        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Петров", "Петр", "Петрович");

        Group group1 = new Group("Акробатика", Age.CHILD, 60);
        Group group2 = new Group("Растяжка", Age.ADULT, 60);

        TrainingSession session1 = createTrainingSession(
                group1,
                coach1,
                DayOfWeek.MONDAY,
                createTimeOfDay(18, 0)
        );
        TrainingSession session2 = createTrainingSession(
                group2,
                coach2,
                DayOfWeek.MONDAY,
                createTimeOfDay(18, 0)
        );

        timetable.addNewTrainingSession(session1);
        timetable.addNewTrainingSession(session2);

        List<TrainingSession> sessions =
                timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.MONDAY,
                        createTimeOfDay(18, 0)
                );

        assertEquals(2, sessions.size());
    }

    @Test
    void testSessionsReturnedInSortedOrder() {
        TrainingSession session1 = createTrainingSession(
                childGroup,
                coach,
                DayOfWeek.MONDAY,
                createTimeOfDay(20, 0)
        );
        TrainingSession session2 = createTrainingSession(
                childGroup,
                coach,
                DayOfWeek.MONDAY,
                createTimeOfDay(10, 0)
        );
        TrainingSession session3 = createTrainingSession(
                childGroup,
                coach,
                DayOfWeek.MONDAY,
                createTimeOfDay(15, 0)
        );

        timetable.addNewTrainingSession(session1);
        timetable.addNewTrainingSession(session2);
        timetable.addNewTrainingSession(session3);

        List<TrainingSession> sessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);

        assertEquals(session2, sessions.get(0));
        assertEquals(session3, sessions.get(1));
        assertEquals(session1, sessions.get(2));
    }

    @Test
    void testEmptyTimetable() {
        List<TrainingSession> sessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        assertTrue(sessions.isEmpty());
    }

    @Test
    void testGetCountByCoachesSingleCoach() {
        timetable.addNewTrainingSession(
                createTrainingSession(
                        childGroup,
                        coach,
                        DayOfWeek.MONDAY,
                        createTimeOfDay(10, 0)
                )
        );
        timetable.addNewTrainingSession(
                createTrainingSession(
                        childGroup,
                        coach,
                        DayOfWeek.TUESDAY,
                        createTimeOfDay(12, 0)
                )
        );

        List<CounterOfTrainings> counters = timetable.getCountByCoaches();

        assertEquals(1, counters.size());
        assertEquals(coach, counters.get(0).getCoach());
        assertEquals(2, counters.get(0).getCount());
    }

    @Test
    void testGetCountByCoachesSortedDescending() {
        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Петров", "Петр", "Петрович");

        timetable.addNewTrainingSession(
                createTrainingSession(
                        childGroup,
                        coach1,
                        DayOfWeek.MONDAY,
                        createTimeOfDay(10, 0)
                )
        );
        timetable.addNewTrainingSession(
                createTrainingSession(
                        childGroup,
                        coach1,
                        DayOfWeek.TUESDAY,
                        createTimeOfDay(10, 0)
                )
        );
        timetable.addNewTrainingSession(
                createTrainingSession(
                        childGroup,
                        coach2,
                        DayOfWeek.WEDNESDAY,
                        createTimeOfDay(10, 0)
                )
        );

        List<CounterOfTrainings> counters = timetable.getCountByCoaches();

        assertEquals(2, counters.size());
        assertEquals(coach1, counters.get(0).getCoach());
        assertEquals(2, counters.get(0).getCount());

        assertEquals(coach2, counters.get(1).getCoach());

        assertEquals(1, counters.get(1).getCount());
    }

    @Test
    void testGetCountByCoachesEmptyTimetable() {
        List<CounterOfTrainings> counters = timetable.getCountByCoaches();
        assertTrue(counters.isEmpty());
    }

    private TimeOfDay createTimeOfDay(int hours, int minutes) {
        return new TimeOfDay(hours, minutes);
    }

    private TrainingSession createTrainingSession(
            Group group,
            Coach coach,
            DayOfWeek dayOfWeek,
            TimeOfDay timeOfDay
    ) {
        return new TrainingSession(
                group,
                coach,
                dayOfWeek,
                timeOfDay
        );
    }
}
