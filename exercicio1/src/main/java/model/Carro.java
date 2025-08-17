package model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Carro {
	private String placa;
	private String marca;
	private String modelo;
	private int ano;
	private String cor;
}
