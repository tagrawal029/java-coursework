public class Rational{
	private int numerator; 
	private int denominator; 
	public Rational(int numerator, int denominator){
		this.numerator = numerator; 
		this.denominator = denominator;
	}
	public void negate(){
		numerator *=-1;
	}
	public void invert(){
		int temp = numerator; 
		numerator = denominator; 
		denominator = temp; 
	}

	public double toDouble(){
		return (double)numerator/(double)denominator; 
	}
	public Rational reduce(){
		int mod1; 
		if (numerator>denominator){
			int mod = numerator%denominator;
			mod1 = denominator; 
			while (mod!=0){
			int mod3 = mod1%mod;
			int temp = mod; 
			mod = mod3;  
			mod1 = temp; }
			} 
		else if (numerator<denominator){
			int mod = denominator%numerator;
			mod1 = numerator; ; 
			while (mod!=0){
			int mod3 = mod1%mod;
			int temp = mod; 
			mod = mod3;  
			mod1 = temp;
			}  
		}
		else{
			mod1 = numerator;  
		}
		int life = numerator/mod1; 
		int life2 = denominator/mod1; 
		Rational space = new Rational(life, life2);
		return space;
	}
	public Rational add(Rational other){
		int newNum = this.numerator*other.denominator + this.denominator*other.numerator;
		int newDen = this.denominator*other.denominator; 
		Rational finalf = new Rational (newNum, newDen);
		return finalf;  
	}
	public String toString(){
		if (numerator >0 && denominator<0){
			return "-" + numerator + "/" + denominator*-1;
		}
		else if (numerator<0 && denominator<0){
			return numerator*-1 + "/" + denominator*-1; 
		}
		return numerator + "/" + denominator; 
	}
}