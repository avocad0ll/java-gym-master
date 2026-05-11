package ru.yandex.practicum.gym;

public class CounterOfTrainings implements Comparable<CounterOfTrainings> {
    private Coach coach;
    private int trainings;

    public CounterOfTrainings(Coach coach, int trainings) {
        this.coach = coach;
        this.trainings = trainings;
    }

    public Coach getCoach() {
        return coach;
    }

    public int getTrainings() {
        return trainings;
    }

    @Override
    public int compareTo(CounterOfTrainings counterOfTrainings) {
        return counterOfTrainings.trainings - this.trainings;
    }
}
