package Xh;

import android.util.Log;
import androidx.room.I;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import tc.C4874j;
import tc.C4881q;

/* loaded from: classes4.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18381a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4874j f18382b;

    public /* synthetic */ k(int i10, C4874j c4874j) {
        this.f18381a = i10;
        this.f18382b = c4874j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4881q c4881q;
        switch (this.f18381a) {
            case 0:
                C4874j c4874j = this.f18382b;
                try {
                    c4874j.b(null);
                    break;
                } catch (Exception e10) {
                    c4874j.a(e10);
                    return;
                }
            case 1:
                FlutterFirebasePluginRegistry.lambda$didReinitializeFirebaseCore$1(this.f18382b);
                break;
            case 2:
                C4874j c4874j2 = this.f18382b;
                try {
                    c4874j2.b(null);
                    break;
                } catch (Exception e11) {
                    c4874j2.a(e11);
                    return;
                }
            case 3:
                C4874j c4874j3 = this.f18382b;
                try {
                    Od.l lVar = Kd.d.a().f9134a.f11356h;
                    if (lVar.f11341s.compareAndSet(false, true)) {
                        c4881q = lVar.f11338p.f55147a;
                    } else {
                        Log.w("FirebaseCrashlytics", "checkForUnsentReports should only be called once per execution.", null);
                        c4881q = I.Y0(Boolean.FALSE);
                    }
                    Boolean bool = (Boolean) I.J(c4881q);
                    bool.booleanValue();
                    Dl.e eVar = new Dl.e();
                    eVar.put("unsentReports", bool);
                    c4874j3.b(eVar);
                    break;
                } catch (Exception e12) {
                    c4874j3.a(e12);
                    return;
                }
            case 4:
                C4874j c4874j4 = this.f18382b;
                try {
                    Od.l lVar2 = Kd.d.a().f9134a.f11356h;
                    lVar2.f11339q.d(Boolean.FALSE);
                    C4881q c4881q2 = lVar2.f11340r.f55147a;
                    c4874j4.b(null);
                    break;
                } catch (Exception e13) {
                    c4874j4.a(e13);
                    return;
                }
            case 5:
                C4874j c4874j5 = this.f18382b;
                try {
                    Od.l lVar3 = Kd.d.a().f9134a.f11356h;
                    lVar3.f11339q.d(Boolean.TRUE);
                    C4881q c4881q3 = lVar3.f11340r.f55147a;
                    c4874j5.b(null);
                    break;
                } catch (Exception e14) {
                    c4874j5.a(e14);
                    return;
                }
            default:
                C4874j c4874j6 = this.f18382b;
                try {
                    boolean z5 = Kd.d.a().f9134a.f11355g;
                    Dl.e eVar2 = new Dl.e();
                    eVar2.put("didCrashOnPreviousExecution", Boolean.valueOf(z5));
                    c4874j6.b(eVar2);
                    break;
                } catch (Exception e15) {
                    c4874j6.a(e15);
                }
        }
    }

    public /* synthetic */ k(Zh.c cVar, C4874j c4874j, int i10) {
        this.f18381a = i10;
        this.f18382b = c4874j;
    }
}
