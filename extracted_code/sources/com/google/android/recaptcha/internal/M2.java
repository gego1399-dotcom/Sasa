package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class M2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f31843j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O2 f31844k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2501o1 f31845l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M2(O2 o22, C2501o1 c2501o1, String str, Continuation continuation) {
        super(2, continuation);
        this.f31844k = o22;
        this.f31845l = c2501o1;
        this.m = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new M2(this.f31844k, this.f31845l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((M2) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x002d, code lost:
    
        if (r11 != r1) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00bd  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.M2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
