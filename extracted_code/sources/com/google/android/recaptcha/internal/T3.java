package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class T3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f32024j = 1;

    /* renamed from: k, reason: collision with root package name */
    public C2584x4 f32025k;

    /* renamed from: l, reason: collision with root package name */
    public int f32026l;
    public /* synthetic */ Object m;
    public final /* synthetic */ D3 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f32027o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f32028p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ P f32029q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C2566v4 f32030r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T3(long j10, P p10, D3 d32, C2566v4 c2566v4, String str, Continuation continuation) {
        super(2, continuation);
        this.n = d32;
        this.f32027o = j10;
        this.f32028p = str;
        this.f32029q = p10;
        this.f32030r = c2566v4;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f32024j) {
            case 0:
                T3 t32 = new T3(this.n, this.f32025k, this.f32028p, this.f32027o, this.f32029q, this.f32030r, continuation);
                t32.m = obj;
                return t32;
            default:
                T3 t33 = new T3(this.f32027o, this.f32029q, this.n, this.f32030r, this.f32028p, continuation);
                t33.m = obj;
                return t33;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f32024j) {
            case 0:
                return ((T3) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((T3) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v5, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v9, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r8v1, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.T3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T3(D3 d32, C2584x4 c2584x4, String str, long j10, P p10, C2566v4 c2566v4, Continuation continuation) {
        super(2, continuation);
        this.n = d32;
        this.f32025k = c2584x4;
        this.f32028p = str;
        this.f32027o = j10;
        this.f32029q = p10;
        this.f32030r = c2566v4;
    }
}
