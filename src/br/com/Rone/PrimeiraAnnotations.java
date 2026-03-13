package br.com.Rone;

@PrimeiraTabela(value = "Primeiro projeto Anottation", lista = "projeto", numeroCasa = 5)

public class PrimeiraAnnotations {
    @PrimeiraTabela(value = "add anotação por causa do value", lista = {"annotation", "annotation2"},numeroCasa = 50, valores = 50d)
    private String nome;
}
