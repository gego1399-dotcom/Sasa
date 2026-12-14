package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class K3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public C2584x4 f31806j;

    /* renamed from: k, reason: collision with root package name */
    public int f31807k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f31808l;
    public final /* synthetic */ B9.q m;
    public final /* synthetic */ long n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f31809o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K3(B9.q qVar, long j10, long j11, Continuation continuation) {
        super(2, continuation);
        this.m = qVar;
        this.n = j10;
        this.f31809o = j11;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        K3 k32 = new K3(this.m, this.n, this.f31809o, continuation);
        k32.f31808l = obj;
        return k32;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((K3) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
    
        if (r2 != r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bf  */
    /* JADX WARN: Type inference failed for: r2v15, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r7v1, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.K3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
