package lesson26_11;

public class Pet {
    String name;
    int hunger=50;
    int energy= 50;
    int mood= 50;
    public void checkBounds(){
        if(hunger<0)hunger=0;
        if(hunger>100)hunger=100;
        if(energy<0)energy=0;
        if(energy>100)energy=100;
        if(mood<0)mood=0;
        if(mood>100)mood=100;

    }
    public void feed(){
        hunger=hunger-20;
        mood=mood+5;
        checkBounds();
    }
    public void play(){
        mood=mood+20;
        hunger=hunger+10;
        energy=energy-15;
        checkBounds();
    }
    public void sleep(){
        hunger=hunger+10;
        energy=energy+25;
        checkBounds();
    }
    public void tick(){
        hunger=hunger+5;
        mood=mood-5;
        checkBounds();
    }
    public boolean isAlive() {
        boolean isAlive = true;
        if (hunger >= 100 || energy <= 0 || mood <= 0) {
            isAlive = false;
        }
        return isAlive;
    }
    public void status(){
        System.out.println("Pet name:"+name);
        System.out.println("Hunger:"+hunger);
        System.out.println("Energy:"+energy);
        System.out.println("Mood:"+mood);
    }


}
