package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* renamed from: com.google.android.recaptcha.internal.d3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2404d3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public long f32249j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f32250k;

    /* renamed from: l, reason: collision with root package name */
    public int f32251l;
    public final /* synthetic */ C2449i3 m;
    public final /* synthetic */ Ref.ObjectRef n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2404d3(C2449i3 c2449i3, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.m = c2449i3;
        this.n = objectRef;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C2404d3(this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C2404d3) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0079, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0074, code lost:
    
        if (dl.J.l(r5, r8) != r0) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        if (r9 != r0) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028 A[Catch: Exception -> 0x001e, TRY_ENTER, TryCatch #0 {Exception -> 0x001e, blocks: (B:8:0x0028, B:10:0x0032, B:13:0x003a, B:42:0x001a), top: B:41:0x001a }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0041 -> B:7:0x0026). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0074 -> B:5:0x0015). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r8.f32251l
            com.google.android.recaptcha.internal.i3 r2 = r8.m
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L20
            if (r1 == r4) goto L18
            boolean r1 = r8.f32250k
            long r5 = r8.f32249j
            kotlin.ResultKt.a(r9)
        L15:
            r9 = r1
            goto L77
        L18:
            long r5 = r8.f32249j
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Exception -> L1e
            goto L32
        L1e:
            r9 = move-exception
            goto L43
        L20:
            kotlin.ResultKt.a(r9)
            r5 = 1000(0x3e8, double:4.94E-321)
            r9 = r4
        L26:
            if (r9 == 0) goto L7b
            r8.f32249j = r5     // Catch: java.lang.Exception -> L1e
            r8.f32251l = r4     // Catch: java.lang.Exception -> L1e
            java.lang.Object r9 = com.google.android.recaptcha.internal.C2449i3.a(r2, r8)     // Catch: java.lang.Exception -> L1e
            if (r9 == r0) goto L79
        L32:
            Zc.u r9 = (Zc.u) r9     // Catch: java.lang.Exception -> L1e
            dl.t r1 = r2.f32383f     // Catch: java.lang.Exception -> L1e
            if (r1 == 0) goto L39
            goto L3a
        L39:
            r1 = 0
        L3a:
            r1.U(r9)     // Catch: java.lang.Exception -> L1e
            com.google.android.recaptcha.internal.P r9 = com.google.android.recaptcha.internal.P.f31899e     // Catch: java.lang.Exception -> L1e
            r2.f32379b = r9     // Catch: java.lang.Exception -> L1e
            r9 = r3
            goto L26
        L43:
            kotlin.jvm.internal.Ref$ObjectRef r1 = r8.n
            r1.f50892a = r9
            boolean r1 = r9 instanceof Zc.b
            if (r1 == 0) goto L64
            r1 = r9
            Zc.b r1 = (Zc.b) r1
            com.google.android.gms.common.api.Status r1 = r1.f5104a
            int r1 = r1.f28743a
            r7 = -100
            if (r1 == r7) goto L66
            r7 = -18
            if (r1 == r7) goto L66
            r7 = -12
            if (r1 == r7) goto L66
            r7 = -8
            if (r1 == r7) goto L66
            r7 = -3
            if (r1 == r7) goto L66
        L64:
            r1 = r3
            goto L67
        L66:
            r1 = r4
        L67:
            if (r1 == 0) goto L7a
            r8.f32249j = r5
            r8.f32250k = r4
            r9 = 2
            r8.f32251l = r9
            java.lang.Object r9 = dl.J.l(r5, r8)
            if (r9 == r0) goto L79
            goto L15
        L77:
            long r5 = r5 + r5
            goto L26
        L79:
            return r0
        L7a:
            throw r9
        L7b:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2404d3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
