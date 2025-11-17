package fr.univ_lyon1.info.m1.cv_search.model;

public class ApplicantResult {

    private String text;
    private double average;

    public ApplicantResult(String text, double average) {
        this.text = text;
        this.average = average;
    }

    public String getText() {
        return text;
    }

    public double getAverage() {
        return average;
    }
}
