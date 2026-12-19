package com.av.factory;

import com.av.transport.Transport;
import com.av.transport.TransportBus;

public class TransportBusFactory extends TransportFactory {

    @Override
    public Transport creerTransport() {
        return new TransportBus();
    }
}