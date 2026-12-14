package androidx.compose.foundation.lazy.layout;

import B.H;
import K.m;
import Kj.n;
import L.A;
import L.C0573p;
import L.L;
import L.N;
import L.ViewOnAttachStateChangeListenerC0559b;
import L.z;
import Q0.j0;
import Q0.n0;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.talabat.R;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import q0.InterfaceC4620c;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class d implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f20765a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f20766b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f20767c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f20768d;

    public d(z zVar, InterfaceC4837r interfaceC4837r, m mVar, InterfaceC3475b0 interfaceC3475b0) {
        this.f20765a = zVar;
        this.f20766b = interfaceC4837r;
        this.f20767c = mVar;
        this.f20768d = interfaceC3475b0;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC4837r d7;
        InterfaceC4620c interfaceC4620c = (InterfaceC4620c) obj;
        ((Number) obj3).intValue();
        C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
        Object K5 = c3507s.K();
        Object obj4 = C3498n.f45850a;
        if (K5 == obj4) {
            K5 = new C0573p(interfaceC4620c, new G7.b(this.f20768d, 2));
            c3507s.g0(K5);
        }
        C0573p c0573p = (C0573p) K5;
        Object K9 = c3507s.K();
        if (K9 == obj4) {
            K9 = new n0(new io.sentry.internal.debugmeta.b(c0573p));
            c3507s.g0(K9);
        }
        n0 n0Var = (n0) K9;
        z zVar = this.f20765a;
        if (zVar != null) {
            c3507s.W(1743490539);
            c3507s.W(887527095);
            Object obj5 = N.f9439a;
            if (obj5 != null) {
                c3507s.W(1345648624);
                c3507s.p(false);
            } else {
                c3507s.W(1345697697);
                View view = (View) c3507s.j(AndroidCompositionLocals_androidKt.f21103f);
                boolean f6 = c3507s.f(view);
                Object K10 = c3507s.K();
                if (f6 || K10 == obj4) {
                    Object tag = view.getTag(R.id.compose_prefetch_scheduler);
                    K10 = tag instanceof L ? (L) tag : null;
                    if (K10 == null) {
                        K10 = new ViewOnAttachStateChangeListenerC0559b(view);
                        view.setTag(R.id.compose_prefetch_scheduler, K10);
                    }
                    c3507s.g0(K10);
                }
                obj5 = (L) K10;
                c3507s.p(false);
            }
            Object obj6 = obj5;
            c3507s.p(false);
            Object[] objArr = {zVar, c0573p, n0Var, obj6};
            boolean f10 = c3507s.f(zVar) | c3507s.h(c0573p) | c3507s.h(n0Var) | c3507s.h(obj6);
            Object K11 = c3507s.K();
            if (f10 || K11 == obj4) {
                Object h6 = new H(zVar, c0573p, n0Var, obj6, 4);
                c3507s.g0(h6);
                K11 = h6;
            }
            C3474b.e(objArr, (Function1) K11, c3507s);
            c3507s.p(false);
        } else {
            c3507s.W(1744076749);
            c3507s.p(false);
        }
        int i10 = A.f9399a;
        InterfaceC4837r interfaceC4837r = this.f20766b;
        if (zVar != null && (d7 = interfaceC4837r.d(new TraversablePrefetchStateModifierElement(zVar))) != null) {
            interfaceC4837r = d7;
        }
        boolean f11 = c3507s.f(c0573p);
        Object obj7 = this.f20767c;
        boolean f12 = f11 | c3507s.f(obj7);
        Object K12 = c3507s.K();
        if (f12 || K12 == obj4) {
            K12 = new Aj.b(7, c0573p, obj7);
            c3507s.g0(K12);
        }
        j0.a(n0Var, interfaceC4837r, (Function2) K12, c3507s, 8);
        return Unit.INSTANCE;
    }
}
