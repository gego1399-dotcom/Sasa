package md;

import O4.C0638e;
import P4.C0686e;
import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.recaptcha.internal.I7;
import dc.C2914i0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class K implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51797a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f51798b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f51799c;

    public /* synthetic */ K(int i10, Object obj, Object obj2) {
        this.f51797a = i10;
        this.f51798b = obj;
        this.f51799c = obj2;
    }

    private final void a() {
        W4.o oVar;
        C0686e c0686e = ((V4.b) this.f51799c).f16745a.f12335f;
        String str = (String) this.f51798b;
        synchronized (c0686e.f12287k) {
            try {
                P4.K c2 = c0686e.c(str);
                oVar = c2 != null ? c2.f12246a : null;
            } finally {
            }
        }
        if (oVar == null || Intrinsics.areEqual(C0638e.f11115j, oVar.f17592j)) {
            return;
        }
        synchronized (((V4.b) this.f51799c).f16747c) {
            ((V4.b) this.f51799c).f16750f.put(Vb.c.v(oVar), oVar);
            V4.b bVar = (V4.b) this.f51799c;
            ((V4.b) this.f51799c).f16751g.put(Vb.c.v(oVar), S4.l.a(bVar.f16752h, oVar, ((Y4.b) bVar.f16746b).f18633b, bVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0354 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 2006
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: md.K.run():void");
    }

    public String toString() {
        switch (this.f51797a) {
            case 0:
                C2914i0 c2914i0 = new C2914i0(K.class.getSimpleName());
                J j10 = (J) this.f51799c;
                I7 i72 = new I7();
                ((I7) c2914i0.f42132d).f31783b = i72;
                c2914i0.f42132d = i72;
                i72.f31782a = j10;
                return c2914i0.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ K(int i10, Object obj, Object obj2, boolean z5) {
        this.f51797a = i10;
        this.f51799c = obj;
        this.f51798b = obj2;
    }

    public K(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z5) {
        this.f51797a = 5;
        this.f51799c = swipeDismissBehavior;
        this.f51798b = view;
    }
}
