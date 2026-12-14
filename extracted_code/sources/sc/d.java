package sc;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.Map;

/* loaded from: classes.dex */
public final class d extends o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppMeasurement f54868a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppMeasurement appMeasurement) {
        super("com.google.android.gms.tagmanager.IMeasurementProxy");
        this.f54868a = appMeasurement;
    }

    @Override // sc.n
    public final void B0(j jVar) {
        this.f54868a.registerOnMeasurementEventListener(new f(jVar));
    }

    @Override // sc.n
    public final Map L() {
        return this.f54868a.getUserProperties(true);
    }

    @Override // sc.n
    public final void Z(l lVar) {
        this.f54868a.setEventInterceptor(new e(lVar));
    }

    @Override // sc.n
    public final void k(String str, String str2, Bundle bundle, long j10) {
        this.f54868a.logEventInternalNoInterceptor(str, str2, bundle, j10);
    }
}
