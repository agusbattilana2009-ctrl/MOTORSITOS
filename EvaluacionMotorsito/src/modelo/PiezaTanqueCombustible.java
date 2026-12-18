package modelo;

import enums.TipoMotor;

public class PiezaTanqueCombustible extends Pieza{
	private int capacidadMaxima;
	private float nivelCarga;
	private TipoMotor tipoCombustible;
	
	public float recargarse(TipoMotor tipoCombustibleNuevo, float cantidadCarga) {
		if(tipoCombustible != this.tipoCombustible) {
			System.out.println("El tipo de combustible no es correcto");
		}else if(nivelCarga<10) {
			nivelCarga+=cantidadCarga;
			
		}return nivelCarga;
		
	}
	
	public float consumir(float consumeCombustible) {
		if(nivelCarga>0) {
			nivelCarga-=consumeCombustible;
		}return nivelCarga;
		
	}

	public int getCapacidadMaxima() {
		return capacidadMaxima;
	}

	public void setCapacidadMaxima(int capacidadMaxima) {
		this.capacidadMaxima = capacidadMaxima;
	}

	public float getNivelCarga() {
		return nivelCarga;
	}

	public void setNivelCarga(float nivelCarga) {
		this.nivelCarga = nivelCarga;
	}

	public TipoMotor getTipoCombustible() {
		return tipoCombustible;
	}

	public void setTipoCombustible(TipoMotor tipoCombustible) {
		this.tipoCombustible = tipoCombustible;
	}

}
