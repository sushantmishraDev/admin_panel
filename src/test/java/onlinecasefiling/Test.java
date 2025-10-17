package onlinecasefiling;


public class Test {

	public static void main(String[] args) {
		//RestTemplate restTemplate=new RestTemplate();
		//String result = restTemplate.getForObject("http://example.com/hotels?state={state}&country={country}", String.class,"NY","USA");
		//System.out.println("Response"+result);
		
		String data="raju";
		
		Test t= new Test();
		     t.reverse(data);
		
	}

	public void reverse(String data){
		
		char[] arr= data.toCharArray();
		
		 Integer length=arr.length;
		 System.out.println(length);
		for(int i=length-1; i>=0; i--){
			
			System.out.println(arr[i]);
			
		}
		
		
		
		
	}
	
	
	
}
