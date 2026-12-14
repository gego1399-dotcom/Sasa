package com.incognia.internal;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* loaded from: classes.dex */
public final class wE {

    /* renamed from: W, reason: collision with root package name */
    public final KDK f38397W;

    /* renamed from: b, reason: collision with root package name */
    public final Context f38398b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f38399f9 = LazyKt.lazy(new FT0(this));
    public final t1 sVU = new t1();

    public wE(Context context, KDK kdk) {
        this.f38398b = context;
        this.f38397W = kdk;
    }

    public final List b() {
        Object m66constructorimpl;
        BluetoothAdapter bluetoothAdapter;
        Set<BluetoothDevice> bondedDevices;
        int collectionSizeOrDefault;
        try {
            Result.Companion companion = Result.INSTANCE;
            bluetoothAdapter = (BluetoothAdapter) this.f38399f9.getValue();
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (bluetoothAdapter != null) {
            KDK kdk = this.f38397W;
            kdk.getClass();
            if ((CnH.b(CnH.f35271b, 31, 0, 2) ? kdk.b("android.permission.BLUETOOTH_CONNECT") : kdk.b("android.permission.BLUETOOTH")) && (bondedDevices = bluetoothAdapter.getBondedDevices()) != null) {
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(bondedDevices, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                for (BluetoothDevice bluetoothDevice : bondedDevices) {
                    this.sVU.getClass();
                    arrayList.add(t1.b(bluetoothDevice));
                }
                m66constructorimpl = Result.m66constructorimpl(arrayList);
                return (List) (Result.m72isFailureimpl(m66constructorimpl) ? null : m66constructorimpl);
            }
        }
        return null;
    }
}
