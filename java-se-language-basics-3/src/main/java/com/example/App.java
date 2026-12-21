void main() {
	
	/* 	 * https://docs.oracle.com/javase/tutorial/java/nutsandbolts/index.html
	 * 
	 * Los tipos de datos y operadores. 
	 * */
	
	byte a = 20;
	short b = 20;
	
	/* La expresion siguiente causa un error porque los operando se convierten al tipo int, y no se puede almacenar un int en un short. para solucionarlo hariamos un type casting, que en castellano se le dice simplemente un casteo( Forzar a convertir a un tipo concreto */ 
	
	// short resultado = a + b;
	
	// La expresion anterior con Type Casting o casteo seria:
	
	short resultado = (short) (a+b);
	
	// las sentencias de asignacion compuestas(Compound statements)
	 
	int x = 4;
	
	x = x + 6;
	
	IO.print("El resultado de la operacion: " + x);

	/*
	 * La sentencia x = x +6, no lo vas a encontrrar en el codigo de java en ningun lugar, pues aunque es perfectamente valido, utilizar una sentencia de asignacion compuesta es lo sugerido, no por que sea mas compacta solamente, si no por la convversiion de tipo implicita que hace que evita el CASTEO
	 *
	 * IMPORTANTE!!! El casteo(Type Casting) debe ser evitado en la medida de lo posible, porque no redondea, si no que trunca, para que una cifra más grande quepe dentro de un tipo de datos más pequeño
	 * 
	 * */
	
	x += 6; // x = x + 6
	
	short xx = 40;
	long yy = 20L;
	
	// xx = (short) xx + yy;
	
	xx += yy; // xx = xx + yy
	
	/* Operador de auto incremento y auto decremento.
	 * Para su explicacion, utilizaremos una herramienta que se llama jshell,
	 * que antes no existia en Java, que en python ha existido siempre,
	 * y que esta disponible desde hace algunas versiones de Java*/
	
	/* ¿Para que sirve el JSHELL?
	 * 
	 * permite evaluar expresiones complejas sin tener que crear metodos main
	 * ni clases.
	 * 
	 * cuando el operador de autoincremento (++) o autodecremento (--)
	 * esta solo en una expresion, da exactamente igual que vaya delante o detras
	 * No asi cuando esta en un expresion conjuntamente con otros operadores
	 * 
	 */
	int z = 1;
	
	++z;
	z++;
	
	// En una expresion, si importa donde se ubique el operador de autoincremento
	// o autodecremento --
	
	int j = 3 + ++z;
	j = 3 + z++;
}