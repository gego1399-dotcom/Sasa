package com.google.android.recaptcha.internal;

import java.util.Optional;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: com.google.android.recaptcha.internal.p3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2512p3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Long f32584j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2538s3 f32585k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Optional f32586l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2512p3(Long l10, C2538s3 c2538s3, Optional optional, Continuation continuation) {
        super(2, continuation);
        this.f32584j = l10;
        this.f32585k = c2538s3;
        this.f32586l = optional;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C2512p3(this.f32584j, this.f32585k, this.f32586l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C2512p3) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object m66constructorimpl;
        Long l10;
        Dc.c cVar;
        Optional optional;
        C2538s3 c2538s3;
        Object k10;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        try {
            l10 = this.f32584j;
            cVar = null;
            optional = this.f32586l;
            c2538s3 = this.f32585k;
        } catch (Exception e10) {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(e10));
        }
        if (l10 != null) {
            long longValue = l10.longValue();
            Dc.c cVar2 = c2538s3.f32632d;
            if (cVar2 == null) {
                cVar2 = null;
            }
            k10 = cVar2.l(longValue, optional);
            if (k10 == null) {
            }
            m66constructorimpl = Result.m66constructorimpl(k10);
            return Result.m65boximpl(m66constructorimpl);
        }
        Dc.c cVar3 = c2538s3.f32632d;
        if (cVar3 != null) {
            cVar = cVar3;
        }
        k10 = cVar.k(optional);
        m66constructorimpl = Result.m66constructorimpl(k10);
        return Result.m65boximpl(m66constructorimpl);
    }
}
