package gl;

import fl.EnumC3320a;
import kotlin.jvm.functions.Function2;

/* renamed from: gl.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3441c extends C3443e {

    /* renamed from: e, reason: collision with root package name */
    public final Cj.i f45595e;

    /* JADX WARN: Multi-variable type inference failed */
    public C3441c(Function2 function2, Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        super(function2, kVar, i10, enumC3320a);
        this.f45595e = (Cj.i) function2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // gl.C3443e, hl.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(fl.w r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof gl.C3440b
            if (r0 == 0) goto L13
            r0 = r6
            gl.b r0 = (gl.C3440b) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L1a
        L13:
            gl.b r0 = new gl.b
            Cj.c r6 = (Cj.c) r6
            r0.<init>(r4, r6)
        L1a:
            java.lang.Object r6 = r0.f45591k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            fl.w r5 = r0.f45590j
            kotlin.ResultKt.a(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r6)
            r0.f45590j = r5
            r0.m = r3
            java.lang.Object r6 = super.d(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            fl.v r5 = (fl.v) r5
            fl.i r5 = r5.f44847d
            boolean r5 = r5.z()
            if (r5 == 0) goto L50
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L50:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.C3441c.d(fl.w, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // gl.C3443e, hl.e
    public final hl.e e(Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        return new C3441c(this.f45595e, kVar, i10, enumC3320a);
    }
}
