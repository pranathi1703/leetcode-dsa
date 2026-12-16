class Solution {
    public String restoreString(String s, int[] indices) {
        char arr[]=s.toCharArray();
        char[] ch=new char[s.length()];
        for(int i=0;i<s.length();i++){
            int j=indices[i];
            ch[j]=arr[i];
        }
        return new String(ch);
    }
}   