package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private HashMap<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable() {
        this.timetable = new HashMap<>();
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        if (timetable.containsKey(day)) {
            if (timetable.get(day).containsKey(time)) {
                timetable.get(day).get(time).add(trainingSession);
            } else {
                List<TrainingSession> listOfTrainings = new ArrayList<>();
                listOfTrainings.add(trainingSession);
                timetable.get(day).put(time, listOfTrainings);
            }
        } else {
            TreeMap<TimeOfDay, List<TrainingSession>> trainingsForDay = new TreeMap<>();
            List<TrainingSession> listOfTrainings = new ArrayList<>();
            listOfTrainings.add(trainingSession);
            trainingsForDay.put(time, listOfTrainings);
            timetable.put(day, trainingsForDay);
        }
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> sessionsForDay = timetable.getOrDefault(dayOfWeek, null);
        if (sessionsForDay == null) {
            return null;
        }

        List<TrainingSession> sessionsListForDay = new ArrayList<>();
        for (List<TrainingSession> listOfSessions : sessionsForDay.values()) {
            sessionsListForDay.addAll(listOfSessions);
        }

        return sessionsListForDay;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> trainingsForDay = timetable.getOrDefault(dayOfWeek, null);
        if (trainingsForDay != null) {
            return trainingsForDay.getOrDefault(timeOfDay, null);
        } else {
            return null;
        }
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        HashMap<Coach, Integer> countTrainings = new HashMap<>();
        for (TreeMap<TimeOfDay, List<TrainingSession>> sessionsForDay : timetable.values()) {
            for (List<TrainingSession> listOfSessions : sessionsForDay.values()) {
                for (TrainingSession training : listOfSessions) {
                    countTrainings.put(training.getCoach(), countTrainings.getOrDefault(training.getCoach(), 0) + 1);
                }
            }
        }

        List<CounterOfTrainings> listTrainings = new ArrayList<>();
        for (Coach coach : countTrainings.keySet()) {
            listTrainings.add(new CounterOfTrainings(coach, countTrainings.get(coach)));
        }

        Collections.sort(listTrainings);
        return listTrainings;
    }

}
