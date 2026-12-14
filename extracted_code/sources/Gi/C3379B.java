package gi;

import android.content.Context;
import b2.InterfaceC1445h;
import f2.C3255e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: gi.B, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3379B extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f45370j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f45371k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3380C f45372l;
    public final /* synthetic */ double m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3379B(String str, C3380C c3380c, double d7, Continuation continuation) {
        super(2, continuation);
        this.f45371k = str;
        this.f45372l = c3380c;
        this.m = d7;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C3379B(this.f45371k, this.f45372l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3379B) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f45370j;
        if (i10 == 0) {
            ResultKt.a(obj);
            C3255e C9 = za.f.C(this.f45371k);
            Context context = this.f45372l.f45373a;
            if (context == null) {
                Intrinsics.k("context");
                throw null;
            }
            InterfaceC1445h a2 = AbstractC3381D.a(context);
            C3378A c3378a = new C3378A(C9, this.m, null);
            this.f45370j = 1;
            if (A2.k.o(a2, c3378a, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }
}
