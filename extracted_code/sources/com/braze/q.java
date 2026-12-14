package com.braze;

import Aj.l;
import dl.G;
import dl.J;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class q extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f24977a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f24978b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24979c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Braze f24980d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f24981e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f24982f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(boolean z5, boolean z6, boolean z10, Braze braze, Function0 function0, Function0 function02, Continuation continuation) {
        super(2, continuation);
        this.f24977a = z5;
        this.f24978b = z6;
        this.f24979c = z10;
        this.f24980d = braze;
        this.f24981e = function0;
        this.f24982f = function02;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f24977a, this.f24978b, this.f24979c, this.f24980d, this.f24981e, this.f24982f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((q) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        J.y(l.f841a, new p(this.f24977a, this.f24978b, this.f24979c, this.f24980d, this.f24981e, this.f24982f, null));
        return Unit.INSTANCE;
    }
}
