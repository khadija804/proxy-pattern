package ma.enset.controllers;

import ma.enset.service.IService;

public class Client {
    private IService service;

    public double perform(int temp){
        return service.compute(temp);
    }

    public void setService(IService service) {
        this.service = service;
    }
}
