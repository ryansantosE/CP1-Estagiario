package br.com.fiapride.model;

 public class veiculos {

 public String individuo;
 public String placa;
 public int gasolina;
 
 public void adicionarGasolina(int v) {
 gasolina = gasolina + v;
 }

 public void gastouCombustivel(double v) {
 gasolina = (int) (gasolina - v);
 }
 }