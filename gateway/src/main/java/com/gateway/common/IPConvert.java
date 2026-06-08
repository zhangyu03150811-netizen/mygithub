package com.gateway.common;

/**
 * @author: pan
 * @email: panyanan@sinochem.com
 * @description:
 * @date: Created in 2018/7/13 15:39
 * @modified By :
 */
import ch.qos.logback.classic.pattern.ClassicConverter;
import ch.qos.logback.classic.spi.ILoggingEvent;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class IPConvert extends ClassicConverter{

    @Override
    public String convert(ILoggingEvent event) {
        String hostAddress = null;
        try {
            hostAddress = InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        return hostAddress;
    }

}