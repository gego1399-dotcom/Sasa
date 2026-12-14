package gl;

import kotlin.jvm.internal.Ref;

/* renamed from: gl.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3463y implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3448j f45674a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f45675b;

    public C3463y(InterfaceC3448j interfaceC3448j, Ref.ObjectRef objectRef) {
        this.f45674a = interfaceC3448j;
        this.f45675b = objectRef;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // gl.InterfaceC3448j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof gl.C3462x
            if (r0 == 0) goto L13
            r0 = r6
            gl.x r0 = (gl.C3462x) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            gl.x r0 = new gl.x
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f45672k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            gl.y r5 = r0.f45671j
            kotlin.ResultKt.a(r6)     // Catch: java.lang.Throwable -> L2b
            goto L45
        L2b:
            r6 = move-exception
            goto L4a
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r6)
            gl.j r6 = r4.f45674a     // Catch: java.lang.Throwable -> L48
            r0.f45671j = r4     // Catch: java.lang.Throwable -> L48
            r0.m = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r5 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r5 != r1) goto L45
            return r1
        L45:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L48:
            r6 = move-exception
            r5 = r4
        L4a:
            kotlin.jvm.internal.Ref$ObjectRef r5 = r5.f45675b
            r5.f50892a = r6
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.C3463y.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
