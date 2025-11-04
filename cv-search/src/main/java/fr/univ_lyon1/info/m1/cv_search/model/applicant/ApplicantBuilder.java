package fr.univ_lyon1.info.m1.cv_search.model.applicant;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Map;

import org.yaml.snakeyaml.Yaml;

/**
 * Builder reading a Yaml file to build an Applicant object.
 */
public class ApplicantBuilder {

    private File file;

    /**
     * @param f Yaml file describing the applicant.
     */
    public ApplicantBuilder(final File f) {
        this.file = f;
    }

    /**
     * @param filename Name of the Yaml file describing the applicant.
     */
    public ApplicantBuilder(final String filename) {
        this.file = new File(filename);
    }

    /**
     * Build the applicant from the Yaml file provided to the constructor.
     */
    public Applicant build() {
        Applicant a = new Applicant();
        Yaml yaml = new Yaml();
        Map<String, Object> map;

        try {
            map = yaml.load(new FileInputStream(file));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            throw new Error(e);
        }

        a.setName((String) map.get("name"));

        // Cast may fail if the Yaml is incorrect. Ideally we should provide
        // clean error messages.
        @SuppressWarnings("unchecked")
        Map<String, Integer> skills = (Map<String, Integer>) map.get("skills");

        for (String skill : skills.keySet()) {
            Integer value = skills.get(skill);
            a.setSkill(skill, value);
        }

        Map<String, Map<String, Object>> experiences =
                (Map<String, Map<String, Object>>) map.get("experience");

        if (experiences != null) {
            for (Map<String, Object> job : experiences.values()) {
                int start = (int) job.get("start");
                int end = (int) job.get("end");
                int years = end - start;

                java.util.List<String> keywords = (java.util.List<String>) job.get("keywords");

                for (String skill : keywords) {
                    int current = a.getYear(skill);
                    a.setYear(skill, current + years);
                }
            }
        }



        return a;
    }
}
