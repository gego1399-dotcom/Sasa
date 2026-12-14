package Ki;

import Fi.C0382g;
import gl.InterfaceC3448j;
import java.nio.charset.Charset;

/* loaded from: classes4.dex */
public final class e implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3448j f9251a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0382g f9252b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Charset f9253c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Qi.a f9254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9255e;

    public e(InterfaceC3448j interfaceC3448j, C0382g c0382g, Charset charset, Qi.a aVar, Object obj) {
        this.f9251a = interfaceC3448j;
        this.f9252b = c0382g;
        this.f9253c = charset;
        this.f9254d = aVar;
        this.f9255e = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0094, code lost:
    
        if (r13.emit(r14, r0) != r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0096, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0089, code lost:
    
        if (r14 != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // gl.InterfaceC3448j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof Ki.d
            if (r0 == 0) goto L13
            r0 = r14
            Ki.d r0 = (Ki.d) r0
            int r1 = r0.f9249k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9249k = r1
            goto L18
        L13:
            Ki.d r0 = new Ki.d
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f9248j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f9249k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            kotlin.ResultKt.a(r14)
            goto L97
        L2d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L35:
            gl.j r13 = r0.f9250l
            kotlin.ResultKt.a(r14)
            goto L8c
        L3b:
            kotlin.ResultKt.a(r14)
            r6 = r13
            Li.i r6 = (Li.i) r6
            gl.j r13 = r12.f9251a
            r0.f9250l = r13
            r0.f9249k = r5
            r6.getClass()
            java.nio.charset.Charset r14 = kotlin.text.a.f50919a
            java.nio.charset.Charset r9 = r12.f9253c
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r14)
            if (r14 == 0) goto L88
            Qi.a r14 = r12.f9254d
            Rj.d r2 = r14.f12948a
            java.lang.Class<gl.i> r5 = gl.InterfaceC3447i.class
            kotlin.jvm.internal.x r7 = kotlin.jvm.internal.w.f50902a
            Rj.d r5 = r7.b(r5)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            if (r2 != 0) goto L67
            goto L88
        L67:
            Qi.a r14 = Ol.d.k(r14)
            xl.d r2 = r6.f9879a
            nc.u r2 = r2.f57787b
            kotlinx.serialization.KSerializer r8 = com.google.android.gms.internal.auth.AbstractC2093y.G(r2, r14)
            Ii.a r14 = new Ii.a
            B.b0 r5 = new B.b0
            r10 = 0
            r11 = 3
            java.lang.Object r7 = r12.f9255e
            r5.<init>(r6, r7, r8, r9, r10, r11)
            Fi.g r2 = r12.f9252b
            Fi.g r2 = im.c.M(r2, r9)
            r14.<init>(r5, r2)
            goto L89
        L88:
            r14 = r3
        L89:
            if (r14 != r1) goto L8c
            goto L96
        L8c:
            r0.f9250l = r3
            r0.f9249k = r4
            java.lang.Object r13 = r13.emit(r14, r0)
            if (r13 != r1) goto L97
        L96:
            return r1
        L97:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: Ki.e.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
