package com.braze.storage;

import f2.C3255e;
import gl.InterfaceC3448j;

/* loaded from: classes.dex */
public final class e0 implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3448j f25164a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3255e f25165b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25166c;

    public e0(InterfaceC3448j interfaceC3448j, C3255e c3255e, Object obj) {
        this.f25164a = interfaceC3448j;
        this.f25165b = c3255e;
        this.f25166c = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // gl.InterfaceC3448j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.braze.storage.d0
            if (r0 == 0) goto L13
            r0 = r6
            com.braze.storage.d0 r0 = (com.braze.storage.d0) r0
            int r1 = r0.f25154b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25154b = r1
            goto L18
        L13:
            com.braze.storage.d0 r0 = new com.braze.storage.d0
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f25153a
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f25154b
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r6)
            goto L4b
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.a(r6)
            gl.j r6 = r4.f25164a
            f2.g r5 = (f2.AbstractC3257g) r5
            f2.e r2 = r4.f25165b
            java.lang.Object r5 = r5.b(r2)
            if (r5 != 0) goto L42
            java.lang.Object r5 = r4.f25166c
        L42:
            r0.f25154b = r3
            java.lang.Object r5 = r6.emit(r5, r0)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.storage.e0.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
