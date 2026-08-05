public class USMoney{
      private int dollars; 
      private int cents; 
      public USMoney(int dollars, int cents){
            this.dollars = dollars; 
            if (cents>=100){
                  this.cents = cents%100;
                  this.dollars = dollars + cents/100;
            }
            else{
                  this.cents = cents; 
                  this.dollars = dollars; }
            }
      public USMoney plus(USMoney obj){
            int c = 0; 
            int d = 0; 
            int initDol = this.getDol() + obj.getDol();
            int initCents = obj.getCent() + this.getCent();
            if (initCents>=100){
                  c = initCents%100;
                  d = initDol + initCents/100; 
            }
            else{
                  c = initCents;
                  d = initDol; 
            }
            USMoney sumObj = new USMoney (d, c);
            return sumObj; 
      }
      public int getDol(){
            return dollars; 
      }
      public int getCent(){
            return cents; 
      }
}
