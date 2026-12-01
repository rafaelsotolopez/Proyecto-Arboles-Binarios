package service;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import model.ExpressionNode;

/**
 * Construye y resuelve árboles binarios a partir de expresiones aritméticas.
 * Convierte la expresión infija a postfija, organiza sus tokens en un árbol,
 * obtiene la notación polaca inversa mediante postorden y evalúa esa secuencia
 * con una pila. Reconoce números enteros y decimales, paréntesis y los
 * operadores {@code +}, {@code -}, {@code *}, {@code /} y {@code ^}.
 */
public class ArithmeticExpressionTree{
	/** Raíz de la expresión cargada, o {@code null} cuando no hay expresión. */
	private ExpressionNode root;
	/** Última secuencia postfija producida por la conversión o el recorrido. */
	private List<String> lastPostfix=new ArrayList<>();

	/** @return raíz del árbol de expresión actual */
	public ExpressionNode getRoot(){return root;}

	/** @return copia de la última expresión guardada en notación postfija */
	public List<String> getLastPostfix(){return new ArrayList<>(lastPostfix);}

	/** @return {@code true} si todavía no se ha construido un árbol */
	public boolean isEmpty(){return root==null;}

	/** Imprime el árbol de expresión con sangrías que representan sus ramas. */
	public void showTree(){
		System.out.print("\n");
		if(root==null){
			System.out.print("(árbol vacío; ingresa una expresión primero)\n");
			return;
		}
		show(root,"",true);
	}

	/** Recorre e imprime una rama del árbol con su posición visual. */
	private void show(ExpressionNode node,String prefix,boolean last){
		if(node==null)return;
		System.out.print(prefix+(last?"└── ":"├── ")+node.getValue()+"\n");
		String childPrefix=prefix+(last?"    ":"│   ");
		if(node.getLeft()!=null||node.getRight()!=null){
			show(node.getLeft(),childPrefix,false);
			show(node.getRight(),childPrefix,true);
		}
	}

	/**
	 * Convierte una expresión infija en un árbol binario usando una pila de nodos.
	 * La conversión a postfija toma en cuenta la precedencia de operadores y los
	 * paréntesis. Los operadores unarios y la multiplicación implícita no forman
	 * parte de la sintaxis que reconoce esta implementación.
	 *
	 * @param infixExpression expresión escrita en notación infija
	 * @return raíz del árbol recién construido
	 * @throws IllegalArgumentException si la entrada no puede convertirse en un árbol
	 */
	public ExpressionNode buildFromInfix(String infixExpression){
		List<String> tokens=tokenize(infixExpression);
		List<String> postfix=infixToPostfix(tokens);
		this.lastPostfix=new ArrayList<>(postfix);
		this.root=buildFromPostfix(postfix);
		return root;
	}

	/**
	 * Construye el árbol a partir de tokens en notación postfija. Para cada
	 * operador, toma primero el operando derecho y después el izquierdo de la pila.
	 *
	 * @param postfixTokens tokens de la expresión en notación postfija
	 * @return raíz del árbol construido
	 * @throws IllegalArgumentException si los operandos no forman una expresión válida
	 */
	public ExpressionNode buildFromPostfix(List<String> postfixTokens){
		Deque<ExpressionNode> nodeStack=new ArrayDeque<>();

		for(String token:postfixTokens){
			if(isOperator(token)){
				if(nodeStack.size()<2){
					throw new IllegalArgumentException("Expresion invalida cerca del operador: "+token);
				}
				ExpressionNode right=nodeStack.pop();
				ExpressionNode left=nodeStack.pop();
				nodeStack.push(new ExpressionNode(token,left,right));
			}else{
				nodeStack.push(new ExpressionNode(token));
			}
		}

		if(nodeStack.size()!=1){
			throw new IllegalArgumentException("La expresion no forma un arbol valido");
		}

		this.root=nodeStack.pop();
		return root;
	}

	/**
	 * Recorre el árbol en postorden y devuelve su representación RPN.
	 *
	 * @return tokens en orden izquierda, derecha y raíz
	 */
	public List<String> toPostorderRPN(){
		List<String> rpn=new ArrayList<>();
		postorderTraversal(root,rpn);
		this.lastPostfix=new ArrayList<>(rpn);
		return rpn;
	}

	/** Añade a la secuencia los valores de una rama en orden postorden. */
	private void postorderTraversal(ExpressionNode node,List<String> rpn){
		if(node==null){
			return;
		}
		postorderTraversal(node.getLeft(),rpn);
		postorderTraversal(node.getRight(),rpn);
		rpn.add(node.getValue());
	}

	/**
	 * Evalúa tokens RPN aplicando cada operador a sus dos operandos más recientes.
	 *
	 * @param rpnTokens expresión en notación polaca inversa
	 * @return resultado numérico de la expresión
	 * @throws IllegalArgumentException si la secuencia no contiene una expresión completa
	 * @throws ArithmeticException si ocurre una división entre cero
	 */
	public double evaluateRPN(List<String> rpnTokens){
		Deque<Double> valueStack=new ArrayDeque<>();

		for(String token:rpnTokens){
			if(isOperator(token)){
				if(valueStack.size()<2){
					throw new IllegalArgumentException("Operandos insuficientes para: "+token);
				}
				double right=valueStack.pop();
				double left=valueStack.pop();
				valueStack.push(applyOperator(token,left,right));
			}else{
				valueStack.push(Double.parseDouble(token));
			}
		}

		if(valueStack.size()!=1){
			throw new IllegalArgumentException("Error al evaluar la expresion");
		}

		return valueStack.pop();
	}

	/**
	 * Genera la RPN del árbol actual y evalúa su resultado.
	 *
	 * @return resultado numérico de la expresión cargada
	 * @throws IllegalStateException si todavía no se ha construido una expresión
	 */
	public double resolveCurrentExpression(){
		if(root==null){
			throw new IllegalStateException("Primero debes ingresar y construir una expresion");
		}
		List<String> rpn=toPostorderRPN();
		return evaluateRPN(rpn);
	}

	/** Separa la entrada en números, operadores y paréntesis. */
	private List<String> tokenize(String expr){
		if(expr==null || expr.trim().isEmpty()){
			throw new IllegalArgumentException("La expresion no puede estar vacia");
		}

		List<String> tokens=new ArrayList<>();
		int n=expr.length();
		int i=0;

		while(i<n){
			char c=expr.charAt(i);

			if(Character.isWhitespace(c)){
				i++;
				continue;
			}

			if(Character.isDigit(c) || c=='.'){
				StringBuilder number=new StringBuilder();
				boolean dotSeen=false;
				while(i<n){
					char current=expr.charAt(i);
					if(Character.isDigit(current)){
						number.append(current);
						i++;
					}else if(current=='.' && !dotSeen){
						dotSeen=true;
						number.append(current);
						i++;
					}else{
						break;
					}
				}
				tokens.add(number.toString());
			}else if(c=='(' || c==')' || isOperator(String.valueOf(c))){
				tokens.add(String.valueOf(c));
				i++;
			}else{
				throw new IllegalArgumentException("Caracter no valido en la expresion: "+c);
			}
		}

		return tokens;
	}

	/** Convierte tokens infijos a postfijos con una pila de operadores. */
	private List<String> infixToPostfix(List<String> tokens){
		List<String> output=new ArrayList<>();
		Deque<String> opStack=new ArrayDeque<>();

		for(String token:tokens){
			if(token.equals("(")){
				opStack.push(token);
			}else if(token.equals(")")){
				while(!opStack.isEmpty() && !opStack.peek().equals("(")){
					output.add(opStack.pop());
				}
				if(opStack.isEmpty() || !opStack.peek().equals("(")){
					throw new IllegalArgumentException("Parentesis desbalanceados en la expresion");
				}
				opStack.pop();
			}else if(isOperator(token)){
				while(!opStack.isEmpty() && !opStack.peek().equals("(")
						&& (precedence(opStack.peek())>precedence(token)
						|| (precedence(opStack.peek())==precedence(token) && !isRightAssociative(token)))){
					output.add(opStack.pop());
				}
				opStack.push(token);
			}else{
				output.add(token);
			}
		}

		while(!opStack.isEmpty()){
			String top=opStack.pop();
			if(top.equals("(") || top.equals(")")){
				throw new IllegalArgumentException("Parentesis desbalanceados en la expresion");
			}
			output.add(top);
		}

		return output;
	}

	/** Devuelve el nivel de precedencia usado al ordenar operadores. */
	private int precedence(String op){
		switch(op){
			case "^":
				return 3;
			case "*":
			case "/":
				return 2;
			case "+":
			case "-":
				return 1;
			default:
				return -1;
		}
	}

	/** Indica si el operador se agrupa desde la derecha. */
	private boolean isRightAssociative(String op){
		return op.equals("^");
	}

	/** Indica si el token corresponde a uno de los operadores admitidos. */
	private boolean isOperator(String token){
		return token.equals("+") || token.equals("-") || token.equals("*")
				|| token.equals("/") || token.equals("^");
	}

	/** Aplica un operador binario a sus operandos izquierdo y derecho. */
	private double applyOperator(String op,double left,double right){
		switch(op){
			case "+":
				return left+right;
			case "-":
				return left-right;
			case "*":
				return left*right;
			case "/":
				if(right==0){
					throw new ArithmeticException("Division entre cero");
				}
				return left/right;
			case "^":
				return Math.pow(left,right);
			default:
				throw new IllegalArgumentException("Operador no soportado: "+op);
		}
	}
}
