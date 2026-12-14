package t1;

import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.AbstractC0882q;
import S0.u0;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import y0.x;
import y0.y;

/* loaded from: classes3.dex */
public final class o extends AbstractC4836q implements y0.p, ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: o, reason: collision with root package name */
    public View f55078o;

    /* renamed from: p, reason: collision with root package name */
    public ViewTreeObserver f55079p;

    /* renamed from: q, reason: collision with root package name */
    public final n f55080q = new n(this, 0);

    /* renamed from: r, reason: collision with root package name */
    public final n f55081r = new n(this, 1);

    @Override // t0.AbstractC4836q
    public final void C0() {
        ViewTreeObserver viewTreeObserver = AbstractC0882q.q(this).getViewTreeObserver();
        this.f55079p = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        ViewTreeObserver viewTreeObserver = this.f55079p;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.f55079p = null;
        AbstractC0882q.q(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
        this.f55078o = null;
    }

    public final x K0() {
        if (!this.f54998a.n) {
            P0.a.b("visitLocalDescendants called on an unattached node");
        }
        AbstractC4836q abstractC4836q = this.f54998a;
        if ((abstractC4836q.f55001d & 1024) != 0) {
            boolean z5 = false;
            for (AbstractC4836q abstractC4836q2 = abstractC4836q.f55003f; abstractC4836q2 != null; abstractC4836q2 = abstractC4836q2.f55003f) {
                if ((abstractC4836q2.f55000c & 1024) != 0) {
                    AbstractC4836q abstractC4836q3 = abstractC4836q2;
                    j0.e eVar = null;
                    while (abstractC4836q3 != null) {
                        if (abstractC4836q3 instanceof x) {
                            x xVar = (x) abstractC4836q3;
                            if (z5) {
                                return xVar;
                            }
                            z5 = true;
                        } else if ((abstractC4836q3.f55000c & 1024) != 0 && (abstractC4836q3 instanceof AbstractC0881p)) {
                            int i10 = 0;
                            for (AbstractC4836q abstractC4836q4 = ((AbstractC0881p) abstractC4836q3).f14868p; abstractC4836q4 != null; abstractC4836q4 = abstractC4836q4.f55003f) {
                                if ((abstractC4836q4.f55000c & 1024) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        abstractC4836q3 = abstractC4836q4;
                                    } else {
                                        if (eVar == null) {
                                            eVar = new j0.e(new AbstractC4836q[16]);
                                        }
                                        if (abstractC4836q3 != null) {
                                            eVar.b(abstractC4836q3);
                                            abstractC4836q3 = null;
                                        }
                                        eVar.b(abstractC4836q4);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        abstractC4836q3 = AbstractC0880o.b(eVar);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }

    @Override // y0.p
    public final void h0(y0.m mVar) {
        mVar.a(false);
        mVar.d(this.f55080q);
        mVar.b(this.f55081r);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (AbstractC0880o.g(this).m == null) {
            return;
        }
        View c2 = j.c(this);
        y0.j focusOwner = AbstractC0880o.h(this).getFocusOwner();
        u0 h6 = AbstractC0880o.h(this);
        boolean z5 = (view == null || Intrinsics.areEqual(view, h6) || !j.a(c2, view)) ? false : true;
        boolean z6 = (view2 == null || Intrinsics.areEqual(view2, h6) || !j.a(c2, view2)) ? false : true;
        if (z5 && z6) {
            this.f55078o = view2;
            return;
        }
        if (!z6) {
            if (!z5) {
                this.f55078o = null;
                return;
            }
            this.f55078o = null;
            if (K0().M0().a()) {
                ((y0.l) focusOwner).c(8, false, false);
                return;
            }
            return;
        }
        this.f55078o = view2;
        x K02 = K0();
        int ordinal = K02.M0().ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            return;
        }
        if (ordinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        y.e(K02);
    }
}
