package gl;

import kotlin.jvm.functions.Function2;

/* renamed from: gl.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3460v implements InterfaceC3447i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45665a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3447i f45666b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Cj.i f45667c;

    /* JADX WARN: Multi-variable type inference failed */
    public C3460v(InterfaceC3447i interfaceC3447i, Kj.n nVar) {
        this.f45665a = 0;
        this.f45666b = interfaceC3447i;
        this.f45667c = (Cj.i) nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Type inference failed for: r1v5, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v3, types: [Cj.i, Kj.n] */
    /* JADX WARN: Type inference failed for: r2v6, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // gl.InterfaceC3447i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(gl.InterfaceC3448j r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            int r0 = r5.f45665a
            switch(r0) {
                case 0: goto L38;
                case 1: goto L1c;
                default: goto L5;
            }
        L5:
            S4.k r0 = new S4.k
            Cj.i r1 = r5.f45667c
            r0.<init>(r6, r1)
            gl.i r6 = r5.f45666b
            java.lang.Object r6 = r6.collect(r0, r7)
            java.lang.Object r7 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r6 != r7) goto L19
            goto L1b
        L19:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L1b:
            return r6
        L1c:
            kotlin.jvm.internal.s r0 = new kotlin.jvm.internal.s
            r0.<init>()
            gl.B r1 = new gl.B
            Cj.i r2 = r5.f45667c
            r1.<init>(r0, r6, r2)
            gl.i r6 = r5.f45666b
            java.lang.Object r6 = r6.collect(r1, r7)
            java.lang.Object r7 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r6 != r7) goto L35
            goto L37
        L35:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L37:
            return r6
        L38:
            boolean r0 = r7 instanceof gl.C3459u
            if (r0 == 0) goto L4b
            r0 = r7
            gl.u r0 = (gl.C3459u) r0
            int r1 = r0.f45663k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L4b
            int r1 = r1 - r2
            r0.f45663k = r1
            goto L50
        L4b:
            gl.u r0 = new gl.u
            r0.<init>(r5, r7)
        L50:
            java.lang.Object r7 = r0.f45662j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f45663k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L74
            if (r2 == r4) goto L6c
            if (r2 != r3) goto L64
            kotlin.ResultKt.a(r7)
            goto L9b
        L64:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L6c:
            gl.j r6 = r0.n
            gl.v r2 = r0.m
            kotlin.ResultKt.a(r7)
            goto L87
        L74:
            kotlin.ResultKt.a(r7)
            r0.m = r5
            r0.n = r6
            r0.f45663k = r4
            gl.i r7 = r5.f45666b
            java.lang.Object r7 = gl.a0.h(r7, r6, r0)
            if (r7 != r1) goto L86
            goto L9d
        L86:
            r2 = r5
        L87:
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            if (r7 == 0) goto L9b
            Cj.i r2 = r2.f45667c
            r4 = 0
            r0.m = r4
            r0.n = r4
            r0.f45663k = r3
            java.lang.Object r6 = r2.invoke(r6, r7, r0)
            if (r6 != r1) goto L9b
            goto L9d
        L9b:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L9d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.C3460v.collect(gl.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3460v(InterfaceC3447i interfaceC3447i, Function2 function2, int i10) {
        this.f45665a = i10;
        switch (i10) {
            case 2:
                this.f45666b = interfaceC3447i;
                this.f45667c = (Cj.i) function2;
                break;
            default:
                this.f45666b = interfaceC3447i;
                this.f45667c = (Cj.i) function2;
                break;
        }
    }
}
