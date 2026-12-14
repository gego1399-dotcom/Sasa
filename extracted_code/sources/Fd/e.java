package Fd;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* loaded from: classes.dex */
public final class e implements AppMeasurementSdk.OnEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f5146a;

    public e(f fVar) {
        this.f5146a = fVar;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, nc.InterfaceC4424x0
    public final void onEvent(String str, String str2, Bundle bundle, long j10) {
        if (str == null || b.f5137a.contains(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j10);
        bundle2.putBundle("params", bundle);
        this.f5146a.f5147a.onMessageTriggered(3, bundle2);
    }
}
