package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek dayOfWeek = trainingSession.getDayOfWeek();
        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();

        TreeMap<TimeOfDay, List<TrainingSession>> sessionsByTime = timetable.get(dayOfWeek);

        if (sessionsByTime == null) {
            sessionsByTime = new TreeMap<>();
            timetable.put(dayOfWeek, sessionsByTime);
        }

        List<TrainingSession> sessions = sessionsByTime.get(timeOfDay);

        if (sessions == null) {
            sessions = new ArrayList<>();
            sessionsByTime.put(timeOfDay, sessions);
        }

        sessions.add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> sessionsByTime = timetable.get(dayOfWeek);

        if (sessionsByTime == null) {
            return new ArrayList<>();
        }

        List<TrainingSession> result = new ArrayList<>();

        for (List<TrainingSession> sessions : sessionsByTime.values()) {
            result.addAll(sessions);
        }

        return result;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> sessionsByTime = timetable.get(dayOfWeek);

        if (sessionsByTime == null) {
            return new ArrayList<>();
        }

        List<TrainingSession> sessions = sessionsByTime.get(timeOfDay);

        if (sessions == null) {
            return new ArrayList<>();
        }

        return new ArrayList<>(sessions);
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> counters = new HashMap<>();

        for (TreeMap<TimeOfDay, List<TrainingSession>> sessionsByTime : timetable.values()) {
            for (List<TrainingSession> sessions : sessionsByTime.values()) {
                for (TrainingSession session : sessions) {

                    Coach coach = session.getCoach();

                    Integer count = counters.get(coach);
                    if (count == null) {
                        counters.put(coach, 1);
                    } else {
                        counters.put(coach, count + 1);
                    }
                }
            }
        }

        List<CounterOfTrainings> result = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : counters.entrySet()) {
            result.add(new CounterOfTrainings(
                    entry.getKey(),
                    entry.getValue()
            ));
        }

        result.sort(new Comparator<CounterOfTrainings>() {
            @Override
            public int compare(CounterOfTrainings o1, CounterOfTrainings o2) {
                return Integer.compare(o2.getCount(), o1.getCount());
            }
        });

        return result;
    }
}
