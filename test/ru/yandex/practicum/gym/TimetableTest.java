package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TimetableTest {

    // getTrainingSessionsForDay

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession singleTrainingSession = new TrainingSession(
                group,
                coach,
                DayOfWeek.MONDAY,
                new TimeOfDay(13, 0)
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
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);

        TrainingSession thursdayAdultTrainingSession =
                new TrainingSession(
                        groupAdult,
                        coach,
                        DayOfWeek.THURSDAY,
                        new TimeOfDay(20, 0)
                );

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);

        TrainingSession mondayChildTrainingSession =
                new TrainingSession(
                        groupChild,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(13, 0)
                );
        TrainingSession thursdayChildTrainingSession =
                new TrainingSession(
                        groupChild,
                        coach,
                        DayOfWeek.THURSDAY,
                        new TimeOfDay(13, 0)
                );
        TrainingSession saturdayChildTrainingSession =
                new TrainingSession(
                        groupChild,
                        coach,
                        DayOfWeek.SATURDAY,
                        new TimeOfDay(10, 0)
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
        assertEquals(
                thursdayChildTrainingSession,
                thursdaySessions.get(0)
        );
        assertEquals(
                thursdayAdultTrainingSession,
                thursdaySessions.get(1)
        );

        List<TrainingSession> tuesdaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);

        assertTrue(tuesdaySessions.isEmpty());
    }

    // getTrainingSessionsForDayAndTime

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession singleTrainingSession =
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(13, 0)
                );

        timetable.addNewTrainingSession(singleTrainingSession);

        List<TrainingSession> sessionsAt13 =
                timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.MONDAY,
                        new TimeOfDay(13, 0)
                );

        assertEquals(1, sessionsAt13.size());
        assertEquals(
                singleTrainingSession,
                sessionsAt13.get(0)
        );

        List<TrainingSession> sessionsAt14 =
                timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.MONDAY,
                        new TimeOfDay(14, 0)
                );

        assertTrue(sessionsAt14.isEmpty());
    }

    @Test
    void testMultipleSessionsAtSameTime() {
        Timetable timetable = new Timetable();

        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Петров", "Петр", "Петрович");

        Group group1 = new Group("Акробатика", Age.CHILD, 60);
        Group group2 = new Group("Растяжка", Age.ADULT, 60);

        TrainingSession session1 = new TrainingSession(
                group1,
                coach1,
                DayOfWeek.MONDAY,
                new TimeOfDay(18, 0)
        );
        TrainingSession session2 = new TrainingSession(
                group2,
                coach2,
                DayOfWeek.MONDAY,
                new TimeOfDay(18, 0)
        );

        timetable.addNewTrainingSession(session1);
        timetable.addNewTrainingSession(session2);

        List<TrainingSession> sessions =
                timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.MONDAY,
                        new TimeOfDay(18, 0)
                );

        assertEquals(2, sessions.size());
    }

    // sorting

    @Test
    void testSessionsReturnedInSortedOrder() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Иванов", "Иван", "Иванович");
        Group group = new Group("Акробатика", Age.CHILD, 60);

        TrainingSession session1 = new TrainingSession(
                group,
                coach,
                DayOfWeek.MONDAY,
                new TimeOfDay(20, 0)
        );
        TrainingSession session2 = new TrainingSession(
                group,
                coach,
                DayOfWeek.MONDAY,
                new TimeOfDay(10, 0)
        );
        TrainingSession session3 = new TrainingSession(
                group,
                coach,
                DayOfWeek.MONDAY,
                new TimeOfDay(15, 0)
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

    // empty timetable

    @Test
    void testEmptyTimetable() {
        Timetable timetable = new Timetable();

        List<TrainingSession> sessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);

        assertTrue(sessions.isEmpty());
    }

    // getCountByCoaches

    @Test
    void testGetCountByCoachesSingleCoach() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Иванов", "Иван", "Иванович");
        Group group = new Group("Акробатика", Age.CHILD, 60);

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(10, 0)
                )
        );
        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach,
                        DayOfWeek.TUESDAY,
                        new TimeOfDay(12, 0)
                )
        );

        List<CounterOfTrainings> counters = timetable.getCountByCoaches();

        assertEquals(1, counters.size());
        assertEquals(coach, counters.get(0).getCoach());
        assertEquals(2, counters.get(0).getCount());
    }

    @Test
    void testGetCountByCoachesSortedDescending() {
        Timetable timetable = new Timetable();

        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Петров", "Петр", "Петрович");

        Group group = new Group("Акробатика", Age.CHILD, 60);

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach1,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(10, 0)
                )
        );
        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach1,
                        DayOfWeek.TUESDAY,
                        new TimeOfDay(10, 0)
                )
        );
        timetable.addNewTrainingSession(
                new TrainingSession(
                        group,
                        coach2,
                        DayOfWeek.WEDNESDAY,
                        new TimeOfDay(10, 0)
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
        Timetable timetable = new Timetable();

        List<CounterOfTrainings> counters = timetable.getCountByCoaches();

        assertTrue(counters.isEmpty());
    }
}
