package br.padroes.strategy.app;

import br.padroes.strategy.model.Disciplina;
import br.padroes.strategy.strategy.Aritmetica;
import br.padroes.strategy.strategy.Geometrica;
import br.padroes.strategy.strategy.MediaStrategy;
/**
 *
 * @author phpup
 */

public class Main {
    public static void main(String[] args) {
        System.out.println("🎓 SISTEMA DE CÁLCULO DE MÉDIAS - STRATEGY PATTERN\n");
        
        // Teste com Média Aritmética
        System.out.println("=== MÉDIA ARITMÉTICA ===");
        MediaStrategy estrategiaAritmetica = new Aritmetica();
        Disciplina disciplina1 = new Disciplina(estrategiaAritmetica);
        
        disciplina1.setNome("Padrões de Desenvolvimento");
        disciplina1.setP1(10.0);
        disciplina1.setP2(5.0);
        disciplina1.calcularMedia();
        
        System.out.printf("P1: %.2f  P2: %.2f  Média: %.2f  Situação: %s%n",
                disciplina1.getP1(), disciplina1.getP2(), 
                disciplina1.getMedia(), disciplina1.getSituacao());
        
        // Teste com Média Geométrica
        System.out.println("\n=== MÉDIA GEOMÉTRICA ===");
        MediaStrategy estrategiaGeometrica = new Geometrica();
        Disciplina disciplina2 = new Disciplina(estrategiaGeometrica);
        
        disciplina2.setNome("Padrões de Desenvolvimento");
        disciplina2.setP1(10.0);
        disciplina2.setP2(5.0);
        disciplina2.calcularMedia();
        
        System.out.printf("P1: %.2f  P2: %.2f  Média: %.2f  Situação: %s%n",
                disciplina2.getP1(), disciplina2.getP2(), 
                disciplina2.getMedia(), disciplina2.getSituacao());
        
        // Demonstração de troca de estratégia
        System.out.println("\n=== TROCA DINÂMICA DE ESTRATÉGIA ===");
        Disciplina disciplina3 = new Disciplina(new Aritmetica());
        disciplina3.setNome("Matemática");
        disciplina3.setP1(6.0);
        disciplina3.setP2(8.0);
        disciplina3.calcularMedia();
        
        System.out.println("Com Aritmética:");
        System.out.printf("P1: %.2f  P2: %.2f  Média: %.2f  Situação: %s%n",
                disciplina3.getP1(), disciplina3.getP2(), 
                disciplina3.getMedia(), disciplina3.getSituacao());
        
        // Troca para Geométrica
        disciplina3.setEstrategia(new Geometrica());
        disciplina3.calcularMedia();
        
        System.out.println("Com Geométrica:");
        System.out.printf("P1: %.2f  P2: %.2f  Média: %.2f  Situação: %s%n",
                disciplina3.getP1(), disciplina3.getP2(), 
                disciplina3.getMedia(), disciplina3.getSituacao());
    }
}