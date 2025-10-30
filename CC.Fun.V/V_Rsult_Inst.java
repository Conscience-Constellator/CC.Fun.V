package CC.Util.Fun;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

public
	interface V_Rsult_Inst<Inst,Rsult>
	extends V_Rsult<Rsult>
{
	/*
	Clas_Rap Class=Init_StRt(CC.Util.Fun.V_Rsult_Inst.class,
		Clas_Rap.class);
	/*Dep ?done*/

	Rsult V_Rsult_Inst(Inst Inst,Object... PRg);
		@Override
		default Rsult V_Rsult(Object... PRg)
		{return V_Rsult_Inst(null,PRg);}

	V_Rsult_Inst<Object,Object> Nul=(Unusd,Par_List)->{return null;};
}