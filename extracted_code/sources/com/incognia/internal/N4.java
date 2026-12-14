package com.incognia.internal;

import android.content.Context;
import android.nfc.AvailableNfcAntenna;
import android.nfc.NfcAdapter;
import android.nfc.NfcAntennaInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* loaded from: classes.dex */
public final class N4 {

    /* renamed from: b, reason: collision with root package name */
    public final NfcAdapter f35969b;

    public N4(Context context) {
        this.f35969b = NfcAdapter.getDefaultAdapter(context);
    }

    public final Boolean W() {
        try {
            NfcAdapter nfcAdapter = this.f35969b;
            return Boolean.valueOf(nfcAdapter != null ? nfcAdapter.isEnabled() : false);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final VXt b() {
        int collectionSizeOrDefault;
        if (CnH.b(CnH.f35271b, 34, 0, 2)) {
            NfcAdapter nfcAdapter = this.f35969b;
            NfcAntennaInfo nfcAntennaInfo = nfcAdapter != null ? nfcAdapter.getNfcAntennaInfo() : null;
            if (nfcAntennaInfo != null) {
                List<AvailableNfcAntenna> availableNfcAntennas = nfcAntennaInfo.getAvailableNfcAntennas();
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(availableNfcAntennas, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                for (AvailableNfcAntenna availableNfcAntenna : availableNfcAntennas) {
                    arrayList.add(new fZ(availableNfcAntenna.getLocationX(), availableNfcAntenna.getLocationY()));
                }
                return new VXt(arrayList, nfcAntennaInfo.getDeviceHeight(), nfcAntennaInfo.getDeviceWidth(), nfcAntennaInfo.isDeviceFoldable());
            }
        }
        return null;
    }
}
