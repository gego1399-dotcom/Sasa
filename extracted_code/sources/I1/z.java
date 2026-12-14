package i1;

import B.C0124a;
import Uj.o0;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.platform.AndroidComposeView;
import d1.J;
import d1.L;
import dc.C2914i0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class z implements r {

    /* renamed from: a, reason: collision with root package name */
    public final View f46647a;

    /* renamed from: b, reason: collision with root package name */
    public final C2914i0 f46648b;

    /* renamed from: c, reason: collision with root package name */
    public final ExecutorC3638A f46649c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f46650d;

    /* renamed from: e, reason: collision with root package name */
    public Function1 f46651e;

    /* renamed from: f, reason: collision with root package name */
    public Function1 f46652f;

    /* renamed from: g, reason: collision with root package name */
    public w f46653g;

    /* renamed from: h, reason: collision with root package name */
    public k f46654h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f46655i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f46656j;

    /* renamed from: k, reason: collision with root package name */
    public Rect f46657k;

    /* renamed from: l, reason: collision with root package name */
    public final C3647c f46658l;
    public final j0.e m;
    public Ye.p n;

    public z(View view, AndroidComposeView androidComposeView) {
        C2914i0 c2914i0 = new C2914i0(view);
        ExecutorC3638A executorC3638A = new ExecutorC3638A(0, Choreographer.getInstance());
        this.f46647a = view;
        this.f46648b = c2914i0;
        this.f46649c = executorC3638A;
        this.f46651e = C3646b.f46583f;
        this.f46652f = C3646b.f46584g;
        this.f46653g = new w(4, L.f41645b, "");
        this.f46654h = k.f46611g;
        this.f46655i = new ArrayList();
        this.f46656j = LazyKt.a(kotlin.j.f50884b, new o0(14, this));
        this.f46658l = new C3647c(androidComposeView, c2914i0);
        this.m = new j0.e(new y[16]);
    }

    @Override // i1.r
    public final void a(w wVar, q qVar, J j10, M0.G g8, C5365c c5365c, C5365c c5365c2) {
        C3647c c3647c = this.f46658l;
        synchronized (c3647c.f46590c) {
            try {
                c3647c.f46597j = wVar;
                c3647c.f46599l = qVar;
                c3647c.f46598k = j10;
                c3647c.m = g8;
                c3647c.n = c5365c;
                c3647c.f46600o = c5365c2;
                if (!c3647c.f46592e) {
                    if (c3647c.f46591d) {
                    }
                    Unit unit = Unit.INSTANCE;
                }
                c3647c.a();
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // i1.r
    public final void b() {
        i(y.f46642a);
    }

    /* JADX WARN: Type inference failed for: r14v14, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r14v22, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // i1.r
    public final void c(w wVar, w wVar2) {
        boolean z5 = (L.b(this.f46653g.f46638b, wVar2.f46638b) && Intrinsics.areEqual(this.f46653g.f46639c, wVar2.f46639c)) ? false : true;
        this.f46653g = wVar2;
        int size = this.f46655i.size();
        for (int i10 = 0; i10 < size; i10++) {
            s sVar = (s) ((WeakReference) this.f46655i.get(i10)).get();
            if (sVar != null) {
                sVar.f46626d = wVar2;
            }
        }
        C3647c c3647c = this.f46658l;
        synchronized (c3647c.f46590c) {
            c3647c.f46597j = null;
            c3647c.f46599l = null;
            c3647c.f46598k = null;
            c3647c.m = C3646b.f46581d;
            c3647c.n = null;
            c3647c.f46600o = null;
            Unit unit = Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(wVar, wVar2)) {
            if (z5) {
                C2914i0 c2914i0 = this.f46648b;
                int f6 = L.f(wVar2.f46638b);
                int e10 = L.e(wVar2.f46638b);
                L l10 = this.f46653g.f46639c;
                int f10 = l10 != null ? L.f(l10.f41647a) : -1;
                L l11 = this.f46653g.f46639c;
                ((InputMethodManager) c2914i0.f42130b.getValue()).updateSelection((View) c2914i0.f42131c, f6, e10, f10, l11 != null ? L.e(l11.f41647a) : -1);
                return;
            }
            return;
        }
        if (wVar != null && (!Intrinsics.areEqual(wVar.f46637a.f41673b, wVar2.f46637a.f41673b) || (L.b(wVar.f46638b, wVar2.f46638b) && !Intrinsics.areEqual(wVar.f46639c, wVar2.f46639c)))) {
            C2914i0 c2914i02 = this.f46648b;
            ((InputMethodManager) c2914i02.f42130b.getValue()).restartInput((View) c2914i02.f42131c);
            return;
        }
        int size2 = this.f46655i.size();
        for (int i11 = 0; i11 < size2; i11++) {
            s sVar2 = (s) ((WeakReference) this.f46655i.get(i11)).get();
            if (sVar2 != null) {
                w wVar3 = this.f46653g;
                C2914i0 c2914i03 = this.f46648b;
                if (sVar2.f46630h) {
                    sVar2.f46626d = wVar3;
                    if (sVar2.f46628f) {
                        ((InputMethodManager) c2914i03.f42130b.getValue()).updateExtractedText((View) c2914i03.f42131c, sVar2.f46627e, com.bumptech.glide.c.O(wVar3));
                    }
                    L l12 = wVar3.f46639c;
                    long j10 = wVar3.f46638b;
                    int f11 = l12 != null ? L.f(l12.f41647a) : -1;
                    L l13 = wVar3.f46639c;
                    ((InputMethodManager) c2914i03.f42130b.getValue()).updateSelection((View) c2914i03.f42131c, L.f(j10), L.e(j10), f11, l13 != null ? L.e(l13.f41647a) : -1);
                }
            }
        }
    }

    @Override // i1.r
    public final void d() {
        this.f46650d = false;
        this.f46651e = C3646b.f46585h;
        this.f46652f = C3646b.f46586i;
        this.f46657k = null;
        i(y.f46643b);
    }

    @Override // i1.r
    public final void e() {
        i(y.f46645d);
    }

    @Override // i1.r
    public final void f(w wVar, k kVar, C0124a c0124a, P.A a2) {
        this.f46650d = true;
        this.f46653g = wVar;
        this.f46654h = kVar;
        this.f46651e = c0124a;
        this.f46652f = a2;
        i(y.f46642a);
    }

    @Override // i1.r
    public final void g() {
        i(y.f46644c);
    }

    @Override // i1.r
    public final void h(C5365c c5365c) {
        Rect rect;
        this.f46657k = new Rect(Mj.a.R(c5365c.f58660a), Mj.a.R(c5365c.f58661b), Mj.a.R(c5365c.f58662c), Mj.a.R(c5365c.f58663d));
        if (!this.f46655i.isEmpty() || (rect = this.f46657k) == null) {
            return;
        }
        this.f46647a.requestRectangleOnScreen(new Rect(rect));
    }

    public final void i(y yVar) {
        this.m.b(yVar);
        if (this.n == null) {
            Ye.p pVar = new Ye.p(14, this);
            this.f46649c.execute(pVar);
            this.n = pVar;
        }
    }
}
