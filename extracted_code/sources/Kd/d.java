package Kd;

import Od.p;
import android.content.SharedPreferences;
import com.google.firebase.FirebaseApp;
import java.util.Collections;
import java.util.Map;
import tc.C4874j;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final p f9134a;

    public d(p pVar) {
        this.f9134a = pVar;
    }

    public static d a() {
        d dVar = (d) FirebaseApp.d().get(d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    public final void b(Throwable th2) {
        Map map = Collections.EMPTY_MAP;
        p pVar = this.f9134a;
        pVar.f11362p.f12446a.a(new Aa.c(pVar, th2));
    }

    public final void c(Boolean bool) {
        Ih.d dVar = this.f9134a.f11350b;
        synchronized (dVar) {
            dVar.f8113f = bool;
            SharedPreferences.Editor edit = ((SharedPreferences) dVar.f8109b).edit();
            edit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
            edit.apply();
            synchronized (dVar.f8111d) {
                try {
                    if (dVar.h()) {
                        if (!dVar.f8108a) {
                            ((C4874j) dVar.f8112e).d(null);
                            dVar.f8108a = true;
                        }
                    } else if (dVar.f8108a) {
                        dVar.f8112e = new C4874j();
                        dVar.f8108a = false;
                    }
                } finally {
                }
            }
        }
    }
}
