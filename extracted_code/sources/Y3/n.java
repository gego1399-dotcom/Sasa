package Y3;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import gl.l0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class n implements OnBackAnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f18627a;

    public n(o oVar) {
        this.f18627a = oVar;
    }

    public final void onBackCancelled() {
        o oVar = this.f18627a;
        c cVar = oVar.f18610a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!oVar.f18611b) {
            cVar.d(oVar, null);
        }
        i iVar = cVar.f18600b;
        iVar.getClass();
        if (Intrinsics.areEqual(oVar, iVar.f18619h) && -1 == iVar.f18618g) {
            e eVar = iVar.f18617f;
            if (eVar == null) {
                eVar = iVar.c(-1);
            }
            iVar.f18617f = null;
            iVar.f18618g = 0;
            iVar.f18619h = null;
            if (eVar != null) {
                eVar.a();
            }
            l0 l0Var = iVar.f18612a;
            l0Var.getClass();
            l0Var.j(null, j.f18624k);
        }
        oVar.f18611b = false;
    }

    public final void onBackInvoked() {
        this.f18627a.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        Intrinsics.d(backEvent, "backEvent");
        b a2 = S1.d.a(backEvent);
        o oVar = this.f18627a;
        c cVar = oVar.f18610a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (oVar.f18611b) {
            i iVar = cVar.f18600b;
            iVar.getClass();
            if (Intrinsics.areEqual(oVar, iVar.f18619h) && -1 == iVar.f18618g) {
                e eVar = iVar.f18617f;
                if (eVar == null) {
                    eVar = iVar.c(-1);
                }
                if (eVar != null) {
                    eVar.c(a2);
                }
                l0 l0Var = iVar.f18612a;
                k kVar = new k(a2);
                l0Var.getClass();
                l0Var.j(null, kVar);
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        Intrinsics.d(backEvent, "backEvent");
        b a2 = S1.d.a(backEvent);
        o oVar = this.f18627a;
        c cVar = oVar.f18610a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (oVar.f18611b) {
            return;
        }
        cVar.d(oVar, a2);
        oVar.f18611b = true;
    }
}
