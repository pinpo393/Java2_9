
public class Exp9_PetShop {

	public static void main(String[] args) {
		
		Exp9_CatState cat1 = new Exp9_CatState();
		Exp9_CatState cat2 = new Exp9_CatState();
		Exp9_CatState dog1 = new Exp9_CatState();
		
		cat1.name = "三毛猫";
		cat1.old =3;
		cat1.weight = 4.2;
		cat1.type = 'A';
		cat1.pedigree = false;
		
		System.out.println("種類 "+ cat1.name +
				"\n年齢　"+ cat1.old +"歳 " + "\n体重"+ cat1.weight +"kg"+
				"\n血液型 "+ cat1.type + "型" +"\n血統書の有無 "+ cat1.pedigree);
	
		System.out.println(" ");
		
		cat2.name = "シャム";
		cat2.old =5;
		cat2.weight = 4.6;
		cat2.type = 'B';
		cat2.pedigree = false;
		
		System.out.println("種類 "+ cat2.name +
				"\n年齢　"+ cat2.old + "\n体重 "+ cat2.weight +
				"\n血液型 "+ cat2.type + "\n血統書の有無 "+ cat2.pedigree);
		
		System.out.println(" ");
		
		dog1.name = "チワワ";
		dog1.old =1;
		dog1.weight = 3.8;
		dog1.type = 'A';
		dog1.pedigree = true;
		
		System.out.println("種類 "+ dog1.name +
				"\n年齢　"+ dog1.old + "\n体重 "+ dog1.weight +
				"\n血液型 "+ dog1.type + "\n血統書の有無 "+ dog1.pedigree);
		
	
	
	}

}
