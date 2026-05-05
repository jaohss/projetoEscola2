package com.example.projetoescola;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.projetoescola.models.CategoriaCurso;
import com.example.projetoescola.models.Curso;
import com.example.projetoescola.models.Informacao;
import com.example.projetoescola.models.Professor;
import com.example.projetoescola.repositories.CategoriaCursoRepository;
import com.example.projetoescola.repositories.CursoRepository;
import com.example.projetoescola.repositories.ProfessorRepository;

@SpringBootApplication
public class ProjetoescolaApplication {

    // private final float valorDesconto;
	@Bean
	public CommandLineRunner init(
		//injeção de dependência
		//aula 7/04
		@Autowired CursoRepository cursoRepository, @Autowired CategoriaCursoRepository categoriaCursoRepository, @Autowired ProfessorRepository professorRepository, @Autowired Informacao informacao, @Autowired @Qualifier("valorBonus") Float valorBonus, @Autowired @Qualifier("valorDesconto") Float valorDesconto) {
		return args -> {

				// id == null -> Inserte
				//id != null -> Update

				//INFOS DO SISTEMA
				System.out.println("*** Bônus: R$ "+ valorBonus + "***");
				System.out.println("*** Desconto: R$ "+ valorDesconto + "***");
				System.out.println("*** INFORMAÇÕES DO SISTEMA ***");
				System.out.println(informacao);

				// INSERIR CATEGORIA
				System.out.println("*** INSERINDO CATEGORIA ***");
				CategoriaCurso cc1 = new CategoriaCurso(null, "Tecnologia", null);
				cc1 = categoriaCursoRepository.save(cc1);
				CategoriaCurso cc2 = new CategoriaCurso(null, "Engenharia", null);
				cc2 = categoriaCursoRepository.save(cc2);

				//INSERIR CURSO
				System.out.println("*** INSERINDO CURSO ***");
				Curso c1 = new Curso(null, "ADS", 2000,cc1, null);
				Curso c2 = new Curso(null, "JD", 2100,cc1, null);
				Curso c3 = new Curso(null, "Engenharia quimica", 5000, cc2, null );
				Curso c4 = new Curso(null, "Engenharia ambiental", 4680, cc2, null );

				c1 = cursoRepository.save(c1); //Inserir no JPA
				c2 = cursoRepository.save(c2); //Inserir no JPA
				c3 = cursoRepository.save(c3); //Inserir no JPA
				c4 = cursoRepository.save(c4); //Inserir no JPA


				//Editar no JPA
				System.out.println("***EDITANDO CURSO***");
				c1.setNome("Análise e desenvolvimento de sistemas");
				c1.setCategoriaCurso(cc1);
				c1 = cursoRepository.save(c1);

				c2.setNome("Jogos digitais");
				c2.setCategoriaCurso(cc1);
				c2 = cursoRepository.save(c2);

				// LISTAR CURSOS QUE COMEÇAM COM A LETRA A
				List<Curso> cursos = cursoRepository.findByNomeLike("A%"); //Busca todos os cursos cujo nome começa com A
				System.out.println("*** CURSO ENCONTRADOS COM A LETRA A ***");
				cursos.stream().map(Curso::getNome).forEach(System.out::println);

				//LISTAR CURSOS QUE COMEÇAM COM A LETRA E
				cursos = cursoRepository.findByNomeLike("E%"); //Busca todos os cursos cujo nome começa com E
				System.out.println("*** CURSO ENCONTRADOS COM A LETRA E ***");
				cursos.stream().map(Curso::getNome).forEach(System.out::println);

				//LISTAR TODOS OS CURSOS
				System.out.println("LISTAR TODOS OS CURSOS");
				cursos = cursoRepository.findAll();
				for(Curso c : cursos){
					System.out.println(c.getNome());
				}

				//Aula dia 7/04
				//lista os cursos da categoria "Tecnologia"
				System.out.println("\n***CURSOS DA CATEGORIA TECNOLOGIA ***");
				cc1 = categoriaCursoRepository.findCategoriaFetchCurso(1L);
				cc1.getCursos().forEach(c -> System.out.println(c.getNome()));

				//EXCLUIR
				//System.out.println("***EXCLUIR CURSO***");
				//cursoRepository.delete(c2);
				// // cursoRepository.deleteById((long)1);
				

				// //INSERIR PROFESSOR
				System.out.println("*** INSERINDO PROFESSOR ***");
				Professor p1 = new Professor(null, "Claudio", 5600.69,List.of(c1,c2));
				Professor p2 = new Professor(null, "Joao", 2579.78,List.of(c1,c2) );
				Professor p3 = new Professor(null, "Josivaldo", 7890.90,List.of(c4,c2));
				Professor p4 = new Professor(null, "Windersson", 2980.99,List.of(c1) );
				Professor p5 = new Professor(null, "Cleitonvaldo", 1859.89,List.of(c3,c2) );
				Professor p6 = new Professor(null, "Marcelo", 4576.78,List.of(c1,c4) );
				//aula 7/04, inserindo lista de cursos no objeto de professores

				p1 = professorRepository.save(p1);
				p2 = professorRepository.save(p2);
				p3 = professorRepository.save(p3);
				p4 = professorRepository.save(p4);
				p5 = professorRepository.save(p5);
				p6 = professorRepository.save(p6);

				//LISTA OS PROFESSORES COM SALÁRIO MENOR OU IGUAL QUE 2981,99
				List<Professor> professores = professorRepository.findBySalarioLessThanEqual(2981.99);
				System.out.println("*** PROFESSORES ENCONTRADOS ***");
				professores.stream().map(Professor::getNome).forEach(System.out::println);
				

				professores = professorRepository.findBySalarioGreaterThan(5000.00);
				System.out.println("*** PROFESSORES ENCONTRADOS ***");
				professores.stream().map(Professor::getNome).forEach(System.out::println);

				//LISTA OS PROFESSORES COM O NOME WINDERSSON
				professores = professorRepository.findByNomeLike("Windersson"); //Busca todos os cursos cujo nome é Windersson
				System.out.println("*** PROFESSORES COM O NOME WINDERSSON ***");
				professores.stream().map(Professor::getNome).forEach(System.out::println);
			 };
		}

	public static void main(String[] args) {
		SpringApplication.run(ProjetoescolaApplication.class, args);
	}

}
