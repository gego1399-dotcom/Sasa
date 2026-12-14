package Mk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class k extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10393c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i10) {
        super(i10);
        this.f10393c = 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0049, code lost:
    
        if (Zj.d.f19345j.containsKey(Ck.f.g((ak.InterfaceC1186e) r4)) != false) goto L14;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.f10393c
            java.lang.String r1 = "it"
            r2 = 0
            switch(r0) {
                case 0: goto L81;
                case 1: goto L52;
                case 2: goto L29;
                case 3: goto L23;
                default: goto L8;
            }
        L8:
            rk.p r4 = (rk.C4744p) r4
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.Intrinsics.d(r4, r0)
            java.lang.String r0 = "Spliterator"
            java.lang.String r1 = "java/util/"
            java.lang.String r0 = r1.concat(r0)
            rk.d r1 = rk.AbstractC4738j.f54664b
            rk.d[] r1 = new rk.C4732d[]{r1, r1}
            r4.c(r0, r1)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L23:
            Rk.f r4 = (Rk.f) r4
            r4.getClass()
            return r2
        L29:
            ak.c r4 = (ak.InterfaceC1184c) r4
            int r0 = r4.l()
            r1 = 1
            if (r0 != r1) goto L4c
            ak.j r4 = r4.j()
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.Intrinsics.b(r4, r0)
            ak.e r4 = (ak.InterfaceC1186e) r4
            java.lang.String r0 = Zj.d.f19336a
            zk.e r4 = Ck.f.g(r4)
            java.util.HashMap r0 = Zj.d.f19345j
            boolean r4 = r0.containsKey(r4)
            if (r4 == 0) goto L4c
            goto L4d
        L4c:
            r1 = 0
        L4d:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            return r4
        L52:
            Qk.Q r4 = (Qk.Q) r4
            kotlin.jvm.internal.Intrinsics.d(r4, r1)
            boolean r0 = r4 instanceof Qk.AbstractC0729j
            if (r0 == 0) goto L5e
            r2 = r4
            Qk.j r2 = (Qk.AbstractC0729j) r2
        L5e:
            if (r2 == 0) goto L75
            Pk.d r4 = r2.f13041b
            java.lang.Object r4 = r4.invoke()
            Qk.g r4 = (Qk.C0726g) r4
            java.util.Collection r4 = r4.f13035a
            java.util.Collection r0 = r2.c()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r4 = kotlin.collections.CollectionsKt.h0(r4, r0)
            goto L7e
        L75:
            java.util.Collection r4 = r4.k()
            java.lang.String r0 = "supertypes"
            kotlin.jvm.internal.Intrinsics.c(r4, r0)
        L7e:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            return r4
        L81:
            zk.b r4 = (zk.C5431b) r4
            kotlin.jvm.internal.Intrinsics.d(r4, r1)
            ak.O r4 = ak.InterfaceC1170N.f20014i0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Mk.k.invoke(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i10, Object obj) {
        super(1);
        this.f10393c = i10;
    }
}
