package androidx.room;

import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class W extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f22401j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f22402k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d0 f22403l;
    public final /* synthetic */ int[] m;
    public final /* synthetic */ String[] n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(d0 d0Var, int[] iArr, String[] strArr, Continuation continuation) {
        super(2, continuation);
        this.f22403l = d0Var;
        this.m = iArr;
        this.n = strArr;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        W w6 = new W(this.f22403l, this.m, this.n, continuation);
        w6.f22402k = obj;
        return w6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((W) create((InterfaceC3448j) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007e, code lost:
    
        if (r5.a(r6, r10) != r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (dl.J.C((Aj.k) r11, r6, r10) == r0) goto L27;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r10.f22401j
            r2 = 0
            int[] r3 = r10.m
            r4 = 3
            r5 = 2
            r6 = 1
            androidx.room.d0 r7 = r10.f22403l
            if (r1 == 0) goto L34
            if (r1 == r6) goto L2c
            if (r1 == r5) goto L24
            if (r1 == r4) goto L1e
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1e:
            kotlin.ResultKt.a(r11)     // Catch: java.lang.Throwable -> L22
            goto L81
        L22:
            r11 = move-exception
            goto L87
        L24:
            java.lang.Object r1 = r10.f22402k
            gl.j r1 = (gl.InterfaceC3448j) r1
            kotlin.ResultKt.a(r11)
            goto L67
        L2c:
            java.lang.Object r1 = r10.f22402k
            gl.j r1 = (gl.InterfaceC3448j) r1
            kotlin.ResultKt.a(r11)
            goto L54
        L34:
            kotlin.ResultKt.a(r11)
            java.lang.Object r11 = r10.f22402k
            gl.j r11 = (gl.InterfaceC3448j) r11
            androidx.room.s r1 = r7.f22461h
            boolean r1 = r1.a(r3)
            if (r1 == 0) goto L68
            androidx.room.H r1 = r7.f22454a
            r10.f22402k = r11
            r10.f22401j = r6
            r6 = 0
            Aj.k r1 = A2.k.v(r1, r6, r10)
            if (r1 != r0) goto L51
            goto L80
        L51:
            r9 = r1
            r1 = r11
            r11 = r9
        L54:
            Aj.k r11 = (Aj.k) r11
            Mg.k r6 = new Mg.k
            r8 = 3
            r6.<init>(r7, r2, r8)
            r10.f22402k = r1
            r10.f22401j = r5
            java.lang.Object r11 = dl.J.C(r11, r6, r10)
            if (r11 != r0) goto L67
            goto L80
        L67:
            r11 = r1
        L68:
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> L22
            r1.<init>()     // Catch: java.lang.Throwable -> L22
            androidx.room.u r5 = r7.f22462i     // Catch: java.lang.Throwable -> L22
            androidx.room.V r6 = new androidx.room.V     // Catch: java.lang.Throwable -> L22
            java.lang.String[] r8 = r10.n     // Catch: java.lang.Throwable -> L22
            r6.<init>(r1, r11, r8, r3)     // Catch: java.lang.Throwable -> L22
            r10.f22402k = r2     // Catch: java.lang.Throwable -> L22
            r10.f22401j = r4     // Catch: java.lang.Throwable -> L22
            java.lang.Object r11 = r5.a(r6, r10)     // Catch: java.lang.Throwable -> L22
            if (r11 != r0) goto L81
        L80:
            return r0
        L81:
            kotlin.g r11 = new kotlin.g     // Catch: java.lang.Throwable -> L22
            r11.<init>()     // Catch: java.lang.Throwable -> L22
            throw r11     // Catch: java.lang.Throwable -> L22
        L87:
            androidx.room.s r0 = r7.f22461h
            r0.b(r3)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.W.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
