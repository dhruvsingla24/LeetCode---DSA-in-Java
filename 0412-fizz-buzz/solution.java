class Solution {
    public List<String> fizzBuzz(int n) {
       List<String> answer = new ArrayList();
       for (int i = 1; i<= n ; i++){
        String result = FizzBuzz(i);
        answer.add(result);
       }
       return answer;
    }
    private String FizzBuzz (int i){
           if (i%3==0 && i%5==0)
        return "FizzBuzz";

        else if (i%3==0 && i%5 != 0)
        return "Fizz";

        else if (i%3 !=0 && i%5 == 0)
        return "Buzz";

        else return "" + i;
    }
}
