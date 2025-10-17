import java.time.LocalDate;
import java.time.LocalDateTime;

import models.Gerente;
import models.Secretaria;
import models.Operador;
import models.RegistroPonto;

public class GerenciarControlePonto {
    public static void main(String[] args) throws InterruptedException {
        Gerente g1 = new Gerente(); 
        g1.setDocumento("123.456.789-00");         
        g1.setEmail("joao.barbosa@empresa.com");   
        g1.setIdFunc(1001);                        
        g1.setLogin("jbarbosa");                   
        g1.setNome("João Barbosa");                
        g1.setSenha("SenhaForte@123");     

        Secretaria s1 = new Secretaria();
        s1.setDocumento("987.654.321-00");
        s1.setEmail("maria.silva@empresa.com");
        s1.setIdFunc(1002);
        s1.setNome("Maria da Silva");
        s1.setRamal("203");
        s1.setTelefone("(11) 98765-4321");

        Operador op1 = new Operador();
        op1.setDocumento("321.654.987-00");
        op1.setEmail("carlos.souza@empresa.com");
        op1.setIdFunc(1003);
        op1.setNome("Carlos Souza");
        op1.setValorHora(35.50);

        RegistroPonto registro = new RegistroPonto();
        registro.setDataRegistro(LocalDate.now());

        registro.setFunc(g1);
        registro.setHoraEntrada(LocalDateTime.now());
        registro.apresentarRegistroPonto();
        System.out.println();
        Thread.sleep(1000);

        registro.setFunc(op1);
        registro.setHoraEntrada(LocalDateTime.now());
        registro.apresentarRegistroPonto();
        System.out.println();
        Thread.sleep(1000);

        registro.setFunc(s1);
        registro.setHoraEntrada(LocalDateTime.now());
        registro.apresentarRegistroPonto();
        System.out.println();
        Thread.sleep(1000);

        registro.setFunc(g1);
        registro.setHoraSaida(LocalDateTime.now());
        registro.apresentarRegistroPonto();
        System.out.println();
        Thread.sleep(1000);

        registro.setFunc(op1);
        registro.setHoraSaida(LocalDateTime.now());
        registro.apresentarRegistroPonto();
        System.out.println();
        Thread.sleep(1000);

        registro.setFunc(s1);
        registro.setHoraSaida(LocalDateTime.now());
        registro.apresentarRegistroPonto();
    }
}
