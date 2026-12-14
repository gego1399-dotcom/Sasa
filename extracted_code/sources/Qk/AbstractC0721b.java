package Qk;

import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: Qk.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0721b extends AbstractC0729j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0721b(Pk.o oVar) {
        super(oVar);
        if (oVar != null) {
        } else {
            m(0);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m(int r9) {
        /*
            r0 = 4
            r1 = 3
            r2 = 1
            if (r9 == r2) goto Lc
            if (r9 == r1) goto Lc
            if (r9 == r0) goto Lc
            java.lang.String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Le
        Lc:
            java.lang.String r3 = "@NotNull method %s.%s must not return null"
        Le:
            r4 = 2
            if (r9 == r2) goto L17
            if (r9 == r1) goto L17
            if (r9 == r0) goto L17
            r5 = r1
            goto L18
        L17:
            r5 = r4
        L18:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor"
            r7 = 0
            if (r9 == r2) goto L2f
            if (r9 == r4) goto L2a
            if (r9 == r1) goto L2f
            if (r9 == r0) goto L2f
            java.lang.String r8 = "storageManager"
            r5[r7] = r8
            goto L31
        L2a:
            java.lang.String r8 = "classifier"
            r5[r7] = r8
            goto L31
        L2f:
            r5[r7] = r6
        L31:
            if (r9 == r2) goto L3f
            if (r9 == r1) goto L3a
            if (r9 == r0) goto L3a
            r5[r2] = r6
            goto L43
        L3a:
            java.lang.String r6 = "getAdditionalNeighboursInSupertypeGraph"
            r5[r2] = r6
            goto L43
        L3f:
            java.lang.String r6 = "getBuiltIns"
            r5[r2] = r6
        L43:
            if (r9 == r2) goto L54
            if (r9 == r4) goto L50
            if (r9 == r1) goto L54
            if (r9 == r0) goto L54
            java.lang.String r6 = "<init>"
            r5[r4] = r6
            goto L54
        L50:
            java.lang.String r6 = "isSameClassifier"
            r5[r4] = r6
        L54:
            java.lang.String r3 = java.lang.String.format(r3, r5)
            if (r9 == r2) goto L64
            if (r9 == r1) goto L64
            if (r9 == r0) goto L64
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r3)
            goto L69
        L64:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r3)
        L69:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Qk.AbstractC0721b.m(int):void");
    }

    @Override // Qk.AbstractC0729j
    public final AbstractC0744z b() {
        if (Xj.h.F(j())) {
            return null;
        }
        return i().e();
    }

    @Override // Qk.AbstractC0729j
    public final Collection c() {
        InterfaceC1191j j10 = j().j();
        if (j10 instanceof InterfaceC1186e) {
            Zk.l lVar = new Zk.l();
            InterfaceC1186e interfaceC1186e = (InterfaceC1186e) j10;
            lVar.add(interfaceC1186e.m());
            interfaceC1186e.A1();
            return lVar;
        }
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m(3);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(((dk.AbstractC3003C) ((ak.InterfaceC1160D) r0)).f42759e, ((dk.AbstractC3003C) ((ak.InterfaceC1160D) r6)).f42759e) != false) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0072 A[RETURN] */
    @Override // Qk.AbstractC0729j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean f(ak.InterfaceC1188g r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ak.InterfaceC1186e
            r1 = 0
            if (r0 == 0) goto L73
            ak.e r0 = r5.j()
            java.lang.String r2 = "first"
            kotlin.jvm.internal.Intrinsics.d(r0, r2)
            zk.f r2 = r0.getName()
            zk.f r3 = r6.getName()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            r3 = 1
            if (r2 != 0) goto L1f
        L1d:
            r6 = r1
            goto L70
        L1f:
            ak.j r0 = r0.j()
            ak.j r6 = r6.j()
        L27:
            if (r0 == 0) goto L51
            if (r6 == 0) goto L51
            boolean r2 = r0 instanceof ak.InterfaceC1206y
            if (r2 == 0) goto L32
            boolean r6 = r6 instanceof ak.InterfaceC1206y
            goto L70
        L32:
            boolean r2 = r6 instanceof ak.InterfaceC1206y
            if (r2 == 0) goto L37
            goto L1d
        L37:
            boolean r2 = r0 instanceof ak.InterfaceC1160D
            if (r2 == 0) goto L53
            boolean r2 = r6 instanceof ak.InterfaceC1160D
            if (r2 == 0) goto L1d
            ak.D r0 = (ak.InterfaceC1160D) r0
            dk.C r0 = (dk.AbstractC3003C) r0
            zk.c r0 = r0.f42759e
            ak.D r6 = (ak.InterfaceC1160D) r6
            dk.C r6 = (dk.AbstractC3003C) r6
            zk.c r6 = r6.f42759e
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 == 0) goto L1d
        L51:
            r6 = r3
            goto L70
        L53:
            boolean r2 = r6 instanceof ak.InterfaceC1160D
            if (r2 == 0) goto L58
            goto L1d
        L58:
            zk.f r2 = r0.getName()
            zk.f r4 = r6.getName()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r2 != 0) goto L67
            goto L1d
        L67:
            ak.j r0 = r0.j()
            ak.j r6 = r6.j()
            goto L27
        L70:
            if (r6 == 0) goto L73
            return r3
        L73:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Qk.AbstractC0721b.f(ak.g):boolean");
    }

    @Override // Qk.Q
    public final Xj.h i() {
        Xj.h e10 = Gk.e.e(j());
        if (e10 != null) {
            return e10;
        }
        m(1);
        throw null;
    }

    @Override // Qk.Q
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public abstract InterfaceC1186e j();
}
