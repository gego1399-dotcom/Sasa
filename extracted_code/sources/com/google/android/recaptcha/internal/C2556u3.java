package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: com.google.android.recaptcha.internal.u3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2556u3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f32676j;

    /* renamed from: k, reason: collision with root package name */
    public int f32677k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f32678l;
    public final /* synthetic */ C2574w3 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2556u3(C2574w3 c2574w3, Continuation continuation, int i10) {
        super(2, continuation);
        this.f32676j = i10;
        this.m = c2574w3;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f32676j) {
            case 0:
                C2556u3 c2556u3 = new C2556u3(this.m, continuation, 0);
                c2556u3.f32678l = obj;
                return c2556u3;
            default:
                C2556u3 c2556u32 = new C2556u3(this.m, continuation, 1);
                c2556u32.f32678l = obj;
                return c2556u32;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f32676j) {
            case 0:
                return ((C2556u3) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((C2556u3) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v7, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2556u3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
