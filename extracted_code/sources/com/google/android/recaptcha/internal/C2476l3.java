package com.google.android.recaptcha.internal;

import java.util.List;
import java.util.Optional;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.android.recaptcha.internal.l3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2476l3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f32483j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f32484k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2538s3 f32485l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2476l3(C2538s3 c2538s3, String str, Continuation continuation) {
        super(2, continuation);
        this.f32485l = c2538s3;
        this.m = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C2476l3 c2476l3 = new C2476l3(this.f32485l, this.m, continuation);
        c2476l3.f32484k = obj;
        return c2476l3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C2476l3) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C2504o4 c2504o4;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f32483j;
        String str = this.m;
        C2538s3 c2538s3 = this.f32485l;
        try {
            if (i10 != 0) {
                c2504o4 = (C2504o4) this.f32484k;
                ResultKt.a(obj);
            } else {
                ResultKt.a(obj);
                C2504o4 c2504o42 = (C2504o4) this.f32484k;
                c2538s3.f32633e.put(new Integer(212), str);
                List list = c2538s3.f32634f;
                if (list == null) {
                    list = null;
                }
                dl.N k10 = c2538s3.k(new Long(((Number) list.get(1)).longValue()), Optional.empty());
                this.f32484k = c2504o42;
                this.f32483j = 1;
                Object g8 = k10.g(this);
                if (g8 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c2504o4 = c2504o42;
                obj = g8;
            }
            Object value = ((Result) obj).getValue();
            ResultKt.a(value);
            Intrinsics.b(value, "null cannot be cast to non-null type kotlin.ByteArray");
            byte[] bArr = (byte[]) value;
            X1 x10 = X1.x(E.J(0, bArr.length, bArr));
            C2538s3.j(c2538s3, c2504o4.f32567a);
            return Result.m65boximpl(Result.m66constructorimpl(C2538s3.f(str, x10)));
        } catch (Exception e10) {
            C2592y3 c2592y3 = e10 instanceof C2592y3 ? (C2592y3) e10 : null;
            if (c2592y3 == null) {
                throw new C2592y3(C2583x3.f32727B0, C2583x3.f32776j0, e10.getMessage(), 8);
            }
            throw c2592y3;
        }
    }
}
