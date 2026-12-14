class Solution {
    public boolean isValid(String s) {
        int x=s.length();
    if(x%2!=0) return false;
    // Dequeue<Integer>cst=new ArrayDequeue<>();
    Deque<Character>ost=new ArrayDeque<>();

    for(int i=0;i<x;i++){
       if(s.charAt(i)=='('||s.charAt(i)=='{'||s.charAt(i)=='[') ost.push(s.charAt(i));
       else{
       if(ost.isEmpty()) return false;
      else if(s.charAt(i)==')'&&ost.peek()=='(') ost.poll();
       else if(s.charAt(i)==']'&&ost.peek()=='[') ost.poll();
       else if(s.charAt(i)=='}'&&ost.peek()=='{') ost.poll();
       else return false;
       }
    }
    if(!ost.isEmpty()) return false;
    return true;
    }
}