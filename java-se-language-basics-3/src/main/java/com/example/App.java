void main() {
	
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
	*/
	
	String palabra = IO.readln("Suministre una palabra, por favor");
	
	// IO.println("La palabra suministrada es: " + palabra);
	
	String s = "";
	
	for (int i = 0; i <= 5; i++) {
		if (palabra.equals("EXIT"))
			break;
		s += palabra + " ";
		palabra = IO.readln("Suministre otra palabra, por favor ");
	}
	
	IO.println("Resultado; " + s);
	
}
