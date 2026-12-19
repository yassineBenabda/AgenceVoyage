package com.av;

import com.av.factory.TransportAerienFactory;
import com.av.factory.TransportBusFactory;
import com.av.factory.TransportFactory;

public class Main {

    public static void main(String[] args) {

        TransportFactory fabriqueAvion = new TransportAerienFactory();
        fabriqueAvion.afficherTransport();

        System.out.println("----------------------");

        TransportFactory fabriqueBus = new TransportBusFactory();
        fabriqueBus.afficherTransport();
    }
}