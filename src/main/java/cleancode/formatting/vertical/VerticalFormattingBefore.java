package cleancode.formatting.vertical;

public class VerticalFormattingBefore {
    public int sum(int[] numbers){int total=0;
        for(int number:numbers){
        total+=number;}
        return total;}
    public int max(int[] numbers){
        int maxValue=numbers[0];for(int number:numbers){if(number>maxValue)maxValue=number;}
        return maxValue;}
}
