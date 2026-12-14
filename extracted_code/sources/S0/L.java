package S0;

import Q0.AbstractC0697c;
import Q0.C0707m;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final Q0.b0 f14664a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14666c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14667d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f14668e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14669f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14670g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC0858b f14671h;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f14673j;

    /* renamed from: b, reason: collision with root package name */
    public boolean f14665b = true;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f14672i = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public L(InterfaceC0858b interfaceC0858b, int i10) {
        this.f14673j = i10;
        this.f14664a = (Q0.b0) interfaceC0858b;
    }

    /* JADX WARN: Type inference failed for: r12v5, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.i] */
    /* JADX WARN: Type inference failed for: r3v5, types: [Q0.b0, S0.b] */
    public static final void a(L l10, C0707m c0707m, int i10, NodeCoordinator nodeCoordinator) {
        HashMap hashMap = l10.f14672i;
        float f6 = i10;
        long floatToRawIntBits = Float.floatToRawIntBits(f6) << 32;
        long floatToRawIntBits2 = Float.floatToRawIntBits(f6) & 4294967295L;
        while (true) {
            long j10 = floatToRawIntBits | floatToRawIntBits2;
            do {
                switch (l10.f14673j) {
                    case 0:
                        C0866f c0866f = NodeCoordinator.f20973K;
                        j10 = nodeCoordinator.k1(j10);
                        break;
                    default:
                        T N02 = nodeCoordinator.N0();
                        Intrinsics.checkNotNull(N02);
                        long j11 = N02.f14707q;
                        j10 = C5364b.f((Float.floatToRawIntBits((int) (j11 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j11 >> 32)) << 32), j10);
                        break;
                }
                nodeCoordinator = nodeCoordinator.f20992r;
                Intrinsics.checkNotNull(nodeCoordinator);
                if (Intrinsics.areEqual(nodeCoordinator, l10.f14664a.C())) {
                    int round = Math.round(c0707m instanceof C0707m ? Float.intBitsToFloat((int) (j10 & 4294967295L)) : Float.intBitsToFloat((int) (j10 >> 32)));
                    if (hashMap.containsKey(c0707m)) {
                        int intValue = ((Number) kotlin.collections.y.o(c0707m, hashMap)).intValue();
                        C0707m c0707m2 = AbstractC0697c.f12602a;
                        round = ((Number) c0707m.f12634a.invoke(Integer.valueOf(intValue), Integer.valueOf(round))).intValue();
                    }
                    hashMap.put(c0707m, Integer.valueOf(round));
                    return;
                }
            } while (!l10.b(nodeCoordinator).containsKey(c0707m));
            float c2 = l10.c(nodeCoordinator, c0707m);
            long floatToRawIntBits3 = Float.floatToRawIntBits(c2);
            long floatToRawIntBits4 = Float.floatToRawIntBits(c2);
            floatToRawIntBits = floatToRawIntBits3 << 32;
            floatToRawIntBits2 = floatToRawIntBits4 & 4294967295L;
        }
    }

    public final Map b(NodeCoordinator nodeCoordinator) {
        switch (this.f14673j) {
            case 0:
                return nodeCoordinator.v0().a();
            default:
                T N02 = nodeCoordinator.N0();
                Intrinsics.checkNotNull(N02);
                return N02.v0().a();
        }
    }

    public final int c(NodeCoordinator nodeCoordinator, C0707m c0707m) {
        switch (this.f14673j) {
            case 0:
                return nodeCoordinator.V(c0707m);
            default:
                T N02 = nodeCoordinator.N0();
                Intrinsics.checkNotNull(N02);
                return N02.V(c0707m);
        }
    }

    public final boolean d() {
        return this.f14666c || this.f14668e || this.f14669f || this.f14670g;
    }

    public final boolean e() {
        h();
        return this.f14671h != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Q0.b0, S0.b] */
    public final void f() {
        this.f14665b = true;
        ?? r02 = this.f14664a;
        InterfaceC0858b e10 = r02.e();
        if (e10 == null) {
            return;
        }
        if (this.f14666c) {
            e10.U();
        } else if (this.f14668e || this.f14667d) {
            e10.requestLayout();
        }
        if (this.f14669f) {
            r02.U();
        }
        if (this.f14670g) {
            r02.requestLayout();
        }
        e10.a().f();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [Q0.b0, S0.b] */
    public final void g() {
        HashMap hashMap = this.f14672i;
        hashMap.clear();
        C0856a c0856a = new C0856a(this);
        ?? r22 = this.f14664a;
        r22.N(c0856a);
        hashMap.putAll(b(r22.C()));
        this.f14665b = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if (r0 != false) goto L29;
     */
    /* JADX WARN: Type inference failed for: r1v0, types: [Q0.b0, S0.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            r2 = this;
            boolean r0 = r2.d()
            Q0.b0 r1 = r2.f14664a
            if (r0 == 0) goto L9
            goto L51
        L9:
            S0.b r0 = r1.e()
            if (r0 != 0) goto L10
            goto L53
        L10:
            S0.L r0 = r0.a()
            S0.b r1 = r0.f14671h
            if (r1 == 0) goto L23
            S0.L r0 = r1.a()
            boolean r0 = r0.d()
            if (r0 == 0) goto L23
            goto L51
        L23:
            S0.b r0 = r2.f14671h
            if (r0 == 0) goto L53
            S0.L r1 = r0.a()
            boolean r1 = r1.d()
            if (r1 == 0) goto L32
            goto L53
        L32:
            S0.b r1 = r0.e()
            if (r1 == 0) goto L41
            S0.L r1 = r1.a()
            if (r1 == 0) goto L41
            r1.h()
        L41:
            S0.b r0 = r0.e()
            if (r0 == 0) goto L50
            S0.L r0 = r0.a()
            if (r0 == 0) goto L50
            S0.b r1 = r0.f14671h
            goto L51
        L50:
            r1 = 0
        L51:
            r2.f14671h = r1
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.L.h():void");
    }
}
