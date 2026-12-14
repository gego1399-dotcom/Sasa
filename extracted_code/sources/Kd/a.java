package Kd;

import Bd.o;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import ye.InterfaceC5343a;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Nd.a, Md.a, InterfaceC5343a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f9128a;

    public /* synthetic */ a(b bVar) {
        this.f9128a = bVar;
    }

    @Override // ye.InterfaceC5343a
    public void b(InterfaceC5344b interfaceC5344b) {
        b bVar = this.f9128a;
        Log.isLoggable("FirebaseCrashlytics", 3);
        AnalyticsConnector analyticsConnector = (AnalyticsConnector) interfaceC5344b.get();
        C3.c cVar = new C3.c(analyticsConnector);
        c cVar2 = new c();
        AnalyticsConnector.AnalyticsConnectorHandle registerAnalyticsConnectorListener = analyticsConnector.registerAnalyticsConnectorListener("clx", cVar2);
        if (registerAnalyticsConnectorListener == null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            registerAnalyticsConnectorListener = analyticsConnector.registerAnalyticsConnectorListener("crash", cVar2);
            if (registerAnalyticsConnectorListener != null) {
                Log.w("FirebaseCrashlytics", "A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.", null);
            }
        }
        if (registerAnalyticsConnectorListener == null) {
            Log.w("FirebaseCrashlytics", "Could not register Firebase Analytics listener; a listener is already registered.", null);
            return;
        }
        Log.isLoggable("FirebaseCrashlytics", 3);
        C3.c cVar3 = new C3.c();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        o oVar = new o(cVar);
        synchronized (bVar) {
            try {
                Iterator it = bVar.f9131c.iterator();
                while (it.hasNext()) {
                    cVar3.g((Od.o) it.next());
                }
                cVar2.f9133b = cVar3;
                cVar2.f9132a = oVar;
                bVar.f9130b = cVar3;
                bVar.f9129a = oVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Nd.a
    public void g(Od.o oVar) {
        b bVar = this.f9128a;
        synchronized (bVar) {
            try {
                if (bVar.f9130b instanceof Nd.b) {
                    bVar.f9131c.add(oVar);
                }
                bVar.f9130b.g(oVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Md.a
    public void v(Bundle bundle) {
        this.f9128a.f9129a.v(bundle);
    }
}
