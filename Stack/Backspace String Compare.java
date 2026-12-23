class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> s1=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!='#')
                s1.push(s.charAt(i));
            else if(!s1.isEmpty())
                s1.pop();
    }
    Stack<Character> s2=new Stack<>();
    for(int j=0;j<t.length();j++){
            if(t.charAt(j)!='#')
                s2.push(t.charAt(j));
            else if(!s2.isEmpty())
                s2.pop();
    }
    return s1.equals(s2);
}
}
