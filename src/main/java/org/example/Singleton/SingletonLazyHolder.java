package org.example.Singleton;

public class SingletonLazyHolder {

    private static class InstanceHolder{
        public static SingletonLazyHolder instance = new SingletonLazyHolder();
    }

    private SingletonLazyHolder(){

    }

    public SingletonLazyHolder getInstance(){
        return InstanceHolder.instance;
    }
}
