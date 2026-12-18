package enums;

public enum TipoMotor {
	DIESEL(2),
	ELECTRICO(1),
	NAFTA(0.7f),
	GNC(0.5f);

	public float multiplicador;
	
	TipoMotor(float multiplicador){
	this.multiplicador = multiplicador;
		
	}
}