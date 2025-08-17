package br.com.jmorais;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class GrupoAluno {
	
	public static void main(String args[]) {
		// TODO Auto-generated method stub;
		Scanner sc = new Scanner(System.in);
		
		List<String> masculinos = new ArrayList<>();
		List<String> femininos = new ArrayList<>();
		
		
		System.out.println("Quantos alunos deseja cadastrar?");
		int qtdAlunos = sc.nextInt();
		sc.nextLine();
		
		for(int i = 1; i <= qtdAlunos; i++) {
			System.out.println("Alunos" + i + ":");
			System.out.println("Digite o nome?");
			String nome = sc.nextLine();
			
			System.out.print("Digite o sexo M/F?");
			String sexo = sc.nextLine();
			
			if (sexo.equals("M")) {
				masculinos.add(nome);
				
			}else if (sexo.equals("F")) {
				femininos.add(nome);
			}else {
				System.out.println("Sexo inválido! Não será adicionado a nenhum grupo. digite M/F");
			}
			
			
		}
		
		System.out.println("-- Grupo de meninos --");
		for(String nome : masculinos) {
			System.out.println(nome);
			
		}
		System.out.println("-- Grupo feminino --");
		for (String nome : femininos) {
			System.out.println(nome);		
		}
	    sc.close();
	    
    }

	
}
