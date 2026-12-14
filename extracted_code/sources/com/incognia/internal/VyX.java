package com.incognia.internal;

import android.net.wifi.WifiInfo;

/* loaded from: classes.dex */
public final class VyX {
    public static g9B b(WifiInfo wifiInfo) {
        return new g9B(wifiInfo.getRssi(), wifiInfo.getLinkSpeed(), ZY9.b(wifiInfo.getSSID()), wifiInfo.getBSSID(), CnH.b(CnH.f35271b, 21, 0, 2) ? Integer.valueOf(wifiInfo.getFrequency()) : null);
    }
}
