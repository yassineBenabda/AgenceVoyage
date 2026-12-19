package com.av.factory;

import com.av.transport.Transport;
import com.av.transport.TransportAerien;

public class TransportAerienFactory extends TransportFactory {

    @Override
    public Transport creerTransport() {
        return new TransportAerien();
    }
}