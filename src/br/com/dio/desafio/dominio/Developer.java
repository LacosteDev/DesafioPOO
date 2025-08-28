package br.com.dio.desafio.dominio;

import java.util.*;

public class Developer {
    private String name;
    private Set<Content> enrolledContents = new LinkedHashSet<>();
    private Set<Content> completedContents = new LinkedHashSet<>();

    public void enrollBootcamp(Bootcamp bootcamp){
        this.enrolledContents.addAll(bootcamp.getContents());
        bootcamp.getEnrolledDevelopers().add(this);
    }

    public void progress() {
        Optional<Content> content = this.enrolledContents.stream().findFirst();
        if(content.isPresent()) {
            this.completedContents.add(content.get());
            this.enrolledContents.remove(content.get());
        } else {
            System.err.println("Você não está matriculado em nenhum conteúdo!");
        }
    }

    public double calculateTotalXp() {
        Iterator<Content> iterator = this.completedContents.iterator();
        double sum = 0;
        while(iterator.hasNext()){
            double next = iterator.next().calculateXp();
            sum += next;
        }
        return sum;

        /*return this.completedContents
                .stream()
                .mapToDouble(Content::calculateXp)
                .sum();*/
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Content> getEnrolledContents() {
        return enrolledContents;
    }

    public void setEnrolledContents(Set<Content> enrolledContents) {
        this.enrolledContents = enrolledContents;
    }

    public Set<Content> getCompletedContents() {
        return completedContents;
    }

    public void setCompletedContents(Set<Content> completedContents) {
        this.completedContents = completedContents;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Developer developer = (Developer) o;
        return Objects.equals(name, developer.name) && Objects.equals(enrolledContents, developer.enrolledContents) && Objects.equals(completedContents, developer.completedContents);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, enrolledContents, completedContents);
    }
}
