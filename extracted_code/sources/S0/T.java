package S0;

import Q0.InterfaceC0716w;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;
import y.AbstractC5256N;
import y.C5247E;

/* loaded from: classes3.dex */
public abstract class T extends androidx.compose.ui.node.c implements Q0.L {

    /* renamed from: p, reason: collision with root package name */
    public final NodeCoordinator f14706p;

    /* renamed from: r, reason: collision with root package name */
    public LinkedHashMap f14708r;

    /* renamed from: t, reason: collision with root package name */
    public Q0.N f14710t;
    public final C5247E u;

    /* renamed from: q, reason: collision with root package name */
    public long f14707q = 0;

    /* renamed from: s, reason: collision with root package name */
    public final Q0.K f14709s = new Q0.K(this);

    public T(NodeCoordinator nodeCoordinator) {
        this.f14706p = nodeCoordinator;
        C5247E c5247e = AbstractC5256N.f57892a;
        this.u = new C5247E();
    }

    public static final void E0(T t9, Q0.N n) {
        LinkedHashMap linkedHashMap;
        if (n != null) {
            t9.c0((n.getHeight() & 4294967295L) | (n.getWidth() << 32));
        } else {
            t9.c0(0L);
        }
        if (!Intrinsics.areEqual(t9.f14710t, n) && n != null && ((((linkedHashMap = t9.f14708r) != null && !linkedHashMap.isEmpty()) || !n.a().isEmpty()) && !Intrinsics.areEqual(n.a(), t9.f14708r))) {
            X x10 = t9.f14706p.f20990p.f20939F.f14691q;
            Intrinsics.checkNotNull(x10);
            x10.f14730r.f();
            LinkedHashMap linkedHashMap2 = t9.f14708r;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                t9.f14708r = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(n.a());
        }
        t9.f14710t = n;
    }

    @Override // androidx.compose.ui.node.c, Q0.r
    public final boolean B() {
        return true;
    }

    @Override // androidx.compose.ui.node.c
    public final void D0() {
        Z(this.f14707q, BitmapDescriptorFactory.HUE_RED, null);
    }

    public void F0() {
        v0().b();
    }

    public final void G0(long j10) {
        if (!q1.n.a(this.f14707q, j10)) {
            this.f14707q = j10;
            NodeCoordinator nodeCoordinator = this.f14706p;
            X x10 = nodeCoordinator.f20990p.f20939F.f14691q;
            if (x10 != null) {
                x10.m0();
            }
            androidx.compose.ui.node.c.B0(nodeCoordinator);
        }
        if (this.f21012k) {
            return;
        }
        n0(v0());
    }

    public final long H0(T t9, boolean z5) {
        long j10 = 0;
        T t10 = this;
        while (!Intrinsics.areEqual(t10, t9)) {
            if (!t10.f21010i || !z5) {
                j10 = q1.n.c(j10, t10.f14707q);
            }
            NodeCoordinator nodeCoordinator = t10.f14706p.f20992r;
            Intrinsics.checkNotNull(nodeCoordinator);
            t10 = nodeCoordinator.N0();
            Intrinsics.checkNotNull(t10);
        }
        return j10;
    }

    @Override // Q0.b0
    public final void Z(long j10, float f6, Function1 function1) {
        G0(j10);
        if (this.f21011j) {
            return;
        }
        F0();
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.f14706p.f0();
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.f14706p.getDensity();
    }

    @Override // Q0.r
    public final q1.t getLayoutDirection() {
        return this.f14706p.f20990p.f20971y;
    }

    @Override // Q0.b0, Q0.L
    public final Object j() {
        return this.f14706p.j();
    }

    @Override // androidx.compose.ui.node.c
    public final androidx.compose.ui.node.c p0() {
        NodeCoordinator nodeCoordinator = this.f14706p.f20991q;
        if (nodeCoordinator != null) {
            return nodeCoordinator.N0();
        }
        return null;
    }

    @Override // androidx.compose.ui.node.c, S0.InterfaceC0861c0
    public final LayoutNode q0() {
        return this.f14706p.f20990p;
    }

    @Override // androidx.compose.ui.node.c
    public final InterfaceC0716w s0() {
        return this.f14709s;
    }

    @Override // androidx.compose.ui.node.c
    public final boolean u0() {
        return this.f14710t != null;
    }

    @Override // androidx.compose.ui.node.c
    public final Q0.N v0() {
        Q0.N n = this.f14710t;
        if (n != null) {
            return n;
        }
        throw AbstractC4307q.j("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // androidx.compose.ui.node.c
    public final androidx.compose.ui.node.c y0() {
        NodeCoordinator nodeCoordinator = this.f14706p.f20992r;
        if (nodeCoordinator != null) {
            return nodeCoordinator.N0();
        }
        return null;
    }

    @Override // androidx.compose.ui.node.c
    public final long z0() {
        return this.f14707q;
    }
}
