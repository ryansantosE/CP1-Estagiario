package br.com.fiapride.model;

import br.com.fiapride.model.veiculos;

 public class principal {
 public static void main(String[] args) {

 veiculos v1 = new veiculos();
 v1.individuo = "Carlos";
 v1.placa = "ABC-1234";
 v1.gasolina = -10;
 v1.adicionarGasolina(50);
 v1.gastouCombustivel(100);
System.out.println("Dono: " + v1.individuo + " | Placa: " + v1.placa + " | Gasolina: " + v1.gasolina);

 }
}
