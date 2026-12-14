package Fd;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.util.Set;

/* loaded from: classes.dex */
public final class f implements a {

    /* renamed from: a, reason: collision with root package name */
    public final AnalyticsConnector.AnalyticsConnectorListener f5147a;

    public f(AppMeasurementSdk appMeasurementSdk, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        this.f5147a = analyticsConnectorListener;
        appMeasurementSdk.registerOnMeasurementEventListener(new e(this));
    }

    @Override // Fd.a
    public final AnalyticsConnector.AnalyticsConnectorListener b() {
        return this.f5147a;
    }

    @Override // Fd.a
    public final void c() {
    }

    @Override // Fd.a
    public final void d(Set set) {
    }
}
