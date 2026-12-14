package nc;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC2218k3;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* loaded from: classes.dex */
public final class L1 implements InterfaceC4424x0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC2218k3 f52382a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f52383b;

    public L1(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC2218k3 interfaceC2218k3) {
        this.f52383b = appMeasurementDynamiteService;
        this.f52382a = interfaceC2218k3;
    }

    @Override // nc.InterfaceC4424x0
    public final void onEvent(String str, String str2, Bundle bundle, long j10) {
        try {
            this.f52382a.h(str, str2, bundle, j10);
        } catch (RemoteException e10) {
            C4390i0 c4390i0 = this.f52383b.f30803a;
            if (c4390i0 != null) {
                S s6 = c4390i0.f52673g;
                C4390i0.m(s6);
                s6.f52431j.c(e10, "Event listener threw exception");
            }
        }
    }
}
