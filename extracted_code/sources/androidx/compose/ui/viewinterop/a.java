package androidx.compose.ui.viewinterop;

import A.AbstractC0032a;
import S0.AbstractC0863d0;
import S0.C0872i;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import android.content.Context;
import android.view.View;
import androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC1349x;
import e0.K0;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import m4.f;
import mi.AbstractC4307q;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import q0.AbstractC4625h;
import q0.InterfaceC4623f;
import q1.InterfaceC4633e;
import q1.t;
import r2.AbstractC4691e;
import t0.AbstractC4820a;
import t0.AbstractC4836q;
import t0.InterfaceC4837r;
import t1.C4842b;
import t1.k;
import t1.l;
import t1.m;
import t1.q;
import y0.x;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final C4842b f21111a = C4842b.f55017g;

    public static final void a(Function1 function1, InterfaceC4837r interfaceC4837r, Function1 function12, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        InterfaceC4837r interfaceC4837r2;
        Function1 function13;
        Function1 function14;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1783766393);
        if ((i10 & 6) == 0) {
            i12 = (c3507s.h(function1) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c3507s.f(interfaceC4837r) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= c3507s.h(function12) ? 256 : 128;
        }
        if (c3507s.N(i12 & 1, (i12 & 147) != 146)) {
            C4842b c4842b = f21111a;
            Function1 function15 = i13 != 0 ? c4842b : function12;
            interfaceC4837r2 = interfaceC4837r;
            b(function1, interfaceC4837r2, c4842b, function15, c3507s, (i12 & 14) | 3072 | (i12 & 112) | ((i12 << 6) & 57344));
            function13 = function1;
            function14 = function15;
        } else {
            interfaceC4837r2 = interfaceC4837r;
            function13 = function1;
            c3507s.Q();
            function14 = function12;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new k(function13, interfaceC4837r2, function14, i10, i11);
        }
    }

    public static final void b(Function1 function1, InterfaceC4837r interfaceC4837r, Function1 function12, Function1 function13, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        f fVar;
        InterfaceC1349x interfaceC1349x;
        t tVar;
        InterfaceC4633e interfaceC4633e;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-180024211);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(function1) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(interfaceC4837r) ? 32 : 16;
        }
        int i12 = i11 | 384;
        if ((i10 & 3072) == 0) {
            i12 |= c3507s.h(function12) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c3507s.h(function13) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if (c3507s.N(i12 & 1, (i12 & 9363) != 9362)) {
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC4837r d7 = interfaceC4837r.d(FocusGroupPropertiesElement.f21109a);
            FocusTargetNode$FocusTargetElement focusTargetNode$FocusTargetElement = new AbstractC0863d0() { // from class: androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement
                public final boolean equals(Object obj) {
                    return obj == this;
                }

                @Override // S0.AbstractC0863d0
                public final AbstractC4836q h() {
                    return new x(0, 7, null);
                }

                public final int hashCode() {
                    return 1739042953;
                }

                @Override // S0.AbstractC0863d0
                public final /* bridge */ /* synthetic */ void i(AbstractC4836q abstractC4836q) {
                }
            };
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, d7.d(focusTargetNode$FocusTargetElement).d(FocusTargetPropertiesElement.f21110a).d(focusTargetNode$FocusTargetElement));
            InterfaceC4633e interfaceC4633e2 = (InterfaceC4633e) c3507s.j(AbstractC0931u0.f15469h);
            t tVar2 = (t) c3507s.j(AbstractC0931u0.n);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC1349x interfaceC1349x2 = (InterfaceC1349x) c3507s.j(AbstractC4691e.f54517a);
            f fVar2 = (f) c3507s.j(n4.a.f52145a);
            c3507s.W(1314800527);
            int i13 = i12 & 14;
            int hashCode2 = Long.hashCode(c3507s.f45926T);
            Context context = (Context) c3507s.j(AndroidCompositionLocals_androidKt.f21099b);
            androidx.compose.runtime.a p10 = C3474b.p(c3507s);
            InterfaceC4623f interfaceC4623f = (InterfaceC4623f) c3507s.j(AbstractC4625h.f54237a);
            View view = (View) c3507s.j(AndroidCompositionLocals_androidKt.f21103f);
            boolean h6 = c3507s.h(context) | ((((i13 & 14) ^ 6) > 4 && c3507s.f(function1)) || (i13 & 6) == 4) | c3507s.h(p10) | c3507s.h(interfaceC4623f) | c3507s.d(hashCode2) | c3507s.h(view);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                fVar = fVar2;
                interfaceC1349x = interfaceC1349x2;
                tVar = tVar2;
                interfaceC4633e = interfaceC4633e2;
                m mVar = new m(context, function1, p10, interfaceC4623f, hashCode2, view);
                c3507s.g0(mVar);
                K5 = mVar;
            } else {
                interfaceC1349x = interfaceC1349x2;
                fVar = fVar2;
                tVar = tVar2;
                interfaceC4633e = interfaceC4633e2;
            }
            Function0 function0 = (Function0) K5;
            c3507s.R(null, 125, null, 1);
            c3507s.f45943r = true;
            InterfaceC1349x interfaceC1349x3 = interfaceC1349x;
            if (c3507s.f45925S) {
                c3507s.k(function0);
            } else {
                c3507s.j0();
            }
            InterfaceC0877l.f14859d0.getClass();
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C3474b.q(c3507s, c2, l.f55064f);
            C3474b.q(c3507s, interfaceC4633e, l.f55065g);
            C3474b.q(c3507s, interfaceC1349x3, l.f55066h);
            C3474b.q(c3507s, fVar, l.f55067i);
            C3474b.q(c3507s, tVar, l.f55068j);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, function13, l.f55062d);
            C3474b.q(c3507s, function12, l.f55063e);
            c3507s.p(true);
            c3507s.p(false);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new K0(function1, interfaceC4837r, function12, function13, i10, 1);
        }
    }

    public static final q c(LayoutNode layoutNode) {
        q qVar = layoutNode.n;
        if (qVar != null) {
            return qVar;
        }
        throw AbstractC4307q.j("Required value was null.");
    }
}
