package com.java.maratonajava.javacore.GAssociacaoExercicio.test;

import com.java.maratonajava.javacore.GAssociacaoExercicio.domain.Aluno;
import com.java.maratonajava.javacore.GAssociacaoExercicio.domain.Local;
import com.java.maratonajava.javacore.GAssociacaoExercicio.domain.Professor;
import com.java.maratonajava.javacore.GAssociacaoExercicio.domain.Seminarios;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainTeste01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<Aluno> students = new ArrayList<>();
        List<Professor> professors = new ArrayList<>();
        List<Local> locals = new ArrayList<>();
        List<Seminarios> seminars = new ArrayList<>();
        int option = 67;
        int optionMenuPage = 67;

        //Páginas de Menus
        while(optionMenuPage != 0){
            System.out.println("Informe qual página você deseja visualizar:");
            System.out.println("1 - Páginas de Cadastro");
            System.out.println("2 - Páginas de Listagem");
            System.out.println("3 - Páginas de Vinculação");
            System.out.println("4 - Páginas de Atualização de Dados");
            System.out.println("5 - Páginas de Exclusão");
            System.out.println("0 - Sair do Sistema");
            option = 67;
            optionMenuPage = input.nextInt();
            input.nextLine();

            switch (optionMenuPage){
                case 1:
                    while(option != 0){
                        System.out.println("Escolha a funcionalidade que deseja utilizar:");
                        System.out.println("1 - Cadastrar um Aluno");
                        System.out.println("2 - Cadastrar um Professor");
                        System.out.println("3 - Cadastrar um Local");
                        System.out.println("4 - Cadastrar um Seminário");
                        System.out.println("0 - Voltar para a página inicial");
                        option = input.nextInt();
                        input.nextLine();

                        switch (option){
                            case 1:
                                //Cadastrando Aluno
                                boolean duplicatedStudent = false;
                                String studentName;
                                int studentAge;
                                System.out.println("Digite o nome do aluno: ");
                                studentName = input.nextLine();
                                System.out.println("Digite a idade do aluno: ");
                                studentAge = input.nextInt();
                                //Limpando o Buffer
                                input.nextLine();
                                if(studentAge < 18){
                                    System.out.println("Você informou uma idade menor que 18, verifique e tente novamente");
                                    System.out.println("Aperte a tecla enter para continuar...");
                                    input.nextLine();
                                    break;
                                }
                                for(Aluno s: students){
                                    if(s.getName().equalsIgnoreCase(studentName)){
                                        duplicatedStudent = true;
                                        System.out.println("Já existe um aluno cadastrado com esse nome no Sistema, verifique e tente novamente");
                                        System.out.println("Aperte a tecla enter para continuar...");
                                        input.nextLine();
                                        break;
                                    }
                                }
                                if(duplicatedStudent){
                                    break;
                                }
                                Aluno student = new Aluno(studentName, studentAge);
                                students.add(student);
                                System.out.println("Aluno adicionado com sucesso!");
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                System.out.println("\n");
                                break;

                            case 2:
                                //Cadastrando Professor
                                boolean duplicatedProfessor = false;
                                String professorName;
                                String professorSpeciality;
                                System.out.println("Digite o nome do professor: ");
                                professorName = input.nextLine();
                                System.out.println("Digite a especialidade do professor: ");
                                professorSpeciality = input.nextLine();
                                for(Professor p: professors){
                                    if(p.getName().equalsIgnoreCase(professorName)){
                                        duplicatedProfessor = true;
                                        System.out.println("Já existe um professor cadastrado com esse nome no Sistema, verifique e tente novamente");
                                        System.out.println("Aperte a tecla enter para continuar...");
                                        input.nextLine();
                                        break;
                                    }
                                }
                                if(duplicatedProfessor){
                                    break;
                                }
                                Professor professor = new Professor(professorName, professorSpeciality);
                                professors.add(professor);
                                System.out.println("Professor adicionado com sucesso!");
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                System.out.println("\n");
                                break;

                            case 3:
                                //Cadastrando Local
                                String localAddress;
                                boolean duplicatedLocal = false;
                                System.out.println("Digite o endereço do local: ");
                                localAddress = input.nextLine();
                                for(Local l : locals){
                                    if(l.getAddress().equalsIgnoreCase(localAddress)){
                                        System.out.println("Já existe um Local cadastrado com esse endereço");
                                        duplicatedLocal = true;
                                        break;
                                    }
                                }
                                if(!duplicatedLocal){
                                    Local local = new Local(localAddress);
                                    locals.add(local);
                                }else{
                                    System.out.println("Como o Local já está cadastrado com esse endereço, o mesmo não foi adicionado novmente na lista de Locais cadastrados no sistema, verifique e tente novamente");
                                }
                                System.out.println("\n");
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 4:
                                //Cadastrando um Seminário
                                boolean duplicatedSeminar = false;
                                String seminarTitle;
                                String findLocalAddress;
                                Local localAddressSeminar = null;
                                System.out.println("Digite o título do Seminário: ");
                                seminarTitle = input.nextLine();
                                System.out.println("Digite o endereço do local do Seminário: ");
                                findLocalAddress = input.nextLine();
                                for(Local l : locals){
                                    if(l.getAddress().equalsIgnoreCase(findLocalAddress)){
                                        localAddressSeminar = l;
                                        break;
                                    }
                                }
                                if(localAddressSeminar == null) {
                                    System.out.println("O endereço digitado não está cadastrado em nosso sistema. Verifique os endereços disponíveis, ou cadastre o endereço primeiro");
                                    System.out.println("Aperte a tecla enter para continuar...");
                                    input.nextLine();
                                    break;
                                }
                                for(Seminarios s : seminars){
                                    if(s.getTitle().equalsIgnoreCase(seminarTitle)){
                                        duplicatedSeminar = true;
                                        System.out.println("Já existe um seminário com esse título no Sistema, verifique e tente novamente");
                                        System.out.println("Aperte a tecla enter para continuar...");
                                        input.nextLine();
                                        break;
                                    }
                                }
                                if (duplicatedSeminar) {
                                    break;
                                }
                                Seminarios seminar = new Seminarios(seminarTitle, localAddressSeminar);
                                if(seminar.getLocal() != null){
                                    seminars.add(seminar);
                                }else{
                                    System.out.println("Foi passado um Local vazio, verifique e tente novamente, seminário cadastrado não adicionado à lista de Seminários");
                                }
                                System.out.println("\n");
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 0:
                                System.out.println("Voltando para a página inicial...");
                                break;

                            default:
                                System.out.println("A opção informada não corresponde a nenhuma funcionalidade da página, verifique e tente novamente.");
                                System.out.println("Aperte a teclar Enter para continuar...");
                                input.nextLine();
                                break;
                        }
                    }
                    break;

                case 2:
                    while(option != 0){
                        System.out.println("Escolha a funcionalidade que deseja utilizar:");
                        System.out.println("1 - Listar Alunos");
                        System.out.println("2 - Listar Professores");
                        System.out.println("3 - Listar Locais");
                        System.out.println("4 - Listar Seminários");
                        System.out.println("0 - Voltar para a página inicial");
                        option = input.nextInt();
                        input.nextLine();

                        switch (option){
                            case 1:
                                //Listando Alunos
                                System.out.println("Alunos cadastrados no Sistema: ");
                                for(Aluno aluno : students){
                                    System.out.println("Nome: " + aluno.getName());
                                    System.out.println("Idade: " + aluno.getAge());
                                    System.out.println("\n");
                                }
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 2:
                                //Listando Professores
                                System.out.println("Professores cadastrados no Sistema: ");
                                for(Professor p : professors){
                                    System.out.println("Nome: " + p.getName());
                                    System.out.println("Especialidade: " + p.getSpeciality());
                                    System.out.println("\n");
                                }
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 3:
                                //Listando Locais
                                System.out.println("Locais cadastrados no Sistema: ");
                                for(Local l: locals){
                                    System.out.println("Endereço do Local: " + l.getAddress());
                                    System.out.println("\n");
                                }
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 4:
                                //Listando Seminários
                                System.out.println("Seminários cadastrados no Sistema: ");
                                for(Seminarios s : seminars){
                                    System.out.println("Título: " + s.getTitle());
                                    System.out.println("Quantidade de Alunos Inscritos: " + s.getStudents().size());
                                    System.out.println("Local do Seminário: " + s.getLocal().getAddress());
                                    System.out.println("\n");
                                }
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 0:
                                System.out.println("Voltando para a página inicial...");
                                break;

                            default:
                                System.out.println("A opção informada não corresponde a nenhuma funcionalidade da página, verifique e tente novamente.");
                                System.out.println("Aperte a teclar Enter para continuar...");
                                input.nextLine();
                                break;
                        }
                    }
                    break;

                case 3:
                    while(option != 0){
                        System.out.println("Escolha a funcionalidade que deseja utilizar:");
                        System.out.println("1 - Vincular Seminário à Professor");
                        System.out.println("2 - Vincular Seminário à Local - Alterar o Local do Seminário");
                        System.out.println("3 - Vincular Aluno à Seminário");
                        System.out.println("0 - Voltar para a página inicial");
                        option = input.nextInt();
                        input.nextLine();

                        switch (option){
                            case 1:
                                //Vinculando Seminário à Professor e Professor ao Seminário
                                System.out.println("Digite o título do seminário que deja vincular à um Professor:");
                                String seminarTitleLink = input.nextLine();
                                System.out.println("Digite o nome do professor que deja vincular ao seminário:");
                                String professorNameLink = input.nextLine();
                                boolean foundProfessor = false;
                                boolean foundSeminar = false;
                                for(Seminarios s : seminars){
                                    if(s.getTitle().equalsIgnoreCase(seminarTitleLink)){
                                        foundSeminar = true;
                                        if(s.getProfessor() != null){
                                            System.out.println("O Seminário em questão já está com um professor vinculado");
                                        }else{
                                            for(Professor p : professors){
                                                if(p.getName().equalsIgnoreCase(professorNameLink)){
                                                    s.setProfessor(p);
                                                    p.setSeminars(s);
                                                    foundProfessor = true;
                                                    System.out.println("Vinculação realizada com sucesso");
                                                    System.out.println("Aperte a tecla enter para continuar...");
                                                    input.nextLine();
                                                    break;
                                                }
                                            }
                                            if(!foundProfessor){
                                                System.out.println("Não foi possível encontrar um professor com esse Nome, verifique e tente novamente");
                                            }
                                        }
                                        break;
                                    }
                                }
                                if(!foundSeminar){
                                    System.out.println("Não foi possível encontrar um seminário com esse nome, verifique e tente novamente");
                                }
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 2:
                                //Vincular Seminário à um Local
                                System.out.println("Digite o título do Seminário que deseja alterar local:");
                                String seminarTitleLinkLocal = input.nextLine();
                                System.out.println("Digite o endereço do Local que deseja vincular ao Seminário");
                                String localAddressLink = input.nextLine();
                                boolean foundLocal = false;
                                boolean foundSeminarLocal = false;
                                for(Seminarios s : seminars){
                                    if(s.getTitle().equalsIgnoreCase(seminarTitleLinkLocal)){
                                        foundSeminarLocal = true;
                                        if(s.getLocal() == null){
                                            System.out.println("O Seminário ainda não possui um local definido, atribua um local utilizando a funcionalidade correta e caso queira alterar posteriormente utilize essa função");
                                            System.out.println("Aperte a tecla enter para continuar...");
                                            input.nextLine();
                                            break;
                                        }else{
                                            for(Local l : locals){
                                                if(l.getAddress().equalsIgnoreCase(localAddressLink)){
                                                    l.setSeminars(s);
                                                    s.setLocal(l);
                                                    foundLocal = true;
                                                    System.out.println("O Local do Seminário foi alterado com sucesso!");
                                                    System.out.println("Aperte a tecla enter para continuar...");
                                                    input.nextLine();
                                                    break;
                                                }
                                            }
                                            if(!foundLocal){
                                                System.out.println("O endereço do Local informado não foi encontrado no sistema. verifique e tente novamente");
                                            }
                                        }
                                        break;
                                    }
                                }
                                if(!foundSeminarLocal){
                                    System.out.println("Não foi possível encontrar o Seminário com o título informado, verifique e tente novamente");
                                }
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 3:
                                //Vincular Aluno ao Seminário
                                System.out.println("Digite o nome do aluno que deseja vincular ao seminário:");
                                String studentNameLink = input.nextLine();
                                System.out.println("Digite o título do seminário que deseja vinvular o aluno:");
                                String seminarTitleStudentLink = input.nextLine();
                                boolean foundStudent = false;
                                boolean foundSeminarStudent = false;
                                for(Seminarios s : seminars){
                                    if(s.getTitle().equalsIgnoreCase(seminarTitleStudentLink)){
                                        foundSeminarStudent = true;
                                        for(Aluno std : students){
                                            if (std.getName().equalsIgnoreCase(studentNameLink)){
                                                foundStudent = true;
                                                if(std.getSeminar() != null){
                                                    System.out.println("O Aluno já está inscrito em um Seminários, verifique e tente novamente");
                                                    System.out.println("Aperte a tecla enter para continuar...");
                                                    input.nextLine();
                                                    break;
                                                }
                                                std.setSeminar(s);
                                                s.setStudents(std);
                                                System.out.println("Vinculação realizada com sucesso");
                                                System.out.println("Aperte a tecla enter para continuar...");
                                                input.nextLine();
                                                break;
                                            }
                                        }
                                        if(!foundStudent){
                                            System.out.println("Aluno com o nome informado não encontrado no sistema, verique e tente novamente");
                                            break;
                                        }
                                        break;
                                    }
                                }
                                if(!foundSeminarStudent){
                                    System.out.println("Seminário com o título informado não encontrado no sistema, verifique e tente novamente");
                                }
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 0:
                                System.out.println("Voltando para a página inicial...");
                                break;

                            default:
                                System.out.println("A opção informada não corresponde a nenhuma funcionalidade da página, verifique e tente novamente.");
                                System.out.println("Aperte a teclar Enter para continuar...");
                                input.nextLine();
                                break;
                        }
                    }
                    break;

                case 4:
                    while(option != 0) {
                        System.out.println("Escolha a funcionalidade que deseja utilizar:");
                        System.out.println("1 - Atualizar informações do Aluno");
                        System.out.println("2 - Atualizar informações do Professor");
                        System.out.println("3 - Atualizar informações do Local");
                        System.out.println("4 - Atualizar informações do Seminário");
                        System.out.println("0 - Voltar para página inicial");
                        option = input.nextInt();
                        input.nextLine();

                        switch (option) {
                            case 1:
                                int internalOption = 67;
                                String studentNameUpdate;
                                boolean foundStudent = false;
                                Aluno studentUpdate = null;
                                if(students == null){
                                    System.out.println("Não há nenhum aluno cadastrado no sistema ainda, cadastre pelo menos um Aluno antes de utilizar essa funcionalidade, verifique e tente novamente");
                                    break;
                                }
                                System.out.println("Digite o nome do aluno que  deseja atualizar:");
                                studentNameUpdate = input.nextLine();
                                for(Aluno std : students){
                                    if(std.getName().equalsIgnoreCase(studentNameUpdate)){
                                        foundStudent = true;
                                        studentUpdate = std;
                                    }
                                }
                                if(!foundStudent){
                                    System.out.println("Não foi possível encontrar o aluno com o nome informado, verifique e tente novamente");
                                    break;
                                }
                                while (internalOption != 0) {
                                    System.out.println("Escolha qual atributo do Aluno deseja atualizar:");
                                    System.out.println("1 - Atualizar Nome do Aluno");
                                    System.out.println("2 - Atualizar Idade do Aluno");
                                    System.out.println("3 - Atualizar Seminário do Aluno");
                                    System.out.println("0 - Voltar para a página inicial");
                                    internalOption = input.nextInt();
                                    input.nextLine();

                                    switch (internalOption) {
                                        case 1:
                                            String newStudentName;
                                            boolean duplicatedName = false;
                                            System.out.println("Digite o novo nome do Aluno:");
                                            newStudentName = input.nextLine();
                                            for(Aluno std : students){
                                                if(std.getName().equalsIgnoreCase(newStudentName)){
                                                    duplicatedName = true;
                                                }
                                            }
                                            if(!duplicatedName){
                                                studentUpdate.setName(newStudentName);
                                                System.out.println("Nome do Aluno atualizado com suscesso!");
                                                System.out.println("Aperte a tecla enter para continuar...");
                                                input.nextLine();
                                                break;
                                            }
                                            System.out.println("O novo nome informado já pertence à um Aluno cadastrado no sistema, verifique e tente novamente");
                                            System.out.println("Aperte a tecla enter para continuar...");
                                            input.nextLine();
                                            break;

                                        case 2:
                                            String studentNameChangeAge;
                                            boolean possibleChange = false;
                                            int newStudentAge;
                                            Aluno studentChangeAge = null;
                                            System.out.println("Digite o nome do aluno que você deseja alterar a idade:");
                                            studentNameChangeAge = input.nextLine();
                                            for(Aluno std : students){
                                                if(std.getName().equalsIgnoreCase(studentNameChangeAge)){
                                                    studentChangeAge = std;
                                                    possibleChange = true;
                                                    break;
                                                }
                                            }
                                            if(!possibleChange){
                                                System.out.println("Não foi possível localizar o aluno com o nome informado, verifique e tente novamente");
                                                System.out.println("Aperte a tecla enter para continuar...");
                                                input.nextLine();
                                                break;
                                            }
                                            System.out.println("Digite a nova idade do Aluno:");
                                            newStudentAge = input.nextInt();
                                            input.nextLine();
                                            if(newStudentAge < 18){
                                                System.out.println("Você informou uma idade menor que 18, verifique e tente novamente");
                                                System.out.println("Aperte a tecla enter para continuar...");
                                                input.nextLine();
                                                break;
                                            }
                                            studentChangeAge.setAge(newStudentAge);
                                            System.out.println("Idade do Aluno alterada com sucesso!");
                                            System.out.println("Aperte a tecla enter para continuar...");
                                            input.nextLine();
                                            break;

                                        case 3:
                                            String studentNameChangeSeminar;
                                            String studentSeminarTitleChange;
                                            Aluno studentChangeSeminar = null;
                                            Seminarios studentSeminarChange = null;
                                            boolean possibleStudentChangeSeminar = false;
                                            boolean possibleSeminarChange = false;
                                            System.out.println("Digite o nome do aluno que deseja atualizar o Seminário:");
                                            studentNameChangeSeminar = input.nextLine();
                                            System.out.println("Digite o título do novo Seminário que será vinculado ao Aluno:");
                                            studentSeminarTitleChange = input.nextLine();
                                            for(Aluno std : students){
                                                if(std.getName().equalsIgnoreCase(studentNameChangeSeminar)){
                                                    studentChangeSeminar = std;
                                                    possibleStudentChangeSeminar = true;
                                                    break;
                                                }
                                            }
                                            for(Seminarios s : seminars){
                                                if(s.getTitle().equalsIgnoreCase(studentSeminarTitleChange)){
                                                    studentSeminarChange = s;
                                                    possibleSeminarChange = true;
                                                    break;
                                                }
                                            }
                                            if(!possibleStudentChangeSeminar){
                                                System.out.println("Aluno com o nome informado não encontrado no sistema, verifique e tente novamente");
                                                System.out.println("Aperte a tecla enter para continuar...");
                                                input.nextLine();
                                                break;
                                            }
                                            if(!possibleSeminarChange){
                                                System.out.println("Seminário com o nome informado não encontrado no sistema, verifique e tente novamente");
                                                System.out.println("Aperte a tecla enter para continuar...");
                                                input.nextLine();
                                                break;
                                            }
                                            if(studentChangeSeminar.getSeminar() != null){
                                                studentChangeSeminar.getSeminar().getStudents().remove(studentChangeSeminar);
                                            }
                                            studentChangeSeminar.setSeminar(studentSeminarChange);
                                            studentSeminarChange.setStudents(studentChangeSeminar);
                                            System.out.println("Seminário atualizado com sucesso!");
                                            System.out.println("Aperte a tecla enter para continuar...");
                                            input.nextLine();
                                            break;

                                        case 0:
                                            System.out.println("Voltando para a página inicial...");
                                            break;
                                    }

                                }
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 2:
                                int internalOptionProfessor = 67;
                                String professorNameUpdate;
                                Professor professorUpdate = null;
                                boolean possibleProfessorUpdate = false;
                                boolean duplicatedNameProfessor = false;
                                if(professors == null || professors.isEmpty()){
                                    System.out.println("Ainda não há nenhum professor cadastrado no sistema, cadastre pelo menos um professor antes de utilizar essa funcionalidade. Após isso, verifique e tente novamente");
                                    System.out.println("Aperte a tecla enter para continuar...");
                                    input.nextLine();
                                    break;
                                }
                                System.out.println("Digite o nome do Professor que você deseja atualizar:");
                                professorNameUpdate = input.nextLine();
                                for(Professor prof : professors){
                                    if(professorNameUpdate.equalsIgnoreCase(prof.getName())){
                                        professorUpdate = prof;
                                        possibleProfessorUpdate = true;
                                        break;
                                    }
                                }
                                if(!possibleProfessorUpdate){
                                    System.out.println("Não foi possível encontrar nenhum professor com o nome informado, verifique e tente novamente");
                                    System.out.println("Aperte a tecla enter para continuar...");
                                    input.nextLine();
                                    break;
                                }
                                while(internalOptionProfessor != 0){
                                    System.out.println("Escolha qual atributo do Professor deseja atualizar:");
                                    System.out.println("1 - Atualizar o nome do Professor");
                                    System.out.println("2 - Atualizar a especialidade do Professor");
                                    System.out.println("3 - Atualizar o Seminário do Professor (Adicionar ou Remover Seminário de sua lista)");
                                    System.out.println("4 - Escolher outro Professor para atualização dos atributos");
                                    System.out.println("0 - Voltar para a tela inicial");
                                    internalOptionProfessor = input.nextInt();
                                    input.nextLine();

                                    switch(internalOptionProfessor){
                                        case 1:
                                            duplicatedNameProfessor = false;
                                            System.out.println("Digite o novo nome do Professor");
                                            String newProfessorName = input.nextLine();
                                            for(Professor prof : professors){
                                                if(newProfessorName.equalsIgnoreCase(prof.getName())){
                                                    duplicatedNameProfessor = true;
                                                    System.out.println("Já existe um professor registrado com esse nome no Sistema, verifique e tente novamente");
                                                    System.out.println("Aperte a tecla enter para continuar...");
                                                    input.nextLine();
                                                    break;
                                                }
                                            }
                                            if(duplicatedNameProfessor){
                                                break;
                                            }
                                            professorUpdate.setName(newProfessorName);
                                            System.out.println("Nome do professor atualizado com sucesso!");
                                            System.out.println("Aperte a tecla enter para continuar...");
                                            input.nextLine();
                                            break;

                                        case 2:
                                            System.out.println("Digite a nova especialidade do professor:");
                                            professorUpdate.setSpeciality(input.nextLine());
                                            System.out.println("Especialidade do Professor atualizada com sucesso!");
                                            System.out.println("Aperte a tecla enter para continuar...");
                                            input.nextLine();
                                            break;

                                        case 3:
                                            int addOrRemoveOption = 67;
                                            while(addOrRemoveOption != 0){
                                                System.out.println("Escolha o que deseja fazer:");
                                                System.out.println("1 - Adicionar mais um seminário para o professor");
                                                System.out.println("2 - Remover um seminário do professor");
                                                System.out.println("0 - Voltar para a tela inicial");
                                                addOrRemoveOption = input.nextInt();
                                                input.nextLine();

                                                switch(addOrRemoveOption){
                                                    case 1:
                                                        System.out.println("Informe o título do seminário que deseja adicionar à lista de seminários do Professor:");
                                                        String seminarAdd = input.nextLine();
                                                        boolean seminarExist = false;
                                                        Seminarios seminarAddObject = null;
                                                        for(Seminarios s : seminars){
                                                            if(seminarAdd.equalsIgnoreCase(s.getTitle())){
                                                                seminarExist = true;
                                                                seminarAddObject = s;
                                                                break;
                                                            }
                                                        }
                                                        if(!seminarExist){
                                                            System.out.println("Não foi possível encontrar nenhum seminário com o título informado, verifique e tente novamente");
                                                            System.out.println("Aperte a tecla enter para continuar...");
                                                            input.nextLine();
                                                            break;
                                                        }
                                                        professorUpdate.setSeminars(seminarAddObject);
                                                        System.out.println("Seminário adicionado à lista de seminários do Professor com sucesso!");
                                                        System.out.println("Aperte a tecla enter para continuar...");
                                                        input.nextLine();
                                                        break;

                                                    case 2:
                                                        if(professorUpdate.getSeminars() == null || professorUpdate.getSeminars().isEmpty()){
                                                            System.out.println("O professor informado não possui nenhum seminário cadastrado à sua lista para realizar a remoção, verifique e tente novamente");
                                                            System.out.println("Aperte a tecla enter para continuar...");
                                                            input.nextLine();
                                                            break;
                                                        }
                                                        System.out.println("Informe o título do seminário que deseja remover a lista de seminários do Professor");
                                                        String seminarNameRemove = input.nextLine();
                                                        boolean seminarRemoveExist = false;
                                                        Seminarios  seminarRemoveObject = null;
                                                        for(Seminarios s : professorUpdate.getSeminars()){
                                                            if(seminarNameRemove.equalsIgnoreCase(s.getTitle())){
                                                                seminarRemoveExist = true;
                                                                seminarRemoveObject = s;
                                                                break;
                                                            }
                                                        }
                                                        if(!seminarRemoveExist){
                                                            System.out.println("Não foi possível encontrar o seminário com o título informado na lista de seminários do professor, verifique e tente novamente");
                                                            System.out.println("Aperte a tecla enter para continuar...");
                                                            input.nextLine();
                                                            break;
                                                        }
                                                        professorUpdate.getSeminars().remove(seminarRemoveObject);
                                                        seminarRemoveObject.setProfessor(null);
                                                        System.out.println("Seminário removido da lista de seminários do Professor com sucesso!");
                                                        System.out.println("Aperte a tecla enter para continuar...");
                                                        input.nextLine();
                                                        break;

                                                    case 0:
                                                        System.out.println("Voltando para a tela inicial...");
                                                        System.out.println("Aperte a tecla enter para continuar....");
                                                        input.nextLine();
                                                        break;

                                                    default:
                                                        System.out.println("A opção informada não corresponde a nenhuma funcionalidade desse Menu, verifique e tente novamente");
                                                        System.out.println("Aperte a telca enter para continuar...");
                                                        input.nextLine();
                                                        break;
                                                }
                                            }
                                            break;

                                        case 4:
                                            System.out.println("Informe o nome do professor que você deseja atualizar as informações:");
                                            String newProfessorUpdateName = input.nextLine();
                                            boolean professorExist = false;
                                            for(Professor prof : professors){
                                                if(newProfessorUpdateName.equalsIgnoreCase(prof.getName())){
                                                    professorExist = true;
                                                    professorUpdate =  prof;
                                                    System.out.println("Novo professor selecionado e pronto para ser atualizado!");
                                                    System.out.println("Aperte a tecla enter para continuar...");
                                                    input.nextLine();
                                                    break;
                                                }
                                            }
                                            if(!professorExist){
                                                System.out.println("Não foi possível encontrar o professor com o nome informado. Por enquanto, o professor anterior permanece selecionado, verifique e tente novamente");
                                                System.out.println("Aperte a tecla enter para continuar...");
                                                input.nextLine();
                                                break;
                                            }
                                            break;

                                        case 0:
                                            System.out.println("Voltando para a tela inicial...");
                                            System.out.println("Aperte a tecla enter para continuar...");
                                            input.nextLine();
                                            break;

                                        default:
                                            System.out.println("A opção informada não corresponde a nenhuma funcionalidade do Menu, verifique e tente novamente");
                                            System.out.println("Aperte a tecla enter para continuar...");
                                            input.nextLine();
                                            break;
                                    }
                                }
                                break;

                            case 3:
                                if(locals == null || locals.isEmpty()){
                                    System.out.println("Não há nenhum Local cadastrado no sistema, verifique e tente novamente");
                                    System.out.println("Aperte a tecla enter para continuar...");
                                    input.nextLine();
                                    break;
                                }
                                System.out.println("Informe o endereço do Local que deseja atualizar:");
                                String localAddressName = input.nextLine();
                                Local localUpdate = null;
                                int internalOptionLocal = 67;
                                for(Local l : locals){
                                    if(localAddressName.equalsIgnoreCase(l.getAddress())){
                                        localUpdate = l;
                                        break;
                                    }
                                }
                                if(localUpdate == null){
                                    System.out.println("Não foi possível encontar um Local com o endereço informado, verifique e tente novamente");
                                    System.out.println("Aperte a tecla enter para continuar...");
                                    input.nextLine();
                                    break;
                                }
                                while(internalOptionLocal != 0){
                                    System.out.println("Escolha o que voccê deseja fazer com o Local selecionado previamente:");
                                    System.out.println("1 - Alterar o endereço do Local");
                                    System.out.println("2 - Escolher outro Local para atualizar");
                                    System.out.println("0 - Voltar para a tela inicial");
                                    internalOptionLocal = input.nextInt();
                                    input.nextLine();

                                    switch(internalOptionLocal){
                                        case 1:
                                            System.out.println("Informe o novo endereço do Local:");
                                            String newAddressName = input.nextLine();
                                            boolean duplicatedAddressName = false;
                                            for(Local l : locals){
                                                if(l != localUpdate && l.getAddress() != null && newAddressName.equalsIgnoreCase(l.getAddress())){
                                                    duplicatedAddressName = true;
                                                    System.out.println("Já existe um local com esse endereço no sistema, verifique e tente novamente");
                                                    System.out.println("Aperte a tecla enter para continuar...");
                                                    input.nextLine();
                                                    break;
                                                }
                                            }
                                            if(duplicatedAddressName){
                                               break;
                                            }
                                            localUpdate.setAddress(newAddressName);
                                            System.out.println("Endereço do Local, atualizado com sucesso!");
                                            System.out.println("Aperte a tecla enter para continuar...");
                                            input.nextLine();
                                            break;

                                        case 2:
                                            break;

                                        case 0:
                                            break;

                                        default:
                                            break;
                                    }
                                }
                                break;

                            case 4:

                                break;

                            case 0:
                                System.out.println("Voltando para a página inicial...");
                                break;

                            default:
                                System.out.println("A opção informada não corresponde a nenhuma funcionalidade da página, verifique e tente novamente.");
                                System.out.println("Aperte a teclar Enter para continuar...");
                                input.nextLine();
                                break;
                        }
                    }
                    break;

                case 5:
                    while(option != 0) {
                        System.out.println("Escolha a funcionalidade que deseja utilizar:");
                        System.out.println("1 - Excluir Aluno");
                        System.out.println("2 - Excluir Professor");
                        System.out.println("3 - Excluir Local");
                        System.out.println("4 - Excluir Seminário");
                        System.out.println("0 - Voltar para página inicial");
                        option = input.nextInt();
                        input.nextLine();

                        switch (option) {
                            case 1:
                                System.out.println("Digite o nome do aluno que você deseja excluir:");
                                String studentNameRemove = input.nextLine();
                                boolean removedStudent = false;
                                for(Aluno std : students){
                                    if(std.getName().equalsIgnoreCase(studentNameRemove)){
                                        if(std.getSeminar() != null){
                                            for (Seminarios s : seminars){
                                                if(s.getTitle().equalsIgnoreCase(std.getSeminar().getTitle())){
                                                    s.getStudents().remove(std);
                                                    std.setSeminar(null);
                                                }
                                            }
                                        }
                                        students.remove(std);
                                        std = null;
                                        removedStudent = true;
                                        System.out.println("Estudante removido com sucesso!");
                                        break;
                                    }
                                }
                                if(!removedStudent){
                                    System.out.println("Não foi possível encontrar um estudante com o nome informado, verifique e tente novamente");
                                }
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 2:
                                System.out.println("Digite o nome do professor que você deseja excluir");
                                String professorNameRemove = input.nextLine();
                                boolean removedProfessor = false;
                                for(Professor p : professors){
                                    if(p.getName().equalsIgnoreCase(professorNameRemove)){
                                        if(p.getSeminars() != null){
                                            for (Seminarios s : seminars){
                                                if(s.getProfessor() != null && s.getProfessor() == p){
                                                    s.setProfessor(null);
                                                }
                                            }
                                            p.getSeminars().clear();
                                        }
                                        professors.remove(p);
                                        p = null;
                                        removedProfessor = true;
                                        System.out.println("Professor removido com sucesso!");
                                        break;
                                    }
                                }
                                if(!removedProfessor){
                                    System.out.println("Não foi possível encontrar um professor com o nome informado, verifique e tente novamente");
                                }
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 3:
                                System.out.println("Digite o endereço do local que você deseja excluir");
                                String localAddressRemove = input.nextLine();
                                boolean removedLocal = false;
                                boolean possibleRemoveLocal = true;
                                for(Local l : locals){
                                    if(l.getAddress().equalsIgnoreCase(localAddressRemove)){
                                        if(l.getSeminars() != null && !l.getSeminars().isEmpty()){
                                            possibleRemoveLocal = false;
                                            System.out.println("O Local está vinculado à pelo menos um seminário, faça a alteração de local nos seguintes seminários e tente novamente:");
                                            for(Seminarios s : l.getSeminars()) {
                                                System.out.println("- " + s.getTitle());
                                            }
                                            break;
                                        }
                                        if(possibleRemoveLocal){
                                            locals.remove(l);
                                            l = null;
                                            removedLocal = true;
                                            System.out.println("Local removido com sucesso!");
                                            break;
                                        }
                                    }
                                }
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 4:
                                System.out.println("Digite o título do seminário que você deseja excluir");
                                String seminarTitleRemove = input.nextLine();
                                boolean removedSeminar = false;
                                int counter = 0;
                                for(Seminarios s : seminars){
                                    if(s.getTitle().equalsIgnoreCase(seminarTitleRemove)){
                                        if(s.getStudents() != null){
                                            for(Aluno std : s.getStudents()){
                                                std.setSeminar(null);
                                            }
                                            s.getStudents().clear();
                                        }
                                        if(s.getProfessor() != null){
                                            if(s.getProfessor().getSeminars() != null){
                                                for(Seminarios s1: s.getProfessor().getSeminars()){
                                                    if(s1.getTitle().equalsIgnoreCase(seminarTitleRemove)){
                                                        s.getProfessor().getSeminars().remove(counter);
                                                        break;
                                                    }
                                                    counter++;
                                                }
                                            }
                                        }
                                        counter = 0;
                                        if(s.getLocal() != null){
                                            if(s.getLocal().getSeminars() != null){
                                                for(Seminarios s2 : s.getLocal().getSeminars()){
                                                    if(s2.getTitle().equalsIgnoreCase(seminarTitleRemove)){
                                                        s.getLocal().getSeminars().remove(counter);
                                                        break;
                                                    }
                                                    counter++;
                                                }
                                            }
                                        }
                                        seminars.remove(s);
                                        s = null;
                                        removedSeminar = true;
                                        System.out.println("Seminario removido com sucesso!");
                                        break;
                                    }
                                }
                                if(!removedSeminar){
                                    System.out.println("Não foi possível encontrar um seminário com o título informado, verifique e tente novamente");
                                }
                                System.out.println("Aperte a tecla enter para continuar...");
                                input.nextLine();
                                break;

                            case 0:
                                System.out.println("Voltando para a página inicial...");
                                break;

                            default:
                                System.out.println("A opção informada não corresponde a nenhuma funcionalidade da página, verifique e tente novamente.");
                                System.out.println("Aperte a teclar Enter para continuar...");
                                input.nextLine();
                                break;
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o Sistema...");
                    break;

                default:
                    System.out.println("A opção informada não corresponde a nenhuma página de funcionalidades do Sistema, verifique e tente novamente.");
                    System.out.println("Aperte a teclar Enter para continuar...");
                    input.nextLine();
                    break;
            }
        }
    }
}