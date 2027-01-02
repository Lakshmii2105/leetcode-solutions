class Solution {
    public int secondHighest(String s) {
      int largest=-1;
      int second=-1;
    for(int i=0;i<=s.length()-1;i++){
        char ch=s.charAt(i);
        if(Character.isDigit(ch)){
            int num=ch-'0';
            if(num>largest){
                second=largest;
                largest=num;
            }
            else if(num>second && num!=largest){
                second=num;
            }
            }
        }
    
    return second;
    } 
}