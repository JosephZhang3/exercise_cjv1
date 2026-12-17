package chap6.proxy.cglib;

import net.sf.cglib.core.DebuggingClassWriter;
import net.sf.cglib.proxy.Enhancer;

public class CglibTest {
    static{
//        System.setProperty(DebuggingClassWriter.DEBUG_LOCATION_PROPERTY, "D:\\temp");
    }
    public static void main(String[] args) {



        UserDao userDaoOrigin = new UserDao(); // class chap6.proxy.cglib.UserDao
        userDaoOrigin.findUsernameById(4);

        Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(UserDao.class);
        enhancer.setCallback(new LogInterceptor());
        UserDao userDao = (UserDao) enhancer.create(); // 对 UserDao 类进行字节码级别的增强，运行时在内存中形成一个新的类型 class chap6.proxy.cglib.UserDao$$EnhancerByCGLIB$$2f900e7e
        userDao.findAllUsers();
        userDao.findUsernameById(4);
userDao.hashCode();
    }
}
