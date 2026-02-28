package controller;

public class ConverterBinarioController {

	public ConverterBinarioController() {
		super();
	}
	
	public String converter(int n) {
//		Condição de parada
		if (n < 2) {
			return String.valueOf(n);
		} else {
//			Chamada da recursiva
			return converter(n / 2) + String.valueOf(n % 2);
		}
	}
}
