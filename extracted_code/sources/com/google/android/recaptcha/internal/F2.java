package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class F2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public dl.M f31648j;

    /* renamed from: k, reason: collision with root package name */
    public C2504o4 f31649k;

    /* renamed from: l, reason: collision with root package name */
    public int f31650l;
    public /* synthetic */ Object m;
    public final /* synthetic */ L6 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f31651o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f31652p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C2501o1 f31653q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ long f31654r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2(L6 l62, String str, String str2, C2501o1 c2501o1, long j10, Continuation continuation) {
        super(2, continuation);
        this.n = l62;
        this.f31651o = str;
        this.f31652p = str2;
        this.f31653q = c2501o1;
        this.f31654r = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        F2 f22 = new F2(this.n, this.f31651o, this.f31652p, this.f31653q, this.f31654r, continuation);
        f22.m = obj;
        return f22;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((F2) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a8, code lost:
    
        if (r1 != r10) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0090, code lost:
    
        if (r2 != r10) goto L14;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.F2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
