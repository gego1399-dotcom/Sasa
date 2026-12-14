package com.google.android.recaptcha.internal;

import D.C0231d;
import dl.C3067t;
import f2.C3252b;
import f2.C3255e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class Z3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f32144j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f32145k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f32146l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z3(Object obj, long j10, Continuation continuation, int i10) {
        super(2, continuation);
        this.f32144j = i10;
        this.m = obj;
        this.f32146l = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f32144j) {
            case 0:
                Z3 z32 = new Z3((C2378a4) this.m, this.f32146l, continuation, 0);
                z32.f32145k = obj;
                return z32;
            default:
                Z3 z33 = new Z3((C3255e) this.m, this.f32146l, continuation, 1);
                z33.f32145k = obj;
                return z33;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f32144j) {
            case 0:
                return ((Z3) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((Z3) create((C3252b) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f32144j) {
            case 0:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                C2584x4 c2584x4 = (C2584x4) this.f32145k;
                C2378a4 c2378a4 = (C2378a4) this.m;
                if (!Intrinsics.areEqual(c2378a4.f32169d, C2396c4.f32221b)) {
                    C2396c4 c2396c4 = c2378a4.f32169d;
                    C2396c4 c2396c42 = C2396c4.f32222c;
                    if (!Intrinsics.areEqual(c2396c4, c2396c42)) {
                        if (Intrinsics.areEqual(c2378a4.f32169d, C2396c4.f32223d) && !C2378a4.c(c2378a4.f32167b)) {
                            break;
                        } else {
                            c2378a4.f32169d = c2396c42;
                            C3067t a2 = dl.J.a();
                            c2378a4.f32166a = a2;
                            dl.J.x(c2378a4.f32171f.f31632b, null, null, new C0231d(this.f32146l, c2378a4, c2584x4, a2, (Continuation) null), 3);
                            break;
                        }
                    }
                }
                break;
            default:
                C3252b c3252b = (C3252b) this.f32145k;
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                c3252b.f((C3255e) this.m, new Long(this.f32146l));
                break;
        }
        return Unit.INSTANCE;
    }
}
