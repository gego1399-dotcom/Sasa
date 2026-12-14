package com.google.android.recaptcha.internal;

import dl.C3067t;
import fd.C3301c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class A2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f31513j;

    /* renamed from: k, reason: collision with root package name */
    public int f31514k;

    /* renamed from: l, reason: collision with root package name */
    public Object f31515l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f31516o;

    /* renamed from: p, reason: collision with root package name */
    public Object f31517p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A2(long j10, C2501o1 c2501o1, B2 b22, String str, Continuation continuation) {
        super(2, continuation);
        this.f31513j = 0;
        this.f31516o = j10;
        this.f31517p = b22;
        this.m = str;
        this.n = c2501o1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f31513j) {
            case 0:
                B2 b22 = (B2) this.f31517p;
                String str = (String) this.m;
                A2 a2 = new A2(this.f31516o, (C2501o1) this.n, b22, str, continuation);
                a2.f31515l = obj;
                return a2;
            case 1:
                A2 a22 = new A2((D2) this.f31517p, (String) this.m, (C2501o1) this.n, this.f31516o, continuation, 1);
                a22.f31515l = obj;
                return a22;
            case 2:
                A2 a23 = new A2((D2) this.f31517p, (C2584x4) this.m, this.f31516o, (C2554u1) this.n, continuation, 2);
                a23.f31515l = obj;
                return a23;
            case 3:
                A2 a24 = new A2((C2446i0) this.f31517p, (String) this.m, (C2501o1) this.n, this.f31516o, continuation, 3);
                a24.f31515l = obj;
                return a24;
            case 4:
                A2 a25 = new A2((C2504o4) this.f31517p, (L6) this.m, this.f31516o, (C2554u1) this.n, continuation, 4);
                a25.f31515l = obj;
                return a25;
            case 5:
                return new A2((C2584x4) this.f31517p, (B9.q) this.m, (C2554u1) this.n, this.f31516o, continuation, 5);
            case 6:
                A2 a26 = new A2((D3) this.f31517p, (String) this.m, this.f31516o, (P) this.n, continuation, 6);
                a26.f31515l = obj;
                return a26;
            case 7:
                A2 a27 = new A2((C2378a4) this.m, this.f31516o, (C3067t) this.n, continuation);
                a27.f31515l = obj;
                return a27;
            case 8:
                A2 a28 = new A2((C2387b4) this.f31517p, (String) this.m, (C3301c) this.n, this.f31516o, continuation, 8);
                a28.f31515l = obj;
                return a28;
            default:
                A2 a29 = new A2((L6) this.m, (C2448i2) this.n, this.f31516o, continuation);
                a29.f31515l = obj;
                return a29;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f31513j) {
            case 0:
                return ((A2) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((A2) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((A2) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((A2) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((A2) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((A2) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((A2) create((C2566v4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((A2) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((A2) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((A2) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x0309, code lost:
    
        if (r15 != r0) goto L135;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v100, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r15v107, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r15v37, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r15v50, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r15v65, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r15v84, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 1140
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.A2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A2(C2378a4 c2378a4, long j10, C3067t c3067t, Continuation continuation) {
        super(2, continuation);
        this.f31513j = 7;
        this.m = c2378a4;
        this.f31516o = j10;
        this.n = c3067t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A2(L6 l62, C2448i2 c2448i2, long j10, Continuation continuation) {
        super(2, continuation);
        this.f31513j = 9;
        this.m = l62;
        this.n = c2448i2;
        this.f31516o = j10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A2(Object obj, Object obj2, long j10, Object obj3, Continuation continuation, int i10) {
        super(2, continuation);
        this.f31513j = i10;
        this.f31517p = obj;
        this.m = obj2;
        this.f31516o = j10;
        this.n = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A2(Object obj, Object obj2, Object obj3, long j10, Continuation continuation, int i10) {
        super(2, continuation);
        this.f31513j = i10;
        this.f31517p = obj;
        this.m = obj2;
        this.n = obj3;
        this.f31516o = j10;
    }
}
