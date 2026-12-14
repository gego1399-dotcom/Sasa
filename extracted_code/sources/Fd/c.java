package Fd;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import hd.S;
import nc.AbstractC4418u0;

/* loaded from: classes3.dex */
public final class c implements AppMeasurementSdk.OnEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f5143a;

    public c(d dVar) {
        this.f5143a = dVar;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, nc.InterfaceC4424x0
    public final void onEvent(String str, String str2, Bundle bundle, long j10) {
        d dVar = this.f5143a;
        if (dVar.f5144a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            S s6 = b.f5137a;
            String f6 = AbstractC4418u0.f(str2, AbstractC4418u0.f52851f, AbstractC4418u0.f52846a);
            if (f6 != null) {
                str2 = f6;
            }
            bundle2.putString("events", str2);
            dVar.f5145b.onMessageTriggered(2, bundle2);
        }
    }
}
