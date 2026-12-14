package com.google.android.recaptcha.internal;

import D.C0231d;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class G2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f31675j;

    /* renamed from: k, reason: collision with root package name */
    public C2504o4 f31676k;

    /* renamed from: l, reason: collision with root package name */
    public int f31677l;
    public final /* synthetic */ C2504o4 m;
    public final /* synthetic */ L6 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f31678o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C2554u1 f31679p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G2(C2504o4 c2504o4, L6 l62, long j10, C2554u1 c2554u1, Continuation continuation, int i10) {
        super(2, continuation);
        this.f31675j = i10;
        this.m = c2504o4;
        this.n = l62;
        this.f31678o = j10;
        this.f31679p = c2554u1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f31675j) {
            case 0:
                return new G2(this.m, this.n, this.f31678o, this.f31679p, continuation, 0);
            default:
                return new G2(this.m, this.n, this.f31678o, this.f31679p, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f31675j) {
        }
        return ((G2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r11v6, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C2504o4 c2504o4;
        C2504o4 c2504o42;
        switch (this.f31675j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f31677l;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    D2 d22 = (D2) this.n.f31830b;
                    c2504o4 = this.m;
                    this.f31676k = c2504o4;
                    this.f31677l = 1;
                    obj = new C2557u4(new C0231d(d22, this.f31678o, this.f31679p, (Continuation) null, 6));
                    if (obj == coroutine_suspended) {
                    }
                } else if (i10 != 1) {
                    ResultKt.a(obj);
                    break;
                } else {
                    c2504o4 = this.f31676k;
                    ResultKt.a(obj);
                }
                this.f31676k = null;
                this.f31677l = 2;
                if (((C2557u4) obj).f32679a.invoke(c2504o4.f32567a, this) == coroutine_suspended) {
                }
                break;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f31677l;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    C2446i0 c2446i0 = (C2446i0) this.n.f31829a;
                    c2504o42 = this.m;
                    this.f31676k = c2504o42;
                    this.f31677l = 1;
                    obj = c2446i0.c(this.f31678o, this.f31679p);
                    if (obj == coroutine_suspended2) {
                    }
                } else if (i11 != 1) {
                    ResultKt.a(obj);
                    break;
                } else {
                    c2504o42 = this.f31676k;
                    ResultKt.a(obj);
                }
                this.f31676k = null;
                this.f31677l = 2;
                if (((C2548t4) obj).a(c2504o42.f32567a, this) == coroutine_suspended2) {
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
