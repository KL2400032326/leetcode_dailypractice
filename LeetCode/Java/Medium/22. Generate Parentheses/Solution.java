class Solution {
    List<String>  l=new ArrayList<>();
public  void  genpar(char a[],int n, int open,int close,int idx){       
        if(idx==2*n){
            l.add(new String(a));
        return  ;
        }
        if(open<n){
            a[idx]='(';
          genpar(a,n,open+1,close,idx+1);
        }
        if(close<open){
             a[idx]=')';
             genpar(a,n,open,close+1,idx+1);
        }
      

    }
    public List<String> generateParenthesis(int n) {
         l=new ArrayList<>();
        char a[]=new char[2*n];
        genpar(a,n,0,0,0);
        return l;
    }
}