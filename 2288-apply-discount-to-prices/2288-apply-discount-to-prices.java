class Solution {
    int discount;
    String resulted(String s){
        int l = s.length();
        if(s.charAt(0) != '$' || l == 1) return s;
        for(int i=1; i<l; i++) 
            if( s.charAt(i) > '9' || s.charAt(i) < '0' ) return s;
        
        
        Double a = Double.parseDouble(s.substring(1,l));
        a = a*(100-discount)/100;
        return "$"+String.format("%.2f",a);
    }
    public String discountPrices(String sentence, int discount) {
        this.discount = discount;
        String []arr = sentence.split(" ");
        StringBuilder ans = new StringBuilder();
        for(int i=0; i<arr.length; i++){
            ans.append(resulted(arr[i]));
            if(i != arr.length-1) ans.append(" ");
        }
        return ans.toString();
    }
}