package sc;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.AppMeasurement;

/* loaded from: classes.dex */
public final class f implements AppMeasurement.OnEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f54870a;

    public f(j jVar) {
        this.f54870a = jVar;
    }

    @Override // com.google.android.gms.measurement.AppMeasurement.OnEventListener, nc.InterfaceC4424x0
    public final void onEvent(String str, String str2, Bundle bundle, long j10) {
        try {
            this.f54870a.onEvent(str, str2, bundle, j10);
        } catch (RemoteException e10) {
            throw new IllegalStateException(e10);
        }
    }
}
