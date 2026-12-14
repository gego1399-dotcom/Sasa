package Q0;

import androidx.compose.ui.node.LayoutNode;
import j0.C3901b;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import y.C5252J;

/* loaded from: classes3.dex */
public final class D implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public q1.t f12547a = q1.t.f54260b;

    /* renamed from: b, reason: collision with root package name */
    public float f12548b;

    /* renamed from: c, reason: collision with root package name */
    public float f12549c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I f12550d;

    public D(I i10) {
        this.f12550d = i10;
    }

    @Override // Q0.r
    public final boolean B() {
        S0.G g8 = this.f12550d.f12561a.f20939F.f14680d;
        return g8 == S0.G.f14647d || g8 == S0.G.f14645b;
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.f12549c;
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.f12548b;
    }

    @Override // Q0.r
    public final q1.t getLayoutDirection() {
        return this.f12547a;
    }

    @Override // Q0.o0
    public final List h(Object obj, Function2 function2) {
        I i10 = this.f12550d;
        i10.e();
        LayoutNode layoutNode = i10.f12561a;
        S0.G g8 = layoutNode.f20939F.f14680d;
        S0.G g9 = S0.G.f14644a;
        if (g8 != g9 && g8 != S0.G.f14646c && g8 != S0.G.f14645b && g8 != S0.G.f14647d) {
            P0.a.b("subcompose can only be used inside the measure or layout blocks");
        }
        C5252J c5252j = i10.f12567g;
        Object g10 = c5252j.g(obj);
        if (g10 == null) {
            g10 = (LayoutNode) i10.f12570j.k(obj);
            if (g10 != null) {
                if (i10.f12573o <= 0) {
                    P0.a.b("Check failed.");
                }
                i10.f12573o--;
            } else {
                g10 = i10.j(obj);
                if (g10 == null) {
                    int i11 = i10.f12564d;
                    LayoutNode layoutNode2 = new LayoutNode(2);
                    layoutNode.f20963p = true;
                    layoutNode.C(i11, layoutNode2);
                    Unit unit = Unit.INSTANCE;
                    layoutNode.f20963p = false;
                    g10 = layoutNode2;
                }
            }
            c5252j.m(obj, g10);
        }
        LayoutNode layoutNode3 = (LayoutNode) g10;
        if (CollectionsKt.P(i10.f12564d, layoutNode.n()) != layoutNode3) {
            int k10 = ((j0.e) ((C3901b) layoutNode.n()).f49727b).k(layoutNode3);
            if (k10 < i10.f12564d) {
                P0.a.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i12 = i10.f12564d;
            if (i12 != k10) {
                i10.g(k10, i12);
            }
        }
        i10.f12564d++;
        i10.i(layoutNode3, obj, false, function2);
        return (g8 == g9 || g8 == S0.G.f14646c) ? layoutNode3.m() : layoutNode3.l();
    }

    @Override // Q0.O
    public final N l0(int i10, int i11, Map map, Function1 function1, Function1 function12) {
        if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
            P0.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new C(i10, i11, map, function1, this, this.f12550d, function12);
    }
}
