package uniandes.dpoo.estructuras.logica;

import java.util.HashMap;

/**
 * Esta clase tiene un conjunto de métodos para practicar operaciones sobre arreglos de enteros y de cadenas.
 *
 * Todos los métodos deben operar sobre los atributos arregloEnteros y arregloCadenas.
 * 
 * No pueden agregarse nuevos atributos.
 * 
 * Implemente los métodos usando operaciones sobre arreglos (ie., no haga cosas como construir listas para evitar la manipulación de arreglos).
 */
public class SandboxArreglos
{
    /**
     * Un arreglo de enteros para realizar varias de las siguientes operaciones.
     * 
     * Ninguna posición del arreglo puede estar vacía en ningún momento.
     */
    private int[] arregloEnteros;

    /**
     * Un arreglo de cadenas para realizar varias de las siguientes operaciones
     * 
     * Ninguna posición del arreglo puede estar vacía en ningún momento.
     */
    private String[] arregloCadenas;

    /**
     * Crea una nueva instancia de la clase con los dos arreglos inicializados pero vacíos (tamaño 0)
     */
    public SandboxArreglos( )
    {
        arregloEnteros = new int[]{};
        arregloCadenas = new String[]{};
    }

    /**
     * Retorna una copia del arreglo de enteros, es decir un nuevo arreglo del mismo tamaño que contiene copias de los valores del arreglo original
     * @return Una copia del arreglo de enteros
     */
    public int[] getCopiaEnteros( )
    {
    	int[] arregloEnterosCopia = arregloEnteros.clone();
        return arregloEnterosCopia;
    }

    /**
     * Retorna una copia del arreglo de cadenas, es decir un nuevo arreglo del mismo tamaño que contiene copias de los valores del arreglo original
     * @return Una copia del arreglo de cadenas
     */
    public String[] getCopiaCadenas( )
    {
        String[] arregloCadenasCopia = arregloCadenas.clone();
    	return arregloCadenasCopia;
    }

    /**
     * Retorna la cantidad de valores en el arreglo de enteros
     * @return
     */
    public int getCantidadEnteros( )
    {
    	int cantidadEnteros = arregloEnteros.length;
        return cantidadEnteros;
    }

    /**
     * Retorna la cantidad de valores en el arreglo de cadenas
     * @return
     */
    public int getCantidadCadenas( )
    {
    	int cantidadCadenas = arregloCadenas.length;
        return cantidadCadenas;
    }

    /**
     * Agrega un nuevo valor al final del arreglo. Es decir que este método siempre debería aumentar en 1 la capacidad del arreglo.
     * 
     * @param entero El valor que se va a agregar.
     */
    public void agregarEntero( int entero )
    {
    	int[] copiaArregloEnteros = new int[arregloEnteros.length + 1];
    	
    	for(int i = 0; i < arregloEnteros.length; i++) {
    		copiaArregloEnteros[i] = arregloEnteros[i];
    	}
    	
    	copiaArregloEnteros[copiaArregloEnteros.length - 1] = entero;
    	
    	arregloEnteros = copiaArregloEnteros;
    }

    /**
     * Agrega un nuevo valor al final del arreglo. Es decir que este método siempre debería aumentar en 1 la capacidad del arreglo.
     * 
     * @param cadena La cadena que se va a agregar.
     */
    public void agregarCadena( String cadena )
    {
    	String[] copiaArregloCadenas = new String[arregloCadenas.length + 1];
    	
    	for(int i = 0; i < arregloCadenas.length; i++) {
    		copiaArregloCadenas[i] = arregloCadenas[i];
    	}
    	
    	copiaArregloCadenas[copiaArregloCadenas.length - 1] = cadena;
    	
    	arregloCadenas = copiaArregloCadenas;
    }

    /**
     * Elimina todas las apariciones de un determinado valor dentro del arreglo de enteros
     * @param valor El valor que se va eliminar
     */
    public void eliminarEntero( int valor )
    {
    	int contador = 0;
    	
    	for(int i = 0; i < arregloEnteros.length; i++) {
    		if(arregloEnteros[i] == valor) {
    			contador += 1;
    		}
    	}
    	
    	int[] copiaArregloEnteros = new int[arregloEnteros.length - contador];
    	int j = 0;
    	int k = 0;
    	
    	while(j < copiaArregloEnteros.length && k < arregloEnteros.length) {
    		
    		if(arregloEnteros[k] == valor) {
    			k++;
    		}
    		else {
    			copiaArregloEnteros[j] = arregloEnteros[k];
    			j++;
    			k++;
    		}
    	}
    	
    	arregloEnteros = copiaArregloEnteros;
    }

    /**
     * Elimina todas las apariciones de un determinado valor dentro del arreglo de cadenas
     * @param cadena La cadena que se va eliminar
     */
    public void eliminarCadena( String cadena )
    {
    	int contador = 0;
    	
    	for(int i = 0; i < arregloCadenas.length; i++) {
    		if(arregloCadenas[i] == cadena) {
    			contador += 1;
    		}
    	}
    	
    	String[] copiaArregloCadenas = new String[arregloCadenas.length - contador];
    	int j = 0;
    	int k = 0;
    	
    	while(j < copiaArregloCadenas.length && k < arregloCadenas.length) {
    		
    		if(arregloCadenas[k] == cadena) {
    			k++;
    		}
    		else {
    			copiaArregloCadenas[j] = arregloCadenas[k];
    			j++;
    			k++;
    		}
    	}
    	
    	arregloCadenas = copiaArregloCadenas;
    }

    /**
     * Inserta un nuevo entero en el arreglo de enteros.
     * 
     * @param entero El nuevo valor que debe agregarse
     * @param posicion La posición donde debe quedar el nuevo valor en el arreglo aumentado. Si la posición es menor a 0, se inserta el valor en la primera posición. Si la
     *        posición es mayor que el tamaño del arreglo, se inserta el valor en la última posición.
     */
    public void insertarEntero( int entero, int posicion )
    {
    	int[] copiaArregloEnteros = new int[arregloEnteros.length + 1];
    	int k = 0;
    	boolean registrado = false;
    	
    	for(int i = 0; i < copiaArregloEnteros.length; i++) {
    		if(posicion < 0 && !registrado) {
    			copiaArregloEnteros[0] = entero;
    			registrado = true;
    		}
    		else if(posicion > arregloEnteros.length && !registrado) {
    			copiaArregloEnteros[copiaArregloEnteros.length - 1] = entero;
    			registrado = true;
    			i--;
    		}
    		else if(i != posicion && k < arregloEnteros.length) {
    			copiaArregloEnteros[i] = arregloEnteros[k];
    			k++;
    		}
    		else if(i == posicion) {
    			copiaArregloEnteros[i] = entero;
    		}
    	}
    	
    	arregloEnteros = copiaArregloEnteros;
    }

    /**
     * Elimina un valor del arreglo de enteros dada su posición.
     * @param posicion La posición donde está el elemento que debe ser eliminado. Si el parámetro posicion no corresponde a ninguna posición del arreglo de enteros, el método
     *        no debe hacer nada.
     */
    public void eliminarEnteroPorPosicion( int posicion )
    {
        if (posicion < 0 || posicion >= arregloEnteros.length) {
            return;
        }

        int[] copia = new int[arregloEnteros.length - 1];
        for (int i = 0, j = 0; i < arregloEnteros.length; i++) {
            if (i != posicion) {
                copia[j] = arregloEnteros[i];
                j++;
            }
        }
        arregloEnteros = copia;
    }

    /**
     * Reinicia el arreglo de enteros con los valores contenidos en el arreglo del parámetro 'valores' truncados.
     * 
     * Es decir que si el valor fuera 3.67, en el nuevo arreglo de enteros debería quedar el entero 3.
     * @param valores Un arreglo de valores decimales.
     */
    public void reiniciarArregloEnteros( double[] valores )
    {
        arregloEnteros = new int[valores.length];
        
        for (int i = 0; i < valores.length; i++) {
            arregloEnteros[i] = (int) valores[i];
        }
    }

    /**
     * Reinicia el arreglo de cadenas con las representaciones como Strings de los objetos contenidos en el arreglo del parámetro 'objetos'.
     * 
     * Use el método toString para convertir los objetos a cadenas.
     * @param valores Un arreglo de objetos
     */
    public void reiniciarArregloCadenas( Object[] objetos )
    {
        arregloCadenas = new String[objetos.length];
        
        for(int i = 0; i < objetos.length; i++) {
            arregloCadenas[i] = objetos[i].toString();
        }
    }

    /**
     * Modifica el arreglo de enteros para que todos los valores sean positivos.
     * 
     * Es decir que si en una posición había un valor negativo, después de ejecutar el método debe quedar el mismo valor muliplicado por -1.
     */
    public void volverPositivos( )
    {
        for (int i = 0; i < arregloEnteros.length; i++) {
            if (arregloEnteros[i] < 0) {
                arregloEnteros[i] *= -1;
            }
        }
    }

    /**
     * Modifica el arreglo de enteros para que todos los valores queden organizados de menor a mayor.
     */
    public void organizarEnteros( )
    {
        for (int i = 0; i < arregloEnteros.length - 1; i++) {
        	
            for (int j = i + 1; j < arregloEnteros.length; j++) {
            	
                if(arregloEnteros[i] > arregloEnteros[j]) {
                    int temporal = arregloEnteros[i];
                    arregloEnteros[i] = arregloEnteros[j];
                    arregloEnteros[j] = temporal;
                }
            }
        }
    }

    /**
     * Modifica el arreglo de cadenas para que todos los valores queden organizados lexicográficamente.
     */
    public void organizarCadenas( )
    {
        for (int i = 0; i < arregloCadenas.length - 1; i++) {
        	
            for (int j = i + 1; j < arregloCadenas.length; j++) {
            	
                if(arregloCadenas[i].compareTo(arregloCadenas[j]) > 0) {
                    String temporal = arregloCadenas[i];
                    arregloCadenas[i] = arregloCadenas[j];
                    arregloCadenas[j] = temporal;
                }
            }
        }
    }

    /**
     * Cuenta cuántas veces aparece el valor recibido por parámetro en el arreglo de enteros
     * @param valor El valor buscado
     * @return La cantidad de veces que aparece el valor
     */
    public int contarApariciones( int valor )
    {
        int contador = 0;
        
        for (int entero : arregloEnteros) {
            if(entero == valor) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * Cuenta cuántas veces aparece la cadena recibida por parámetro en el arreglo de cadenas.
     * 
     * La búsqueda no debe diferenciar entre mayúsculas y minúsculas.
     * @param cadena La cadena buscada
     * @return La cantidad de veces que aparece la cadena
     */
    public int contarApariciones( String cadena )
    {
        int contador = 0;
        
        for (String str : arregloCadenas) {
            if(str.equalsIgnoreCase(cadena)) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * Busca en qué posiciones del arreglo de enteros se encuentra el valor que se recibe en el parámetro
     * @param valor El valor que se debe buscar
     * @return Un arreglo con los números de las posiciones del arreglo de enteros en las que se encuentra el valor buscado. Si el valor no se encuentra, el arreglo retornado
     *         es de tamaño 0.
     */
    public int[] buscarEntero( int valor )
    {
        int[] posicionesArreglo = new int[arregloEnteros.length];
        int contador = 0;

        for(int i = 0; i < arregloEnteros.length; i++) {
            if (arregloEnteros[i] == valor) {
                posicionesArreglo[contador] = i;
                contador++;
            }
        }

        int[] resultado = new int[contador];
        
        for(int i = 0; i < contador; i++) {
            resultado[i] = posicionesArreglo[i];
        }

        return resultado;
    }

    /**
     * Calcula cuál es el rango de los enteros (el valor mínimo y el máximo).
     * @return Un arreglo con dos posiciones: en la primera posición, debe estar el valor mínimo en el arreglo de enteros; en la segunda posición, debe estar el valor máximo
     *         en el arreglo de enteros. Si el arreglo está vacío, debe retornar un arreglo vacío.
     */
    public int[] calcularRangoEnteros( )
    {
        if(arregloEnteros.length == 0) {
            return new int[0];
        }
        
        int min = arregloEnteros[0];
        int max = arregloEnteros[0];

        for(int entero : arregloEnteros) {
            if(entero < min) {
                min = entero;
            }
            if(entero > max) {
                max = entero;
            }
        }

        return new int[]{min, max};
    }

    /**
     * Calcula un histograma de los valores del arreglo de enteros y lo devuelve como un mapa donde las llaves son los valores del arreglo y los valores son la cantidad de
     * veces que aparece cada uno en el arreglo de enteros.
     * @return Un mapa con el histograma de valores.
     */
    public HashMap<Integer, Integer> calcularHistograma( )
    {
        HashMap<Integer, Integer> histograma = new HashMap<>();
        for(int entero : arregloEnteros) {
            histograma.put(entero, histograma.getOrDefault(entero, 0) + 1);
        }
        
        return histograma;
    }

    /**
     * Cuenta cuántos valores dentro del arreglo de enteros están repetidos.
     * @return La cantidad de enteos diferentes que aparecen más de una vez
     */
    public int contarEnterosRepetidos( )
    {
        HashMap<Integer, Integer> contador = new HashMap<>();
        for(int entero : arregloEnteros) {
            contador.put(entero, contador.getOrDefault(entero, 0) + 1);
        }

        int repetidos = 0;
        for(int count : contador.values()) {
            if(count > 1) {
                repetidos++;
            }
        }
        return repetidos;
    }

    /**
     * Compara el arreglo de enteros con otro arreglo de enteros y verifica si son iguales, es decir que contienen los mismos elementos exactamente en el mismo orden.
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si los arreglos son idénticos y false de lo contrario
     */
    public boolean compararArregloEnteros( int[] otroArreglo )
    {
        if(arregloEnteros.length != otroArreglo.length) {
            return false;
        }

        for(int i = 0; i < arregloEnteros.length; i++) {
            if(arregloEnteros[i] != otroArreglo[i]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Compara el arreglo de enteros con otro arreglo de enteros y verifica que tengan los mismos elementos, aunque podría ser en otro orden.
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si los elementos en los dos arreglos son los mismos
     */
    public boolean mismosEnteros( int[] otroArreglo )
    {
        if(arregloEnteros.length != otroArreglo.length) {
            return false;
        }

        HashMap<Integer, Integer> contador = new HashMap<>();
        for(int entero : arregloEnteros) {
            contador.put(entero, contador.getOrDefault(entero, 0) + 1);
        }

        for(int entero : otroArreglo) {
            if(!contador.containsKey(entero)) {
                return false;
            }
            contador.put(entero, contador.get(entero) - 1);
            if(contador.get(entero) == 0) {
                contador.remove(entero);
            }
        }

        return contador.isEmpty();
    }

    /**
     * Cambia los elementos del arreglo de enteros por una nueva serie de valores generada de forma aleatoria.
     * 
     * Para generar los valores se debe partir de una distribución uniforme usando Math.random().
     * 
     * Los números en el arreglo deben quedar entre el valor mínimo y el máximo.
     * @param cantidad La cantidad de elementos que debe haber en el arreglo
     * @param minimo El valor mínimo para los números generados
     * @param maximo El valor máximo para los números generados
     */
    public void generarEnteros( int cantidad, int minimo, int maximo )
    {
        arregloEnteros = new int[cantidad];
        for(int i = 0; i < cantidad; i++) {
            arregloEnteros[i] = minimo + (int) (Math.random() * (maximo - minimo + 1));
        }
    }

}
