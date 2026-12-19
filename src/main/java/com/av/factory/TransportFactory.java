package com.av.factory;

import com.av.transport.Transport;

public abstract class TransportFactory {

    public abstract Transport creerTransport();

    public void afficherTransport() {
        Transport transport = creerTransport();

        System.out.println("Transport choisi : " + transport.getType());
        System.out.println(
                "Supplement : " + transport.calculerSupplement() + " DT"
        );
    }
}