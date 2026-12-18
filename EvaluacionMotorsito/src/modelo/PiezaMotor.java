package modelo;

import enums.TipoMotor;

public class PiezaMotor extends Pieza{
	private int cantidadPistoes;
	private TipoMotor tipoMotor;
	private float eficienciaOTTO;
	private float pgm;
	
	public float calculoPGM() {
		
		pgm = (tipoMotor.multiplicador*500);
		
		return pgm;
		
	}
	
	public void admision() {
		System.out.println("admision");
	}
	
	public void compresion() {
		System.out.println("compresion");
	}
	
	public void combustion() {
		System.out.println("combustion");
	}
	
	public void escape() {
		System.out.println("escape");
	}
	
	public void encendido(PiezaTanqueCombustible tanque) {
		float consumoActivo = (float) (5.0*eficienciaOTTO);
		tanque.consumir(consumoActivo);
	}

}
