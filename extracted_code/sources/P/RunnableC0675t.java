package P;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.os.ParcelUuid;
import android.os.Trace;
import d1.C2836g;
import h1.InterfaceC3529h;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;
import r0.AbstractC4681f;
import r0.C4677b;
import ug.C4925A;
import ug.C4950w;

/* renamed from: P.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0675t implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11953a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f11954b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11955c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11957e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f11958f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f11959g;

    public /* synthetic */ RunnableC0675t(d1.M m, q1.t tVar, List list, C2836g c2836g, InterfaceC4633e interfaceC4633e, InterfaceC3529h interfaceC3529h) {
        this.f11955c = m;
        this.f11956d = tVar;
        this.f11954b = list;
        this.f11957e = c2836g;
        this.f11958f = interfaceC4633e;
        this.f11959g = interfaceC3529h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4677b C9;
        C4950w c4950w;
        C4950w c4950w2;
        int i10 = this.f11953a;
        List list = this.f11954b;
        Object obj = this.f11959g;
        Object obj2 = this.f11958f;
        Object obj3 = this.f11957e;
        Object obj4 = this.f11956d;
        Object obj5 = this.f11955c;
        switch (i10) {
            case 0:
                d1.M m = (d1.M) obj5;
                q1.t tVar = (q1.t) obj4;
                C2836g c2836g = (C2836g) obj3;
                InterfaceC4633e interfaceC4633e = (InterfaceC4633e) obj2;
                InterfaceC3529h interfaceC3529h = (InterfaceC3529h) obj;
                Trace.beginSection("BackgroundTextMeasurement");
                try {
                    AbstractC4681f k10 = r0.n.k();
                    C4677b c4677b = k10 instanceof C4677b ? (C4677b) k10 : null;
                    if (c4677b == null || (C9 = c4677b.C(null, null)) == null) {
                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                    }
                    try {
                        AbstractC4681f j10 = C9.j();
                        try {
                            d1.M h6 = d1.D.h(m, tVar);
                            if (list == null) {
                                list = CollectionsKt.emptyList();
                            }
                            new Km.f(c2836g, h6, list, interfaceC4633e, interfaceC3529h).g();
                            Unit unit = Unit.INSTANCE;
                            AbstractC4681f.q(j10);
                            C9.w().a();
                            return;
                        } catch (Throwable th2) {
                            AbstractC4681f.q(j10);
                            throw th2;
                        }
                    } finally {
                    }
                } finally {
                    Trace.endSection();
                }
            default:
                ug.h0 h0Var = (ug.h0) obj5;
                String str = (String) obj4;
                Long l10 = (Long) obj3;
                C4925A c4925a = (C4925A) obj2;
                ug.y0 y0Var = (ug.y0) obj;
                BluetoothAdapter adapter = h0Var.f55668c.getAdapter();
                if (str != null && adapter != null && !Intrinsics.areEqual(adapter.getName(), str)) {
                    if (!h0Var.n) {
                        h0Var.m = adapter.getName();
                    }
                    adapter.setName(str);
                    h0Var.n = true;
                }
                AdvertiseSettings build = new AdvertiseSettings.Builder().setTxPowerLevel(3).setConnectable(true).setTimeout(l10 != null ? (int) l10.longValue() : 0).setAdvertiseMode(2).build();
                boolean areEqual = (c4925a == null || (c4950w2 = c4925a.f55501a) == null) ? false : Intrinsics.areEqual(c4950w2.f55812b, Boolean.TRUE);
                boolean areEqual2 = (c4925a == null || (c4950w = c4925a.f55501a) == null) ? false : Intrinsics.areEqual(c4950w.f55811a, Boolean.TRUE);
                AdvertiseData.Builder includeDeviceName = new AdvertiseData.Builder().setIncludeTxPowerLevel(false).setIncludeDeviceName(str != null);
                AdvertiseData.Builder includeDeviceName2 = new AdvertiseData.Builder().setIncludeTxPowerLevel(false).setIncludeDeviceName(false);
                AdvertiseData.Builder builder = areEqual2 ? includeDeviceName2 : includeDeviceName;
                if (y0Var != null) {
                    builder.addManufacturerData((int) y0Var.f55832a, y0Var.f55833b);
                }
                AdvertiseData.Builder builder2 = areEqual ? includeDeviceName2 : includeDeviceName;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    builder2.addServiceUuid(ParcelUuid.fromString((String) it.next()));
                }
                BluetoothLeAdvertiser bluetoothLeAdvertiser = h0Var.f55672g;
                if (bluetoothLeAdvertiser != null) {
                    bluetoothLeAdvertiser.startAdvertising(build, includeDeviceName.build(), includeDeviceName2.build(), h0Var.f55679p);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ RunnableC0675t(ug.h0 h0Var, String str, Long l10, C4925A c4925a, ug.y0 y0Var, List list) {
        this.f11955c = h0Var;
        this.f11956d = str;
        this.f11957e = l10;
        this.f11958f = c4925a;
        this.f11959g = y0Var;
        this.f11954b = list;
    }
}
