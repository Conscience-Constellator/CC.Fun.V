package CC.Util.Fun;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

public interface V
{
	/*
	Clas_Rap Class=Init_StRt_Nd(V.class,
		Clas_Rap.class);
	/*Dep done*/

	static Object Rtrn(Object Rsult){return Rsult;}
	static boolean[] V(boolean... List){return List;}
		static boolean[] V_Bool(boolean... List){return V(List);}
	static char[] V(char... List){return List;}
		static char[] V_ChR(char... List){return V(List);}
	static float[] V(float... List){return List;}
		static float[] V_FlOt(float... List){return V(List);}
	static double[] V(double... List){return List;}
		static double[] V_Dubl(double... List){return V(List);}
	static byte[] V(byte... List){return List;}
		static byte[] V_Byt(byte... List){return V(List);}
	static short[] V(short... List){return List;}
		static short[] V_Short(short... List){return V(List);}
	static int[] V(int... List){return List;}
		static int[] V_Int(int... List){return V(List);}
	static long[] V(long... List){return List;}
		static long[] V_Long(long... List){return V(List);}
	static <Typ>Typ[] V(Typ... List){return List;}
		static <Typ>Typ[] V_Point(Typ... List){return V(List);}

	static boolean Looks_Dubl_Rapd(Object[] List)
	{
		return List.length==1			  &&
			   List[0] instanceof Object[];
	}
	static <Typ>Typ Get_Rapd(Typ[] List)
	{
		return (List.length==1)?List[0]:
								null   ;
	}
	static boolean Gar_Unrapd(Object[] List)
	{
		return Get_Rapd(List) instanceof Object[];
	}
}