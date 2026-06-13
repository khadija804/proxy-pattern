package ma.enset.service;

public class ServiceImpl implements IService{
    @Override
    public double compute(int t) {
        System.out.println("computing .......... ");
        return Math.cos(t * Math.PI / 180);
    }
}
