package fr.univ_lyon1.info.m1.cv_search.model.applicant;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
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

        List<Works> works = new ArrayList<>();

        for (Map.Entry<String, Map<String, Object>> entry : experiences.entrySet()) {
            String company = entry.getKey();  // "Google", "Facebook"
            Map<String, Object> job = entry.getValue();

            int start = (int) job.get("start");
            int end = (int) job.get("end");
            int years = end - start;

            List<String> keywords = (List<String>) job.get("keywords");

            // Ajouter dans works
            works.add(new Works(company, keywords, years));

            // Mettre à jour les années des compétences
            for (String skill : keywords) {
                int current = a.getYear(skill);
                a.setYear(skill, current + years);
            }
        }

        a.setWorks(works);

        return a;
    }
}
