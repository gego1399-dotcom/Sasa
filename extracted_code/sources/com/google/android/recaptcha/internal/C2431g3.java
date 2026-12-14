package com.google.android.recaptcha.internal;

import B.C0133e0;
import B.C0134f;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: com.google.android.recaptcha.internal.g3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2431g3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f32336j = 0;

    /* renamed from: k, reason: collision with root package name */
    public C2584x4 f32337k;

    /* renamed from: l, reason: collision with root package name */
    public int f32338l;
    public final /* synthetic */ C2584x4 m;
    public final /* synthetic */ C2449i3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2431g3(C2449i3 c2449i3, C2584x4 c2584x4, Continuation continuation) {
        super(2, continuation);
        this.n = c2449i3;
        this.m = c2584x4;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f32336j) {
            case 0:
                return new C2431g3(this.n, this.m, continuation);
            default:
                return new C2431g3(this.m, this.n, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f32336j) {
        }
        return ((C2431g3) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r9v6, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C2584x4 c2584x4;
        C2584x4 c2584x42;
        switch (this.f32336j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f32338l;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    P p10 = P.f31897c;
                    C2449i3 c2449i3 = this.n;
                    c2449i3.f32379b = p10;
                    C2584x4 c2584x43 = this.m;
                    this.f32337k = c2584x43;
                    this.f32338l = 1;
                    C2557u4 c2557u4 = new C2557u4(new C0134f(c2449i3, (Continuation) null, 18));
                    if (c2557u4 != coroutine_suspended) {
                        c2584x4 = c2584x43;
                        obj = c2557u4;
                    }
                } else if (i10 != 1) {
                    ResultKt.a(obj);
                    break;
                } else {
                    c2584x4 = this.f32337k;
                    ResultKt.a(obj);
                }
                this.f32337k = null;
                this.f32338l = 2;
                if (((C2557u4) obj).f32679a.invoke(c2584x4, this) == coroutine_suspended) {
                }
                break;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f32338l;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    c2584x42 = this.m;
                    this.f32337k = c2584x42;
                    this.f32338l = 1;
                    C2548t4 c2548t4 = new C2548t4(38, new C0133e0(this.n, null, 15), new Integer(2));
                    if (c2548t4 != coroutine_suspended2) {
                        obj = c2548t4;
                    }
                } else if (i11 != 1) {
                    ResultKt.a(obj);
                    break;
                } else {
                    c2584x42 = this.f32337k;
                    ResultKt.a(obj);
                }
                this.f32337k = null;
                this.f32338l = 2;
                if (c2584x42.a((C2548t4) obj, this) == coroutine_suspended2) {
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2431g3(C2584x4 c2584x4, C2449i3 c2449i3, Continuation continuation) {
        super(2, continuation);
        this.m = c2584x4;
        this.n = c2449i3;
    }
}
