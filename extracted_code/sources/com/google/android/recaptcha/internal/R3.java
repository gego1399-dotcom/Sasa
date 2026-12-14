package com.google.android.recaptcha.internal;

import fd.C3301c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class R3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f31941j;

    /* renamed from: k, reason: collision with root package name */
    public int f31942k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f31943l;
    public final /* synthetic */ S3 m;
    public final /* synthetic */ long n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C3301c f31944o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ R3(S3 s32, long j10, C3301c c3301c, Continuation continuation, int i10) {
        super(2, continuation);
        this.f31941j = i10;
        this.m = s32;
        this.n = j10;
        this.f31944o = c3301c;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f31941j) {
            case 0:
                R3 r32 = new R3(this.m, this.n, this.f31944o, continuation, 0);
                r32.f31943l = obj;
                return r32;
            default:
                R3 r33 = new R3(this.m, this.n, this.f31944o, continuation, 1);
                r33.f31943l = obj;
                return r33;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f31941j) {
            case 0:
                return ((R3) create((C2566v4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((R3) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0069, code lost:
    
        if (r12 != r0) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0087 A[Catch: Exception -> 0x0019, y3 -> 0x001d, TryCatch #2 {y3 -> 0x001d, Exception -> 0x0019, blocks: (B:7:0x0015, B:8:0x007d, B:13:0x0087, B:14:0x008e, B:16:0x0025, B:17:0x006b, B:21:0x0031, B:23:0x003f, B:26:0x0050, B:28:0x0059, B:30:0x0090), top: B:4:0x0011 }] */
    /* JADX WARN: Type inference failed for: r12v13, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.R3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
