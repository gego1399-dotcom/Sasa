package M9;

import Kj.n;
import Ol.l;
import T0.AbstractC0931u0;
import W7.h;
import am.C1213b;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.V;
import com.talabat.R;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t0.InterfaceC4837r;
import y0.j;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10226a;

    public /* synthetic */ a(int i10) {
        this.f10226a = i10;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f10226a) {
            case 0:
                K.d item = (K.d) obj;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
                int intValue = ((Integer) obj3).intValue();
                Intrinsics.d(item, "$this$item");
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 17) != 16)) {
                    K0.c.c(Ol.d.G(R.drawable.cko_logo, c3507s, 0), null, null, null, null, BitmapDescriptorFactory.HUE_RED, null, c3507s, 48, 124);
                } else {
                    c3507s.Q();
                }
                return Unit.INSTANCE;
            case 1:
                InterfaceC4837r composed = (InterfaceC4837r) obj;
                ((Integer) obj3).getClass();
                Intrinsics.d(composed, "$this$composed");
                C3507s c3507s2 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s2.W(1504257340);
                Object K5 = c3507s2.K();
                Object obj4 = C3498n.f45850a;
                if (K5 == obj4) {
                    K5 = androidx.compose.runtime.d.j(Boolean.FALSE);
                    c3507s2.g0(K5);
                }
                InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
                Object K9 = c3507s2.K();
                if (K9 == obj4) {
                    K9 = androidx.compose.runtime.d.j(Boolean.FALSE);
                    c3507s2.g0(K9);
                }
                InterfaceC3475b0 interfaceC3475b02 = (InterfaceC3475b0) K9;
                if (((Boolean) interfaceC3475b0.getValue()).booleanValue()) {
                    c3507s2.W(-358015412);
                    c3507s2.W(2003319634);
                    View view = (View) c3507s2.j(AndroidCompositionLocals_androidKt.f21103f);
                    Boolean valueOf = Boolean.valueOf(l.P(view));
                    boolean h6 = c3507s2.h(view);
                    Object K10 = c3507s2.K();
                    Continuation continuation = null;
                    if (h6 || K10 == obj4) {
                        K10 = new V(view, continuation, 9);
                        c3507s2.g0(K10);
                    }
                    InterfaceC3475b0 k10 = androidx.compose.runtime.d.k(c3507s2, valueOf, (Function2) K10);
                    c3507s2.p(false);
                    Object obj5 = (j) c3507s2.j(AbstractC0931u0.f15470i);
                    Boolean bool = (Boolean) k10.getValue();
                    bool.getClass();
                    boolean f6 = c3507s2.f(k10) | c3507s2.h(obj5);
                    Object K11 = c3507s2.K();
                    if (f6 || K11 == obj4) {
                        Object bVar = new Li.b(obj5, k10, interfaceC3475b02, continuation, 5);
                        c3507s2.g0(bVar);
                        K11 = bVar;
                    }
                    C3474b.f(c3507s2, bool, (Function2) K11);
                } else {
                    c3507s2.W(-359558778);
                }
                c3507s2.p(false);
                Object K12 = c3507s2.K();
                if (K12 == obj4) {
                    K12 = new h(9, interfaceC3475b0, interfaceC3475b02);
                    c3507s2.g0(K12);
                }
                InterfaceC4837r c2 = androidx.compose.ui.focus.a.c(composed, (Function1) K12);
                c3507s2.p(false);
                return c2;
            default:
                K.d item2 = (K.d) obj;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                Intrinsics.d(item2, "$this$item");
                C3507s c3507s3 = (C3507s) interfaceC3500o2;
                if (c3507s3.N(intValue2 & 1, (intValue2 & 17) != 16)) {
                    K0.c.c(am.h.a((C1213b) W8.b.f17766h.getValue(), c3507s3, 0), null, null, null, null, BitmapDescriptorFactory.HUE_RED, null, c3507s3, 48, 124);
                } else {
                    c3507s3.Q();
                }
                return Unit.INSTANCE;
        }
    }
}
