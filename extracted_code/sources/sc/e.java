package sc;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.AppMeasurement;

/* loaded from: classes.dex */
public final class e implements AppMeasurement.EventInterceptor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f54869a;

    public e(l lVar) {
        this.f54869a = lVar;
    }

    @Override // com.google.android.gms.measurement.AppMeasurement.EventInterceptor, nc.InterfaceC4422w0
    public final void interceptEvent(String str, String str2, Bundle bundle, long j10) {
        try {
            this.f54869a.interceptEvent(str, str2, bundle, j10);
        } catch (RemoteException e10) {
            throw new IllegalStateException(e10);
        }
    }
}
