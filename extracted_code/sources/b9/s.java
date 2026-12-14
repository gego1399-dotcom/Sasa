package B9;

import rh.InterfaceC4723b;
import rh.InterfaceC4725d;

/* loaded from: classes3.dex */
public final class s implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1764a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4725d f1765b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4725d f1766c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC4725d f1767d;

    public /* synthetic */ s(Object obj, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2, InterfaceC4725d interfaceC4725d3, int i10) {
        this.f1764a = i10;
        this.f1765b = interfaceC4725d;
        this.f1766c = interfaceC4725d2;
        this.f1767d = interfaceC4725d3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0053, code lost:
    
        if (r5 != null) goto L24;
     */
    @Override // wj.InterfaceC5121a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get() {
        /*
            r7 = this;
            int r0 = r7.f1764a
            rh.d r1 = r7.f1767d
            rh.d r2 = r7.f1766c
            rh.d r3 = r7.f1765b
            switch(r0) {
                case 0: goto L8e;
                default: goto Lb;
            }
        Lb:
            java.lang.Object r0 = r3.get()
            Ig.M r0 = (Ig.M) r0
            java.lang.Object r2 = r2.get()
            Gl.A r2 = (Gl.A) r2
            java.lang.Object r1 = r1.get()
            com.checkout.components.interfaces.Environment r1 = (com.checkout.components.interfaces.Environment) r1
            java.lang.String r3 = "moshi"
            kotlin.jvm.internal.Intrinsics.d(r0, r3)
            java.lang.String r3 = "httpClient"
            kotlin.jvm.internal.Intrinsics.d(r2, r3)
            java.lang.String r3 = "environment"
            kotlin.jvm.internal.Intrinsics.d(r1, r3)
            Em.X r3 = new Em.X
            r4 = 0
            r3.<init>(r4)
            java.lang.Object r4 = t8.AbstractC4864c.f55144a
            com.checkout.components.interfaces.Environment r4 = com.checkout.components.interfaces.Environment.SANDBOX
            if (r1 != r4) goto L56
            java.lang.String r4 = "checkout.api.base.url.override"
            java.lang.String r4 = java.lang.System.getProperty(r4)
            r5 = 0
            if (r4 == 0) goto L53
            boolean r6 = kotlin.text.StringsKt.G1(r4)
            if (r6 != 0) goto L48
            goto L49
        L48:
            r4 = r5
        L49:
            if (r4 == 0) goto L53
            java.lang.CharSequence r4 = kotlin.text.StringsKt.g2(r4)
            java.lang.String r5 = r4.toString()
        L53:
            if (r5 == 0) goto L56
            goto L6f
        L56:
            int[] r4 = t8.AbstractC4863b.f55143a
            int r1 = r1.ordinal()
            r1 = r4[r1]
            r4 = 1
            if (r1 == r4) goto L6d
            r4 = 2
            if (r1 != r4) goto L67
            java.lang.String r5 = "https://devices.api.checkout.com/"
            goto L6f
        L67:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L6d:
            java.lang.String r5 = "https://devices.api.sandbox.checkout.com/"
        L6f:
            r3.e(r5)
            Gm.a r1 = new Gm.a
            r1.<init>(r0)
            r3.a(r1)
            r3.f4418b = r2
            Em.Y r0 = r3.f()
            java.lang.Class<Y7.a> r1 = Y7.a.class
            java.lang.Object r0 = r0.b(r1)
            java.lang.String r1 = "create(...)"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            Y7.a r0 = (Y7.a) r0
            return r0
        L8e:
            java.lang.Object r0 = r3.get()
            com.checkout.components.interfaces.data.PrimitiveStateFlowRepository r0 = (com.checkout.components.interfaces.data.PrimitiveStateFlowRepository) r0
            java.lang.Object r2 = r2.get()
            com.checkout.components.interfaces.data.PrimitiveStateFlowRepository r2 = (com.checkout.components.interfaces.data.PrimitiveStateFlowRepository) r2
            java.lang.Object r1 = r1.get()
            p9.a r1 = (p9.C4567a) r1
            java.lang.String r3 = "walletRepository"
            kotlin.jvm.internal.Intrinsics.d(r0, r3)
            java.lang.String r3 = "jwtTokenRepository"
            kotlin.jvm.internal.Intrinsics.d(r2, r3)
            java.lang.String r3 = "cvvComponents"
            kotlin.jvm.internal.Intrinsics.d(r1, r3)
            O9.e r3 = new O9.e
            r3.<init>(r0, r2, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: B9.s.get():java.lang.Object");
    }
}
