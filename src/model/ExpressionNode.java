package model;

/**
 * Nodo de un árbol de expresión. Los operandos suelen ser hojas y los
 * operadores conectan sus operandos izquierdo y derecho.
 */
public class ExpressionNode{
	/** Texto del operando u operador representado por este nodo. */
	private String value;
	/** Subexpresión izquierda, o {@code null} cuando no está presente. */
	private ExpressionNode left;
	/** Subexpresión derecha, o {@code null} cuando no está presente. */
	private ExpressionNode right;

	/** Crea una hoja con el valor indicado. */
	public ExpressionNode(String value){
		this.value=value;
		this.left=null;
		this.right=null;
	}

	/** Crea un nodo con su valor y las dos subexpresiones. */
	public ExpressionNode(String value,ExpressionNode left,ExpressionNode right){
		this.value=value;
		this.left=left;
		this.right=right;
	}

	/** @return valor guardado en el nodo */
	public String getValue() {return value;}
	/** @param value nuevo operando u operador del nodo */
	public void setValue(String value) {this.value=value;}

	/** @return subexpresión izquierda */
	public ExpressionNode getLeft() {return left;}
	/** @param left nueva subexpresión izquierda */
	public void setLeft(ExpressionNode left) {this.left=left;}

	/** @return subexpresión derecha */
	public ExpressionNode getRight() {return right;}
	/** @param right nueva subexpresión derecha */
	public void setRight(ExpressionNode right) {this.right=right;}
}
