import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Course;
import br.com.dio.desafio.dominio.Developer;
import br.com.dio.desafio.dominio.Mentoring;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Course course1 = new Course();
        course1.setTitle("curso java");
        course1.setDescription("descrição curso java");
        course1.setWorkload(8);

        Course course2 = new Course();
        course2.setTitle("curso js");
        course2.setDescription("descrição curso js");
        course2.setWorkload(4);

        Mentoring mentoring = new Mentoring();
        mentoring.setTitle("mentoria de java");
        mentoring.setDescription("descrição mentoria java");
        mentoring.setDate(LocalDate.now());

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setName("Bootcamp Java Developer");
        bootcamp.setDescription("Descrição Bootcamp Java Developer");
        bootcamp.getContents().add(course1);
        bootcamp.getContents().add(course2);
        bootcamp.getContents().add(mentoring);

        Developer devLucas = new Developer();
        devLucas.setName("Lucas");
        devLucas.enrollBootcamp(bootcamp);
        System.out.println("Conteúdos Inscritos Lucas:" + devLucas.getEnrolledContents());
        devLucas.progress();
        devLucas.progress();
        System.out.println("-");
        System.out.println("Conteúdos Inscritos Lucas:" + devLucas.getEnrolledContents());
        System.out.println("Conteúdos Concluídos Lucas:" + devLucas.getCompletedContents());
        System.out.println("XP:" + devLucas.calculateTotalXp());

        System.out.println("-------");

        Developer devMaria = new Developer();
        devMaria.setName("Maria");
        devMaria.enrollBootcamp(bootcamp);
        System.out.println("Conteúdos Inscritos Maria:" + devMaria.getEnrolledContents());
        devMaria.progress();
        devMaria.progress();
        devMaria.progress();
        System.out.println("-");
        System.out.println("Conteúdos Inscritos Maria:" + devMaria.getEnrolledContents());
        System.out.println("Conteúdos Concluidos Maria:" + devMaria.getCompletedContents());
        System.out.println("XP:" + devMaria.calculateTotalXp());

    }

}
