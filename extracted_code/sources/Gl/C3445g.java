package gl;

import kotlin.jvm.internal.Ref;

/* renamed from: gl.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3445g implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f45610a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3448j f45611b;

    public C3445g(C3446h c3446h, Ref.ObjectRef objectRef, InterfaceC3448j interfaceC3448j) {
        this.f45610a = objectRef;
        this.f45611b = interfaceC3448j;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // gl.InterfaceC3448j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof gl.C3444f
            if (r0 == 0) goto L13
            r0 = r7
            gl.f r0 = (gl.C3444f) r0
            int r1 = r0.f45608l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45608l = r1
            goto L18
        L13:
            gl.f r0 = new gl.f
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f45606j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f45608l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r7)
            goto L53
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.a(r7)
            kotlin.jvm.internal.Ref$ObjectRef r7 = r5.f45610a
            java.lang.Object r2 = r7.f50892a
            Od.w r4 = hl.AbstractC3613c.f46441b
            if (r2 == r4) goto L46
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
            if (r2 != 0) goto L43
            goto L46
        L43:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L46:
            r7.f50892a = r6
            r0.f45608l = r3
            gl.j r7 = r5.f45611b
            java.lang.Object r6 = r7.emit(r6, r0)
            if (r6 != r1) goto L53
            return r1
        L53:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.C3445g.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
