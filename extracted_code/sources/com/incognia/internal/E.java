package com.incognia.internal;

import android.net.IpPrefix;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.ProxyInfo;
import android.net.RouteInfo;
import android.net.Uri;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;

/* loaded from: classes.dex */
public final class E {
    public final G4 b(LinkProperties linkProperties) {
        String str;
        Boolean bool;
        Inet4Address inet4Address;
        InetAddress inetAddress;
        Boolean bool2;
        s1p s1pVar;
        CnH cnH = CnH.f35271b;
        if (CnH.b(cnH, 28, 0, 2)) {
            str = linkProperties.getPrivateDnsServerName();
            bool = Boolean.valueOf(linkProperties.isPrivateDnsActive());
        } else {
            str = null;
            bool = null;
        }
        Integer valueOf = CnH.b(cnH, 29, 0, 2) ? Integer.valueOf(linkProperties.getMtu()) : null;
        if (CnH.b(cnH, 30, 0, 2)) {
            inet4Address = linkProperties.getDhcpServerAddress();
            IpPrefix nat64Prefix = linkProperties.getNat64Prefix();
            inetAddress = nat64Prefix != null ? nat64Prefix.getAddress() : null;
            bool2 = Boolean.valueOf(linkProperties.isWakeOnLanSupported());
        } else {
            inet4Address = null;
            inetAddress = null;
            bool2 = null;
        }
        String hostAddress = inet4Address != null ? inet4Address.getHostAddress() : null;
        List<InetAddress> dnsServers = linkProperties.getDnsServers();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = dnsServers.iterator();
        while (it.hasNext()) {
            String hostAddress2 = ((InetAddress) it.next()).getHostAddress();
            if (hostAddress2 != null) {
                arrayList.add(hostAddress2);
            }
        }
        String domains = linkProperties.getDomains();
        ProxyInfo httpProxy = linkProperties.getHttpProxy();
        if (httpProxy != null) {
            String[] exclusionList = httpProxy.getExclusionList();
            List k02 = exclusionList != null ? ArraysKt.k0(exclusionList) : null;
            String host = httpProxy.getHost();
            Uri pacFileUrl = httpProxy.getPacFileUrl();
            s1pVar = new s1p(k02, host, pacFileUrl != null ? pacFileUrl.getHost() : null, Integer.valueOf(httpProxy.getPort()));
        } else {
            s1pVar = null;
        }
        String interfaceName = linkProperties.getInterfaceName();
        List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = linkAddresses.iterator();
        while (it2.hasNext()) {
            String hostAddress3 = ((LinkAddress) it2.next()).getAddress().getHostAddress();
            if (hostAddress3 != null) {
                arrayList2.add(hostAddress3);
            }
        }
        String hostAddress4 = inetAddress != null ? inetAddress.getHostAddress() : null;
        List<RouteInfo> routes = linkProperties.getRoutes();
        ArrayList arrayList3 = new ArrayList();
        for (RouteInfo routeInfo : routes) {
            String hostAddress5 = routeInfo.getDestination().getAddress().getHostAddress();
            InetAddress gateway = routeInfo.getGateway();
            arrayList3.add(new NF3(hostAddress5, gateway != null ? gateway.getHostAddress() : null, routeInfo.getInterface()));
        }
        return new G4(hostAddress, arrayList, domains, s1pVar, interfaceName, arrayList2, valueOf, hostAddress4, str, arrayList3, bool, bool2);
    }
}
