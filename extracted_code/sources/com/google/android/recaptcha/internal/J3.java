package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class J3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Object f31787j;

    /* renamed from: k, reason: collision with root package name */
    public C2584x4 f31788k;

    /* renamed from: l, reason: collision with root package name */
    public double f31789l;
    public double m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f31790o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f31791p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B9.q f31792q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f31793r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C2554u1 f31794s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f31795t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J3(long j10, B9.q qVar, String str, C2554u1 c2554u1, String str2, Continuation continuation) {
        super(2, continuation);
        this.f31791p = j10;
        this.f31792q = qVar;
        this.f31793r = str;
        this.f31794s = c2554u1;
        this.f31795t = str2;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        J3 j32 = new J3(this.f31791p, this.f31792q, this.f31793r, this.f31794s, this.f31795t, continuation);
        j32.f31790o = obj;
        return j32;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((J3) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0193 A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v7, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v10, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.J3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
