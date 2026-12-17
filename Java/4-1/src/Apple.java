class Apple {
    public static void main(String[] args) {
       int j[]=new int[5];
        j[0]=45;
        j[1]=35;
        j[2]=58;
        j[3]=74;
        j[4]=35;
        int max=j[0];
        for (int i=0;i<5;i++)
        {

            if(j[i]>max){
                max=j[i];}

        }
        System.out.println("maximum number is :"+max);
    }
}
