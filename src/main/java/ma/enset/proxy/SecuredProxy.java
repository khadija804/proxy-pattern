package ma.enset.proxy;

import ma.enset.service.IService;

public class SecuredProxy implements IService {
    private  IService target;
    private String password;
    @Override
    public double compute(int t) {
        if (password.equals("1234")){
            return target.compute(t);
        }else {
            throw new RuntimeException("NO AUTHORISED");
        }
    }

    public void setTarget(IService target) {
        this.target = target;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
