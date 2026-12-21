class Solution {

    

    public String encode(List<String> strs) {
        StringBuilder eh= new StringBuilder();
        for(String s: strs)
        eh.append(s.length()+"#"+s);
        return eh.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList();
        int l=0, r=0;
        while(r<str.length()){
            if(str.charAt(r)!='#'){
                r++;
            } else {
               // System.out.println(str+" l: "+l+" r"+ r);
                int size = Integer.parseInt(str.substring(l,r));
                res.add(str.substring(r+1, r+size+1));
                l=r+size+1;
                r=l;
            }

        }
        return res;
    }
}
