package xh;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: xh.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5206b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final C5205a f57542a;

    public C5206b(C5205a c5205a) {
        this.f57542a = c5205a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        String hostAddress;
        String str;
        C5205a c5205a = this.f57542a;
        WifiManager wifiManager = c5205a.f57540a;
        Intrinsics.d(call, "call");
        String str2 = call.f47337a;
        if (str2 != null) {
            String str3 = null;
            switch (str2.hashCode()) {
                case -1560837844:
                    if (str2.equals("wifiBroadcast")) {
                        List<InterfaceAddress> interfaceAddresses = NetworkInterface.getByInetAddress(InetAddress.getByName(c5205a.c())).getInterfaceAddresses();
                        Intrinsics.c(interfaceAddresses, "getInterfaceAddresses(...)");
                        Iterator<T> it = interfaceAddresses.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                InterfaceAddress interfaceAddress = (InterfaceAddress) it.next();
                                if (!interfaceAddress.getAddress().isLoopbackAddress() && interfaceAddress.getBroadcast() != null) {
                                    str3 = interfaceAddress.getBroadcast().getHostAddress();
                                }
                            }
                        }
                        ((io.flutter.plugin.common.a) result).success(str3);
                        return;
                    }
                    break;
                case -1340798144:
                    if (str2.equals("wifiName")) {
                        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                        Intrinsics.c(connectionInfo, "getConnectionInfo(...)");
                        ((io.flutter.plugin.common.a) result).success(connectionInfo.getSSID());
                        return;
                    }
                    break;
                case -989025832:
                    if (str2.equals("wifiIPv6Address")) {
                        Iterator<InterfaceAddress> it2 = NetworkInterface.getByInetAddress(InetAddress.getByName(c5205a.c())).getInterfaceAddresses().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                InetAddress address = it2.next().getAddress();
                                if (!address.isLoopbackAddress() && (address instanceof Inet6Address) && (hostAddress = ((Inet6Address) address).getHostAddress()) != null) {
                                    str3 = ((String[]) StringsKt.Q1(hostAddress, new String[]{"%"}, 0, 6).toArray(new String[0]))[0];
                                }
                            }
                        }
                        ((io.flutter.plugin.common.a) result).success(str3);
                        return;
                    }
                    break;
                case 183655511:
                    if (str2.equals("wifiSubmask")) {
                        InetAddress byName = InetAddress.getByName(c5205a.c());
                        Intrinsics.checkNotNull(byName);
                        Iterator<InterfaceAddress> it3 = NetworkInterface.getByInetAddress(byName).getInterfaceAddresses().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                InterfaceAddress next = it3.next();
                                if (!next.getAddress().isLoopbackAddress() && (next.getAddress() instanceof Inet4Address)) {
                                    int i10 = LinearLayoutManager.INVALID_OFFSET;
                                    for (int networkPrefixLength = next.getNetworkPrefixLength() - 1; networkPrefixLength > 0; networkPrefixLength--) {
                                        i10 >>= 1;
                                    }
                                    InetAddress byName2 = InetAddress.getByName(((i10 >> 24) & 255) + "." + ((i10 >> 16) & 255) + "." + ((i10 >> 8) & 255) + "." + (i10 & 255));
                                    if (byName2 != null) {
                                        str = byName2.getHostAddress();
                                        Intrinsics.checkNotNull(str);
                                    }
                                }
                            } else {
                                str = "";
                            }
                        }
                        ((io.flutter.plugin.common.a) result).success(str);
                        return;
                    }
                    break;
                case 1373405384:
                    if (str2.equals("wifiBSSID")) {
                        WifiInfo connectionInfo2 = wifiManager.getConnectionInfo();
                        Intrinsics.c(connectionInfo2, "getConnectionInfo(...)");
                        ((io.flutter.plugin.common.a) result).success(connectionInfo2.getBSSID());
                        return;
                    }
                    break;
                case 1674251141:
                    if (str2.equals("wifiGatewayAddress")) {
                        ((io.flutter.plugin.common.a) result).success(c5205a.b());
                        return;
                    }
                    break;
                case 1756715352:
                    if (str2.equals("wifiIPAddress")) {
                        ((io.flutter.plugin.common.a) result).success(c5205a.c());
                        return;
                    }
                    break;
            }
        }
        ((io.flutter.plugin.common.a) result).notImplemented();
    }
}
