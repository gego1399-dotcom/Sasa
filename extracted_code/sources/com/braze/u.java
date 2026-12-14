package com.braze;

import dl.G;
import dl.J;
import dl.N;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class u extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f25461a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f25462b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25463c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f25464d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f25465e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Braze f25466f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function2 f25467g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function0 f25468h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(boolean z5, Object obj, boolean z6, boolean z10, Braze braze, Function2 function2, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f25462b = z5;
        this.f25463c = obj;
        this.f25464d = z6;
        this.f25465e = z10;
        this.f25466f = braze;
        this.f25467g = function2;
        this.f25468h = function0;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f25462b, this.f25463c, this.f25464d, this.f25465e, this.f25466f, this.f25467g, this.f25468h, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f25461a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        N e10 = J.e(com.braze.coroutine.f.f24376a, null, new t(this.f25462b, this.f25463c, this.f25464d, this.f25465e, this.f25466f, this.f25467g, this.f25468h, null), 3);
        this.f25461a = 1;
        Object g8 = e10.g(this);
        return g8 == coroutine_suspended ? coroutine_suspended : g8;
    }
}
