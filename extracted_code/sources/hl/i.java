package hl;

import dl.G;
import gl.InterfaceC3448j;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class i implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f46451a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f46452b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f46453c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3448j f46454d;

    public i(Ref.ObjectRef objectRef, G g8, k kVar, InterfaceC3448j interfaceC3448j) {
        this.f46451a = objectRef;
        this.f46452b = g8;
        this.f46453c = kVar;
        this.f46454d = interfaceC3448j;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // gl.InterfaceC3448j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof hl.h
            if (r0 == 0) goto L13
            r0 = r12
            hl.h r0 = (hl.h) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            hl.h r0 = new hl.h
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f46450l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r11 = r0.f46449k
            hl.i r0 = r0.f46448j
            kotlin.ResultKt.a(r12)
            goto L55
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L35:
            kotlin.ResultKt.a(r12)
            kotlin.jvm.internal.Ref$ObjectRef r12 = r10.f46451a
            java.lang.Object r12 = r12.f50892a
            dl.p0 r12 = (dl.InterfaceC3061p0) r12
            if (r12 == 0) goto L57
            hl.m r2 = new hl.m
            r2.<init>()
            r12.b(r2)
            r0.f46448j = r10
            r0.f46449k = r11
            r0.n = r3
            java.lang.Object r12 = r12.p(r0)
            if (r12 != r1) goto L57
            return r1
        L55:
            r7 = r11
            goto L59
        L57:
            r0 = r10
            goto L55
        L59:
            kotlin.jvm.internal.Ref$ObjectRef r11 = r0.f46451a
            dl.G r12 = r0.f46452b
            dl.H r1 = dl.H.f42935d
            com.google.android.recaptcha.internal.v3 r4 = new com.google.android.recaptcha.internal.v3
            hl.k r5 = r0.f46453c
            gl.j r6 = r0.f46454d
            r9 = 11
            r8 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            dl.E0 r12 = dl.J.x(r12, r8, r1, r4, r3)
            r11.f50892a = r12
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: hl.i.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
