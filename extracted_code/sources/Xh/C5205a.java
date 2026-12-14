package xh;

import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: xh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5205a {

    /* renamed from: a, reason: collision with root package name */
    public final WifiManager f57540a;

    /* renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f57541b;

    public C5205a(WifiManager wifiManager, ConnectivityManager connectivityManager) {
        this.f57540a = wifiManager;
        this.f57541b = connectivityManager;
    }

    public static String a(int i10) {
        return String.format("%d.%d.%d.%d", Arrays.copyOf(new Object[]{Integer.valueOf(i10 & 255), Integer.valueOf((i10 >> 8) & 255), Integer.valueOf((i10 >> 16) & 255), Integer.valueOf((i10 >> 24) & 255)}, 4));
    }

    public final String b() {
        Inet4Address dhcpServerAddress;
        if (Build.VERSION.SDK_INT >= 31) {
            ConnectivityManager connectivityManager = this.f57541b;
            LinkProperties linkProperties = connectivityManager != null ? connectivityManager.getLinkProperties(connectivityManager.getActiveNetwork()) : null;
            if (linkProperties != null && (dhcpServerAddress = linkProperties.getDhcpServerAddress()) != null) {
                return dhcpServerAddress.getHostAddress();
            }
        } else {
            DhcpInfo dhcpInfo = this.f57540a.getDhcpInfo();
            Integer valueOf = dhcpInfo != null ? Integer.valueOf(dhcpInfo.gateway) : null;
            if (valueOf != null) {
                return a(valueOf.intValue());
            }
        }
        return null;
    }

    public final String c() {
        Object obj;
        InetAddress address;
        LinkProperties linkProperties;
        if (Build.VERSION.SDK_INT >= 31) {
            ConnectivityManager connectivityManager = this.f57541b;
            List<LinkAddress> linkAddresses = (connectivityManager == null || (linkProperties = connectivityManager.getLinkProperties(connectivityManager.getActiveNetwork())) == null) ? null : linkProperties.getLinkAddresses();
            if (linkAddresses != null) {
                Iterator<T> it = linkAddresses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    String hostAddress = ((LinkAddress) obj).getAddress().getHostAddress();
                    if (hostAddress != null ? StringsKt.x1(hostAddress, '.') : false) {
                        break;
                    }
                }
                LinkAddress linkAddress = (LinkAddress) obj;
                if (linkAddress != null && (address = linkAddress.getAddress()) != null) {
                    return address.getHostAddress();
                }
            }
        } else {
            WifiInfo connectionInfo = this.f57540a.getConnectionInfo();
            Intrinsics.c(connectionInfo, "getConnectionInfo(...)");
            int ipAddress = connectionInfo.getIpAddress();
            if (ipAddress != 0) {
                return a(ipAddress);
            }
        }
        return null;
    }
}
