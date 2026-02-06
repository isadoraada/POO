import java.time.LocalDate;

import desafio.Curso;
import desafio.Dev;
import desafio.Mentoria;
import desafio.Bootcamp;
import desafio.Conteudo;

public class Main {
    public static void main(String[] args) throws Exception {
        Curso curso1 = new Curso();
        curso1.setTitulo("Curso Java");
        curso1.setDescricao("Descrição do curso Java");
        curso1.setCargaHoraria(40);

        Curso curso2 = new Curso();
        curso2.setTitulo("Curso JavaScript");
        curso2.setDescricao("Descrição do curso JavaScript");
        curso2.setCargaHoraria(30);

        Conteudo conteudo = new Curso();
        conteudo.setTitulo("Curso de Polimorfismo");
        conteudo.setDescricao("Exemplo de polimorfismo com Conteudo");

        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("Mentoria de Java");
        mentoria.setDescricao("Descrição da mentoria de Java");
        mentoria.setData(LocalDate.now());

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developer");
        bootcamp.setDescricao("Descrição do Bootcamp Java Developer");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(conteudo);
        bootcamp.getConteudos().add(mentoria);

        Dev devIsadora = new Dev();
        devIsadora.setNome("Isadora");
        devIsadora.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos inscritos Isadora: " + devIsadora.getConteudosInscritos());
        devIsadora.progredir();
        System.out.println("Conteúdos inscritos Isadora: " + devIsadora.getConteudosInscritos());
        System.out.println("Conteúdos concluidos Isadora: " + devIsadora.getConteudosConcluidos());
        System.out.println("XP: " + devIsadora.calcularTotalXp());

        Dev devJoao = new Dev();
        devJoao.setNome("João");
        devJoao.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos inscritos João: " + devJoao.getConteudosInscritos());
        devJoao.progredir();
        System.out.println("Conteúdos inscritos João: " + devJoao.getConteudosInscritos());
        System.out.println("Conteúdos concluidos João: " + devJoao.getConteudosConcluidos());
        System.out.println("XP: " + devJoao.calcularTotalXp());
    }
}
