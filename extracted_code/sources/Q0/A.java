package Q0;

import S0.C0859b0;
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
public final class A implements o0, O {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f12530a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f12531b;

    public A(I i10) {
        this.f12531b = i10;
        this.f12530a = i10.f12568h;
    }

    @Override // Q0.r
    public final boolean B() {
        return this.f12530a.B();
    }

    @Override // q1.InterfaceC4633e
    public final int F(float f6) {
        return this.f12530a.F(f6);
    }

    @Override // q1.InterfaceC4633e
    public final float G(long j10) {
        return this.f12530a.G(j10);
    }

    @Override // Q0.O
    public final N Q(int i10, int i11, Map map, Function1 function1) {
        return this.f12530a.l0(i10, i11, map, null, function1);
    }

    @Override // q1.InterfaceC4633e
    public final float a0(int i10) {
        return this.f12530a.a0(i10);
    }

    @Override // q1.InterfaceC4633e
    public final float b0(float f6) {
        return f6 / this.f12530a.getDensity();
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.f12530a.f12549c;
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.f12530a.f12548b;
    }

    @Override // Q0.r
    public final q1.t getLayoutDirection() {
        return this.f12530a.f12547a;
    }

    @Override // Q0.o0
    public final List h(Object obj, Function2 function2) {
        I i10 = this.f12531b;
        C5252J c5252j = i10.f12572l;
        C5252J c5252j2 = i10.f12570j;
        LayoutNode layoutNode = i10.f12561a;
        C5252J c5252j3 = i10.f12567g;
        LayoutNode layoutNode2 = (LayoutNode) c5252j3.g(obj);
        if (layoutNode2 != null && ((j0.e) ((C3901b) layoutNode.n()).f49727b).k(layoutNode2) < i10.f12564d) {
            return layoutNode2.m();
        }
        j0.e eVar = i10.m;
        if (eVar.f49737c < i10.f12565e) {
            P0.a.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        int i11 = eVar.f49737c;
        int i12 = i10.f12565e;
        if (i11 == i12) {
            eVar.b(obj);
        } else {
            Object[] objArr = eVar.f49735a;
            Object obj2 = objArr[i12];
            objArr[i12] = obj;
        }
        i10.f12565e++;
        if (c5252j2.b(obj)) {
            LayoutNode layoutNode3 = (LayoutNode) c5252j2.g(obj);
            B b7 = layoutNode3 != null ? (B) i10.f12566f.g(layoutNode3) : null;
            if (b7 != null && b7.f12535d) {
                i10.i(layoutNode3, obj, false, function2);
            }
        } else {
            if (layoutNode.J()) {
                i10.e();
                if (!c5252j3.c(obj)) {
                    c5252j.k(obj);
                    Object g8 = c5252j2.g(obj);
                    if (g8 == null) {
                        g8 = i10.j(obj);
                        if (g8 != null) {
                            i10.g(((j0.e) ((C3901b) layoutNode.n()).f49727b).k(g8), ((j0.e) ((C3901b) layoutNode.n()).f49727b).f49737c);
                            i10.f12573o++;
                        } else {
                            int i13 = ((j0.e) ((C3901b) layoutNode.n()).f49727b).f49737c;
                            LayoutNode layoutNode4 = new LayoutNode(2);
                            layoutNode.f20963p = true;
                            layoutNode.C(i13, layoutNode4);
                            Unit unit = Unit.INSTANCE;
                            layoutNode.f20963p = false;
                            i10.f12573o++;
                            g8 = layoutNode4;
                        }
                        c5252j2.m(obj, g8);
                    }
                    i10.i((LayoutNode) g8, obj, false, function2);
                }
            }
            c5252j.m(obj, !layoutNode.J() ? new G() : new H(i10, obj));
            if (layoutNode.f20939F.f14680d == S0.G.f14646c) {
                layoutNode.X(true);
            } else {
                LayoutNode.Y(layoutNode, true, 6);
            }
        }
        LayoutNode layoutNode5 = (LayoutNode) c5252j2.g(obj);
        if (layoutNode5 == null) {
            return CollectionsKt.emptyList();
        }
        List h02 = layoutNode5.f20939F.f14690p.h0();
        int size = h02.size();
        for (int i14 = 0; i14 < size; i14++) {
            ((C0859b0) ((C3901b) h02).get(i14)).f14762f.f14678b = true;
        }
        return h02;
    }

    @Override // q1.InterfaceC4633e
    public final float i0(float f6) {
        return this.f12530a.getDensity() * f6;
    }

    @Override // q1.InterfaceC4633e
    public final long k(float f6) {
        return this.f12530a.k(f6);
    }

    @Override // q1.InterfaceC4633e
    public final long l(long j10) {
        return this.f12530a.l(j10);
    }

    @Override // Q0.O
    public final N l0(int i10, int i11, Map map, Function1 function1, Function1 function12) {
        return this.f12530a.l0(i10, i11, map, function1, function12);
    }

    @Override // q1.InterfaceC4633e
    public final float m(long j10) {
        return this.f12530a.m(j10);
    }

    @Override // q1.InterfaceC4633e
    public final long r0(long j10) {
        return this.f12530a.r0(j10);
    }

    @Override // q1.InterfaceC4633e
    public final long s(float f6) {
        return this.f12530a.s(f6);
    }
}
