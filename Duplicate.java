class removeDuplicate{

	public static void main(String[] args) {
        String name="Sai Sharan";
        String rev="";
        for(int i=0;i<name.length();i++) {
        	char ch=name.charAt(i);
        	int count =0;
        	for(int j=0;j<rev.length();j++) {
        		char re=rev.charAt(j);
        		if(ch == re) {
        			count++;
        		}
        	}
        	if(count == 0) {
        		rev=rev+ch;
        	}
        }
        System.out.println(rev);
        		
	}

}