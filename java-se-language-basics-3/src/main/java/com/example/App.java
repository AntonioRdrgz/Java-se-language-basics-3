void main() {
	
	/* El tipo String es inmutable.
	 * 
	 * Inmutable quiere decir que una vez contruido  no se puede modificar
	 * como el tipo Record, por ejemplo.
	 * 
	 * En la mayoria de las ocasiones utilizar un tipo String es correcto, 
	 * pero si vamos a realizar algun tipo de operacion de concatenacion
	 * de cadenas de caracteres, utilizar un tipo String daria como resultado
	 * la generacion de una gran cantidad de variables temporales que te
	 * podria consumir mucha memoria, en cuyo caso en lugar de utilizar
	 * un tipo String, se debe utilizar un Stringbuilder que si es mutable
	 * y no genera variables temporales que agotarian la memoria del equipo
	 *
	 *(Utilizamos el JSHELL para ejemplificar
	 */
	
	 // Utilizar el tipo StringBuilder
	StringBuilder s = new StringBuilder("Victor");
	s.append(" Rafael");
	s.append(" Machado");
	
	IO.println(s.toString());
	/* Para entender el ejemplo del uso de Stringboulder para concatenar
	 * vamos a utilizar una sentencia que explicaremos en profundidad en
	 * breve, que es la sentencia de control de flujo, for, que se utiliza
	 * para ejecutar un conjunto de sentencias que se conoce, a priori,
	 * la cantidad de veces que se va a ejecutar el grupo de sentencias
	*/
	/* A modo de ejemplo, para entender la sentencia for, vamos a pedir 
	 * por consola que se suministre una palabra y dicha palabra la vamos
	 * a ir concatenando en una variable de tipo String hasta que llegue
	 * al valor de 10 o la palabra recibida sea EXIT 
	 * */
	
	
	
	
	
	
	
	
	
	
	
	
}