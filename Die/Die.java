public class Die
{
    private int sideUp; 
    public Die(){
    }
    public int getSideUp(){
      return sideUp; 
    }
    public void roll(){
      sideUp = Math.random()*6+1
    }
 }