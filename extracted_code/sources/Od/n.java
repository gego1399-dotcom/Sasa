package Od;

import Rh.J;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class n implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11346a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11347b;

    public /* synthetic */ n(int i10, Object obj) {
        this.f11346a = i10;
        this.f11347b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f11346a) {
            case 0:
                l lVar = ((p) this.f11347b).f11356h;
                lVar.getClass();
                Pd.e.a();
                Ae.d dVar = lVar.f11327c;
                Ud.c cVar = (Ud.c) dVar.f804b;
                String str = (String) dVar.f803a;
                cVar.getClass();
                boolean z5 = true;
                if (new File((File) cVar.f16225d, str).exists()) {
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    Ud.c cVar2 = (Ud.c) dVar.f804b;
                    cVar2.getClass();
                    new File((File) cVar2.f16225d, str).delete();
                } else {
                    String e10 = lVar.e();
                    if (e10 == null || !lVar.f11334j.c(e10)) {
                        z5 = false;
                    }
                }
                return Boolean.valueOf(z5);
            case 1:
                Wd.d dVar2 = (Wd.d) ((J) this.f11347b).f14493c;
                w wVar = (w) dVar2.f17991f;
                Wd.f fVar = (Wd.f) dVar2.f17987b;
                wVar.getClass();
                Pd.e.b();
                try {
                    HashMap b7 = w.b(fVar);
                    Bd.o oVar = new Bd.o(wVar.f11390b, b7);
                    oVar.K("User-Agent", "Crashlytics Android SDK/20.0.5");
                    oVar.K("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    w.a(oVar, fVar);
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    b7.toString();
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    return wVar.c(oVar.E());
                } catch (IOException e11) {
                    Log.e("FirebaseCrashlytics", "Settings request failed.", e11);
                    return null;
                }
            default:
                return (Integer) this.f11347b;
        }
    }
}
