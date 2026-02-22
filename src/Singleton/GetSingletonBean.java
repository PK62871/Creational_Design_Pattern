package Singleton;

public class GetSingletonBean {

	public static void main(String[] args) {
		
		SingletonBean singletonBean = SingletonBean.getSingletonBean();
		System.out.println(singletonBean.hashCode());
		
		SingletonBean singletonBean2 = SingletonBean.getSingletonBean();
		System.out.println(singletonBean2.hashCode());
	}
}
