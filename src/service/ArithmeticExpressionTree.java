package service;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import model.ExpressionNode;

/**
 * Arbol de expresion aritmetica basado en tres etapas con Notacion Polaca Inversa (RPN):
 * 1. Conversion de la expresion infija ingresada a arbol binario de expresion.
 * 2. Recorrido en postorden del arbol para obtener la Notacion Polaca Inversa.
 * 3. Resolucion de la expresion RPN utilizando una pila.
 */
public class ArithmeticExpressionTree{
	private ExpressionNode root;
	private List<String> lastPostfix=new ArrayList<>();

	public ExpressionNode getRoot(){return root;}

	public List<String> getLastPostfix(){return new ArrayList<>(lastPostfix);}

	public boolean isEmpty(){return root==null;}

	/** Muestra el árbol de expresión con una representación jerárquica. */
	public void showTree(){
		System.out.print("\n");
		if(root==null){
			System.out.print("(árbol vacío; ingresa una expresión primero)\n");
			return;
		}
		show(root,"",true);
	}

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
	 * Etapa 1: recibe una expresion aritmetica en notacion infija, la convierte
	 * a tokens postfijos respetando precedencia y parentesis, y construye el arbol
	 * utilizando una pila de nodos.
	 */
	public ExpressionNode buildFromInfix(String infixExpression){
		List<String> tokens=tokenize(infixExpression);
		List<String> postfix=infixToPostfix(tokens);
		this.lastPostfix=new ArrayList<>(postfix);
		this.root=buildFromPostfix(postfix);
		return root;
	}

	/**
	 * Construye el arbol de expresion a partir de una lista de tokens en postfija.
	 * Al leer un operador, desapila primero el hijo derecho y luego el izquierdo.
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
	 * Etapa 2: recorre el arbol en postorden (izquierda, derecha, raiz) para
	 * generar la Notacion Polaca Inversa.
	 */
	public List<String> toPostorderRPN(){
		List<String> rpn=new ArrayList<>();
		postorderTraversal(root,rpn);
		this.lastPostfix=new ArrayList<>(rpn);
		return rpn;
	}

	private void postorderTraversal(ExpressionNode node,List<String> rpn){
		if(node==null){
			return;
		}
		postorderTraversal(node.getLeft(),rpn);
		postorderTraversal(node.getRight(),rpn);
		rpn.add(node.getValue());
	}

	/**
	 * Etapa 3: resuelve la expresion en Notacion Polaca Inversa usando una pila.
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
	 * Atajo para resolver directamente la expresion actualmente cargada en el arbol.
	 */
	public double resolveCurrentExpression(){
		if(root==null){
			throw new IllegalStateException("Primero debes ingresar y construir una expresion");
		}
		List<String> rpn=toPostorderRPN();
		return evaluateRPN(rpn);
	}

	/**
	 * Separa la cadena de entrada en numeros (enteros o decimales), operadores y parentesis.
	 */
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

	/**
	 * Convierte tokens en notacion infija a notacion postfija usando pila de operadores.
	 */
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

	private boolean isRightAssociative(String op){
		return op.equals("^");
	}

	private boolean isOperator(String token){
		return token.equals("+") || token.equals("-") || token.equals("*")
				|| token.equals("/") || token.equals("^");
	}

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
