package T0;

import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.talabat.R;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.C3512x;
import h0.InterfaceC3500o;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import s0.AbstractC4764g;

/* loaded from: classes3.dex */
public final class q1 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15440c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f15441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f15442e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q1(r1 r1Var, Function2 function2, int i10) {
        super(2);
        this.f15440c = i10;
        this.f15441d = r1Var;
        this.f15442e = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f15440c) {
            case 0:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Number) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    AndroidCompositionLocals_androidKt.a(this.f15441d.f15447a, this.f15442e, c3507s, 0);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue2 = ((Number) obj2).intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    r1 r1Var = this.f15441d;
                    AndroidComposeView androidComposeView = r1Var.f15447a;
                    Object tag = androidComposeView.getTag(R.id.inspection_slot_table_set);
                    Continuation continuation = null;
                    Set set = (!(tag instanceof Set) || ((tag instanceof Lj.a) && !(tag instanceof Lj.e))) ? null : (Set) tag;
                    if (set == null) {
                        Object parent = androidComposeView.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof Lj.a) && !(tag2 instanceof Lj.e))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        C3512x c3512x = c3507s2.f45927U;
                        if (c3512x == null) {
                            c3512x = new C3512x(c3507s2.f45935h);
                            c3507s2.f45927U = c3512x;
                        }
                        set.add(c3512x);
                        c3507s2.f45942q = true;
                        c3507s2.f45909C = true;
                        c3507s2.f45930c.n();
                        c3507s2.f45914H.n();
                        h0.A0 a02 = c3507s2.f45915I;
                        h0.x0 x0Var = a02.f45684a;
                        a02.f45688e = x0Var.f45988j;
                        a02.f45689f = x0Var.f45989k;
                    }
                    boolean h6 = c3507s2.h(r1Var);
                    Object K5 = c3507s2.K();
                    h0.W w6 = C3498n.f45850a;
                    if (h6 || K5 == w6) {
                        K5 = new p1(r1Var, continuation, 0);
                        c3507s2.g0(K5);
                    }
                    C3474b.f(c3507s2, androidComposeView, (Function2) K5);
                    boolean h10 = c3507s2.h(r1Var);
                    Object K9 = c3507s2.K();
                    if (h10 || K9 == w6) {
                        K9 = new p1(r1Var, continuation, 1);
                        c3507s2.g0(K9);
                    }
                    C3474b.f(c3507s2, androidComposeView, (Function2) K9);
                    C3474b.a(AbstractC4764g.f54722a.a(set), p0.h.d(-280240369, new q1(r1Var, this.f15442e, 0), c3507s2), c3507s2, 56);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
