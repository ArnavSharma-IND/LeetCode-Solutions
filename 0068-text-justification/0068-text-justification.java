class Solution {
    public List<String> fullJustify(String[] w, int M) {
        int i=0;
        int le=0;
        int j=0;
        List<String> l1=new ArrayList<>();
        while(i<w.length)//1st line 
        {
            j=i;
//          le=0;                           0  1   2  3
          le=0;
           while(j<w.length && (le+ (w[j].length())+ (j-i)) <= M) // 1-0 this is an example
           {
               le+=w[j].length();
               j++;
           }
           int g=j-i-1;//3 -0 -1 2
           
           StringBuilder s=new StringBuilder();
           
           if(j==w.length || g==0)  //
           {
               for(int a=i;a<j;a++)
               {
                   s.append(w[a]);
                   
                   if(a<j-1)
                    s.append(" ");
               }
              while(s.length() < M){
                s.append(" ");
              }
           }
           else {
               int sp=M-le;
               int nsp=sp/g;  // 6 /  2   3
               int esp=sp%g;  // 0

               for(int a=i;a<j;a++)//this is 
               {
                   s.append(w[a]);
                   if(a<j-1){
                  // s.append(" ");
                   int space=nsp;
                  if(esp>0)
                  {
                      space++;
                      esp--;
                  }
                  for(int b=0;b<space;b++)//   
                    s.append(" ");
                   }
               }
               
           }
           l1.add(s.toString());
           i=j;
        }
        return l1;
    }
}