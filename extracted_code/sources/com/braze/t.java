package com.braze;

import Aj.l;
import dl.G;
import dl.J;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class t extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f25352a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25353b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f25354c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f25355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Braze f25356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function2 f25357f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f25358g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(boolean z5, Object obj, boolean z6, boolean z10, Braze braze, Function2 function2, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f25352a = z5;
        this.f25353b = obj;
        this.f25354c = z6;
        this.f25355d = z10;
        this.f25356e = braze;
        this.f25357f = function2;
        this.f25358g = function0;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f25352a, this.f25353b, this.f25354c, this.f25355d, this.f25356e, this.f25357f, this.f25358g, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        if (this.f25352a && Braze.INSTANCE.isDisabled()) {
            return this.f25353b;
        }
        if (this.f25354c && Braze.INSTANCE.isDelayedInitializationEnabled()) {
            return this.f25353b;
        }
        return J.y(l.f841a, new s(this.f25355d, this.f25356e, this.f25353b, this.f25357f, this.f25358g, null));
    }
}
