package Kd;

import Bd.o;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes.dex */
public final class c implements AnalyticsConnector.AnalyticsConnectorListener {

    /* renamed from: a, reason: collision with root package name */
    public o f9132a;

    /* renamed from: b, reason: collision with root package name */
    public C3.c f9133b;

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector.AnalyticsConnectorListener
    public final void onMessageTriggered(int i10, Bundle bundle) {
        String string;
        Locale locale = Locale.US;
        Objects.toString(bundle);
        Log.isLoggable("FirebaseCrashlytics", 2);
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        Md.b bVar = "clx".equals(bundle2.getString("_o")) ? this.f9132a : this.f9133b;
        if (bVar == null) {
            return;
        }
        bVar.r(bundle2, string);
    }
}
