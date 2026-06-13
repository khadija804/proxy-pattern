package ma.enset.proxy;

import ma.enset.service.IService;
import ma.enset.service.ServiceImpl;

import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.Map;

public class ProxyCache implements IService {
    private ServiceImpl service;
    private Map<Integer, Double> cache = new HashMap<>();

    @Override
    public double compute(int t) {
        if(service == null){
            service = new ServiceImpl();
        }
        if (!cache.containsKey(t)) {
            double res = service.compute(t);
            cache.put(t, res);
            return res;
        } else {
            return cache.get(t);
        }
    }
}
