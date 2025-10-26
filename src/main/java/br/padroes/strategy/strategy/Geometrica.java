package br.padroes.strategy.strategy;

/**
 * Estratégia de média geométrica: √(p1 × p2)
 * Aprovado se média >= 7.0
 */
/**
 *
 * @author phpup
 */

public class Geometrica implements MediaStrategy {
    
    @Override
    public double calcularMedia(double p1, double p2) {
        return Math.sqrt(p1 * p2);
    }
    
    @Override
    public String verificarSituacao(double media) {
        return media >= 7.0 ? "Aprovado" : "Reprovado";
    }
}