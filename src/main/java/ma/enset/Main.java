package ma.enset;

import ma.enset.controllers.Client;
import ma.enset.proxy.ProxyCache;
import ma.enset.proxy.SecuredProxy;
import ma.enset.service.IService;
import ma.enset.service.ServiceImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        IService service = new ServiceImpl();
//        IService proxy = new ProxyCache();
        Client client = new Client();

        IService cache = new ProxyCache();
//        IService service = new ServiceImpl();
        SecuredProxy securedProxy = new SecuredProxy();
        securedProxy.setTarget(cache);
        securedProxy.setPassword("1234");
        client.setService(securedProxy);
        System.out.println("Res : "+client.perform(5));
        System.out.println("Res : "+client.perform(5));
        System.out.println("Res : "+client.perform(7));
    }
}