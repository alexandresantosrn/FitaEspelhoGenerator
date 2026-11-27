package controller;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Cargo;
import model.FitaEspelhoCargos;
import model.FitaEspelhoServidores;
import model.FitaEspelhoUnidades;
import model.Servidor;
import model.Unidade;

public class GeneralController {

	FitaEspelhoServidores fitaEspelhoServidores = new FitaEspelhoServidores();
	FitaEspelhoUnidades fitaEspelhoUnidades = new FitaEspelhoUnidades();
	FitaEspelhoCargos fitaEspelhoCargos = new FitaEspelhoCargos();
	Validator validador = new Validator();
	int qtdServidores;

	public void informarDadosInstituicao() {

		LocalDate dataAtual = LocalDate.now();

		String codigo = "00001", sigla = "UFRN";
		String mes = "" + dataAtual.getMonthValue();
		String ano = "" + dataAtual.getYear(), uniPagadora = "1", uf = "RN";

		String temp = "";

		try (Scanner input = new Scanner(System.in)) {
			/*
			 * Inserindo o código da instituição de forma hardcoded para facilitar o uso da
			 * aplicação.
			 */
			codigo = "1";

			System.out.print("\tInforme a sigla da instituição (" + sigla + "): ");
			temp = input.nextLine();
			if (!temp.isEmpty() && !temp.trim().isEmpty()) {
				sigla = temp;
			}

			System.out.print("\tInforme o mês desejado (" + mes + "): ");
			temp = input.nextLine();
			if (!temp.isEmpty() && !temp.trim().isEmpty()) {
				mes = temp;
			}

			System.out.print("\tInforme o ano desejado (" + ano + "): ");
			temp = input.nextLine();
			if (!temp.isEmpty() && !temp.trim().isEmpty()) {
				ano = temp;
			}

			System.out.print("\tInforme o código SIAPECAD da unidade pagadora (" + uniPagadora + "): ");
			temp = input.nextLine();
			if (!temp.isEmpty() && !temp.trim().isEmpty()) {
				uniPagadora = temp;
			}

			System.out.print("\tInforme a UF da unidade pagadora (" + uf + "): ");
			temp = input.nextLine();
			if (!temp.isEmpty() && !temp.trim().isEmpty()) {
				uf = temp;
			}

			fitaEspelhoServidores.setCodigo(codigo);
			fitaEspelhoServidores.setSigla(sigla);
			fitaEspelhoServidores.setMes(mes);
			fitaEspelhoServidores.setAno(ano);
			fitaEspelhoServidores.setUniPagadora(uniPagadora);
			fitaEspelhoServidores.setUf(uf);

			fitaEspelhoServidores.printCabecalho();
		}

		// Valida e atualiza algumas informações da fita.
		validador.validateDadosInstitucionais(fitaEspelhoServidores);
	}

	public void carregarDadosServidores() throws IOException {

		// Caminho de localização do arquivo de servidores.
		final Path path = Paths.get("arquivo_entrada", "servidores.txt");

		FileReader file = new FileReader(path.toString());
		try (BufferedReader leitor = new BufferedReader(file)) {
			// Variável de leitura da linha.
			String linha = leitor.readLine();

			while (linha != null) {

				Servidor servidor = new Servidor();

				String vector[] = linha.split(";");

				String siape = vector[0];
				String digitoSIAPE = vector[1];
				String nome = vector[2];
				String cpf = vector[3];
				String pis = vector[4];
				String nomeMae = vector[5];
				String sexo = vector[6];
				String dataNascimento = vector[7];
				String estadoCivil = vector[8];
				String escolaridade = vector[9];
				String codigoFormacao = vector[10];
				String nacionalidade = vector[11];
				String siglaNaturalidade = vector[12];
				String endereco = vector[13];
				String numero = vector[14];
				String complemento = vector[15];
				String bairro = vector[16];
				String municipio = vector[17];
				String cep = vector[18];
				String uf = vector[19];
				String rg = vector[20];
				String orgaoExpedidor = vector[21];
				String dataExpedicao = vector[22];
				String ufIdentidade = vector[23];
				String tituloEleitor = vector[24];
				String siglaRegime = vector[25];
				String situacaoServidor = vector[26];
				String banco = vector[27];
				String agencia = vector[28];
				String contaBancaria = vector[29];
				String jornada = vector[30];
				String dataCadastro = vector[31];
				String grupoCargo = vector[32];
				String cargo = vector[33];
				String classeCargo = vector[34];
				String nivelCargo = vector[35];
				String dataEntrada = vector[36];
				String dataSaida = vector[37];
				String unidadeLotacao = vector[38];
				String dataIngressoUnidade = vector[39];
				String admissaoOrgao = vector[40];
				String admissaoServicoPublico = vector[41];

				// Armazenando atributos pessoais do servidor.
				servidor.setSiape(siape);
				servidor.setDigitoSIAPE(digitoSIAPE);
				servidor.setNome(nome);
				servidor.setCpf(cpf);
				servidor.setPis(pis);
				servidor.setNomeMae(nomeMae);
				servidor.setSexo(sexo);
				servidor.setDataNascimento(dataNascimento);
				servidor.setEstadoCivil(estadoCivil);
				servidor.setEscolaridade(escolaridade);
				servidor.setCodigoFormacao(codigoFormacao);
				servidor.setNacionalidade(nacionalidade);
				servidor.setSiglaNaturalidade(siglaNaturalidade);
				servidor.setEndereco(endereco);
				servidor.setNumero(numero);
				servidor.setComplemento(complemento);
				servidor.setBairro(bairro);
				servidor.setMunicipio(municipio);
				servidor.setCep(cep);
				servidor.setUf(uf);
				servidor.setRg(rg);
				servidor.setOrgaoExpedidor(orgaoExpedidor);
				servidor.setDataExpedicao(dataExpedicao);
				servidor.setUfIdentidade(ufIdentidade);
				servidor.setTituloEleitor(tituloEleitor);

				// Armazenando atributos funcionais do servidor.
				servidor.setSiglaRegime(siglaRegime);
				servidor.setSituacaoServidor(situacaoServidor);
				servidor.setBanco(banco);
				servidor.setAgencia(agencia);
				servidor.setContaBancaria(contaBancaria);
				servidor.setJornada(jornada);
				servidor.setDataCadastro(dataCadastro);
				servidor.setGrupoCargo(grupoCargo);
				servidor.setCargo(cargo);
				servidor.setClasseCargo(classeCargo);
				servidor.setNivelCargo(nivelCargo);
				servidor.setDataEntrada(dataEntrada);
				servidor.setDataSaida(dataSaida);
				servidor.setUnidadeLotacao(unidadeLotacao);
				servidor.setDataIngressoUnidade(dataIngressoUnidade);
				servidor.setAdmissaoOrgao(admissaoOrgao);
				servidor.setAdmissaoServicoPublico(admissaoServicoPublico);

				// Adicionando servidor a lista de servidores.
				fitaEspelhoServidores.addServidores(servidor);

				// Valida e atualiza os dados pessoais dos servidores.
				validador.validateDadosPessoais(servidor);

				// Valida e atualiza os dados funcionais dos servidores
				validador.validateDadosFuncionais(servidor);

				qtdServidores++;
				fitaEspelhoServidores.setQtdServidores(Integer.toString(qtdServidores));
				validador.validateQtdServidores(fitaEspelhoServidores);

				linha = leitor.readLine();
			}
		}

	}

	public void exportarArquivoServidores() throws IOException, InterruptedException {

		String nomeArquivoSaida = "fita_espelho_" + fitaEspelhoServidores.getMes() + "_"
				+ fitaEspelhoServidores.getAno() + ".txt";

		Path caminhoSaida = Paths.get("arquivo_saida", nomeArquivoSaida);
		FileWriter arquivo = new FileWriter(caminhoSaida.toString());

		PrintWriter escritor = new PrintWriter(arquivo);

		// Recuperando servidores da lista de servidores.
		List<Servidor> servidores = new ArrayList<>();
		servidores = fitaEspelhoServidores.getServidores();

		// Registrando dados da instituição no arquivo.
		escritor.print(fitaEspelhoServidores.getConstante()); // Constantes com zeros.
		escritor.print(fitaEspelhoServidores.getNome()); // Nome: SIAPEFITAESP.
		escritor.print(fitaEspelhoServidores.getCodigo()); // Código da instituição.
		escritor.print(fitaEspelhoServidores.getSigla()); // Sigla da instituição.
		escritor.print(fitaEspelhoServidores.getMes()); // Mês de referência.
		escritor.print(fitaEspelhoServidores.getAno()); // Ano de referência.
		escritor.print(fitaEspelhoServidores.getFiller1()); // Filler do Header0.
		escritor.print("\n");

		// Registrando dados pessoais dos servidores nas próximas linhas
		for (Servidor servidor : servidores) {
			// Registro dos dados pessoais dos servidores (Linha 2).
			escritor.print(fitaEspelhoServidores.getUniPagadora()); // Siapecad da unidade pagadora.
			escritor.print(servidor.getSiape()); // Siape do servidor.
			escritor.print(servidor.getDigitoSIAPE()); // Dígito Siape do servidor.
			escritor.print("1"); // Código de registro 1.
			escritor.print(fitaEspelhoServidores.getUf());
			escritor.print(servidor.getNome()); // Nome do servidor.
			escritor.print(servidor.getCpf()); // Cpf do servidor.
			escritor.print(servidor.getPis()); // Pis do servidor.
			escritor.print(servidor.getNomeMae()); // Nome da mãe do servidor.
			escritor.print(servidor.getSexo()); // Sexo do servidor.
			escritor.print(servidor.getDataNascimento()); // Data de Nascimento do servidor.
			escritor.print(servidor.getEstadoCivil()); // Código(DB) do estado civil do servidor.
			escritor.print(servidor.getEscolaridade()); // Código(DB) da escolaridade do servidor.
			escritor.print(servidor.getCodigoFormacao()); // Código(DB) da formação do servidor.
			escritor.print(servidor.getFiller2());
			escritor.print(servidor.getNacionalidade()); // Valor padrão: 1.
			escritor.print(servidor.getSiglaNaturalidade()); // Ex: RN
			escritor.print("000"); // Dados do país (Em geral vem com valor 0)
			escritor.print(servidor.getFiller3()); // Filler.
			escritor.print(servidor.getEndereco()); // Endereço do servidor.
			escritor.print(servidor.getNumero()); // Número da residência do servidor.
			escritor.print(servidor.getComplemento());
			escritor.print(servidor.getBairro());
			escritor.print(servidor.getMunicipio());
			escritor.print(servidor.getCep());
			escritor.print(servidor.getUf());
			escritor.print(servidor.getRg());
			escritor.print(servidor.getOrgaoExpedidor());
			escritor.print(servidor.getDataExpedicao());
			escritor.print(servidor.getUfIdentidade());
			escritor.print(servidor.getTituloEleitor());
			escritor.print(servidor.getFiller4());
			escritor.print("\n");

			// Registro dos dados funcionais dos servidores (Linha 3).
			escritor.print(fitaEspelhoServidores.getUniPagadora());
			escritor.print(servidor.getSiape());
			escritor.print(servidor.getDigitoSIAPE());
			escritor.print("2");
			escritor.print(fitaEspelhoServidores.getUf());
			escritor.print(servidor.getSiglaRegime());
			escritor.print(servidor.getSituacaoServidor());
			escritor.print("000000"); // Carteira de trabalho
			escritor.print("       "); // Dados complementares da carteira
			escritor.print(servidor.getBanco());
			escritor.print(servidor.getAgencia());
			escritor.print(servidor.getContaBancaria());
			escritor.print("00000000000"); // Dados de FGTS
			escritor.print("                   "); // Dados complementares do FGTS
			escritor.print(servidor.getJornada());
			escritor.print("00"); // Percentual de tempo de serviço
			escritor.print(servidor.getDataCadastro());
			escritor.print(" "); // Supressão de pagamento
			escritor.print("0000000000000000"); // Dados de pagamento e proporcionalidade
			escritor.print(servidor.getGrupoCargo());
			escritor.print(servidor.getCargo());
			escritor.print(servidor.getClasseCargo());
			escritor.print(servidor.getNivelCargo());
			escritor.print(servidor.getDataEntrada());
			escritor.print(servidor.getDataSaida());
			escritor.print("   "); // Sigla Função
			escritor.print("00000"); // Código Função
			escritor.print("   "); // Escolaridade Função
			escritor.print("0000000000000000000000000"); // Dados complementares da função
			escritor.print("   "); // Sigla Nova Função
			escritor.print("00000"); // Código Nova Função
			escritor.print("   "); // Escolaridade Nova Função
			escritor.print("00000000000000000000000000000"); // Dados complementares da nova função
			escritor.print(servidor.getUnidadeLotacao()); // Código SIAPECAD da unidade de lotação
			escritor.print(servidor.getDataIngressoUnidade()); // Data de ingresso do servidor na unidade
			// escritor.print(
			// "00000000000000000000000000000000 000000000000000000000000000
			// 00000000000000000000000 00000000 000000000000000 00000000 0000
			// 000000000000000000000000 00000000
			// 0000000000000000000000000000000000000000000000000000000000000000000000000 0
			// 00000000000000000 00000000000000000000000000000000000000000000000000000000000
			// 00000000000000000000000 SSSSSSSSSSSSSSSSSSSSS");
			escritor.print("0000000000000000000");
			escritor.print(servidor.getAdmissaoOrgao()); // Data de admissão no órgão.
			escritor.print("00000");
			escritor.print("      ");
			escritor.print("0000000000000");
			escritor.print(servidor.getAdmissaoServicoPublico());
			escritor.print(
					"000000     00000000000000000000000         00000000                                        000000000000000         00000000               0000 000000000000000000000000         00000000   0000000000000000000000000000000000000000000000000000000000000000000000000 0                                                                        00000000000000000 00000000000000000000000000000000000000000000000000000000000         00000000000000000000000         SSSSSSSSSSSSSSSSSSSSS");
			escritor.print("\n");
		}

		escritor.print("999999999999999999");
		escritor.print(fitaEspelhoServidores.getQtdServidores()); // Quantidade de servidores
		escritor.print(fitaEspelhoServidores.getFillerFim());

		arquivo.close();

		String anim = "|/-\\";
		System.out.println("\n");
		System.out.flush();
		for (int x = 0; x < 100; x++) {
			String progresso = "\r processando arquivo ... " + anim.charAt(x % anim.length()) + " " + x + "%";
			System.out.write(progresso.getBytes());
			Thread.sleep(30);
		}
		System.out.flush();

		Thread.sleep(1000);
		System.out.println("\n");
		System.out.println("Arquivo FITA ESPELHO gerado com SUCESSO!\nSalvo em: " + "/arquivo_saida");
	}

	public void carregarDadosUnidades() throws IOException {

		// Caminho de localização do arquivo de unidades.
		final Path path = Paths.get("arquivo_entrada", "unidades.txt");

		FileReader file = new FileReader(path.toString());
		try (BufferedReader leitor = new BufferedReader(file)) {
			// Variável de leitura da linha.
			String linha = leitor.readLine();

			while (linha != null) {

				Unidade unidade = new Unidade();

				String vector[] = linha.split(";");

				unidade.setIdUnidade(vector[0]);
				unidade.setNome(vector[1]);
				unidade.setSigla(vector[2]);
				unidade.setUf(vector[3]);
				unidade.setIdUnidadePagadora("1"); // Seta a unidade raiz como pagadora.
				unidade.setUnidadeGestora("1"); // String fixa.
				unidade.setUnidadeAntecedente(vector[4]);

				// Adicionando unidade a lista de unidades.
				fitaEspelhoUnidades.addUnidade(unidade);

				// Valida e atualiza dados das unidades.
				validador.validateUnidades(unidade);

				linha = leitor.readLine();
			}
		}

		List<Unidade> unidadesPopuladas = fitaEspelhoUnidades.getUnidades();

		for (Unidade unidade : unidadesPopuladas) {
			validador.validateHierarquia(unidade, unidadesPopuladas);
			validador.formatUnidadeAntecedente(unidade);
		}
	}

	public void exportarArquivoUnidades() throws IOException, InterruptedException {
		String nomeArquivoSaida = "fita_espelho_unidades.txt";

		Path caminhoSaida = Paths.get("arquivo_saida", nomeArquivoSaida);
		FileWriter arquivo = new FileWriter(caminhoSaida.toString());

		PrintWriter escritor = new PrintWriter(arquivo);

		// Recuperando unidades da lista de unidades.
		List<Unidade> unidades = new ArrayList<>();
		unidades = fitaEspelhoUnidades.getUnidades();

		for (Unidade unidade : unidades) {
			escritor.print(unidade.getIdUnidade()); // Id da unidade.
			escritor.print(unidade.getNome());
			escritor.print(unidade.getSigla());
			escritor.print(unidade.getUf());
			escritor.print(unidade.getIdUnidadePagadora());
			escritor.print(unidade.getUnidadeGestora());
			escritor.print(unidade.getUnidadeAntecedente());

			escritor.print("\n");
		}

		arquivo.close();

		String anim = "|/-\\";
		System.out.println("\n");
		System.out.flush();
		for (int x = 0; x < 100; x++) {
			String progresso = "\r processando arquivo ... " + anim.charAt(x % anim.length()) + " " + x + "%";
			System.out.write(progresso.getBytes());
			Thread.sleep(30);
		}
		System.out.flush();

		Thread.sleep(1000);
		System.out.println("\n");
		System.out.println("Arquivo UNIDADES gerado com SUCESSO!\nSalvo em: " + "/arquivo_saida");

	}

	public void carregarDadosCargos() throws IOException {
		// Caminho de localização do arquivo de unidades.
		final Path path = Paths.get("arquivo_entrada", "cargos.txt");

		FileReader file = new FileReader(path.toString());
		try (BufferedReader leitor = new BufferedReader(file)) {
			// Variável de leitura da linha.
			String linha = leitor.readLine();

			while (linha != null) {

				Cargo cargo = new Cargo();

				String vector[] = linha.split(";");

				cargo.setId(vector[0]);
				cargo.setDenominacao(vector[1]);
				cargo.setEscolaridade(vector[2]);

				// Adicionando cargo a lista de cargos.
				fitaEspelhoCargos.addCargo(cargo);

				// Valida e atualiza dados dos cargos.
				validador.validateCargos(cargo);

				linha = leitor.readLine();
			}
		}
	}

	public void exportarArquivoCargos() throws IOException, InterruptedException {
		String nomeArquivoSaida = "fita_espelho_cargos.txt";

		Path caminhoSaida = Paths.get("arquivo_saida", nomeArquivoSaida);
		FileWriter arquivo = new FileWriter(caminhoSaida.toString());

		PrintWriter escritor = new PrintWriter(arquivo);

		// Recuperando cargos da lista de cargos.
		List<Cargo> cargos = new ArrayList<>();
		cargos = fitaEspelhoCargos.getCargos();

		// Registrando dados dos cargos
		for (Cargo cargo : cargos) {
			escritor.print(cargo.getId());
			escritor.print(cargo.getDenominacao());
			escritor.print(cargo.getEscolaridade());

			escritor.print("\n");
		}

		arquivo.close();

		String anim = "|/-\\";
		System.out.println("\n");
		System.out.flush();
		for (int x = 0; x < 100; x++) {
			String progresso = "\r processando arquivo ... " + anim.charAt(x % anim.length()) + " " + x + "%";
			System.out.write(progresso.getBytes());
			Thread.sleep(30);
		}
		System.out.flush();

		Thread.sleep(1000);
		System.out.println("\n");
		System.out.println("Arquivo CARGOS gerado com SUCESSO!\nSalvo em: " + "/arquivo_saida");
	}

}
