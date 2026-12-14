package Y3;

import B5.K;
import e.C3077C;
import gl.l0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public c f18610a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f18611b;

    public final void a() {
        c cVar = this.f18610a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.f18611b) {
            cVar.d(this, null);
        }
        i iVar = cVar.f18600b;
        K k10 = cVar.f18599a;
        iVar.getClass();
        if (Intrinsics.areEqual(this, iVar.f18619h) && -1 == iVar.f18618g) {
            e eVar = iVar.f18617f;
            if (eVar == null) {
                eVar = iVar.c(-1);
            }
            iVar.f18617f = null;
            iVar.f18618g = 0;
            iVar.f18619h = null;
            if (eVar == null) {
                ((C3077C) k10.f1509b).f43054a.run();
            } else {
                eVar.b();
            }
            l0 l0Var = iVar.f18612a;
            l0Var.getClass();
            l0Var.j(null, j.f18624k);
        }
        this.f18611b = false;
    }

    public void b(boolean z5) {
    }
}
