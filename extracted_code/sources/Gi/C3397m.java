package gi;

import android.content.Context;
import f2.C3255e;
import gl.a0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: gi.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3397m extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f45415j;

    /* renamed from: k, reason: collision with root package name */
    public int f45416k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f45417l;
    public final /* synthetic */ C3380C m;
    public final /* synthetic */ Ref.ObjectRef n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3397m(String str, C3380C c3380c, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.f45417l = str;
        this.m = c3380c;
        this.n = objectRef;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C3397m(this.f45417l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3397m) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f45416k;
        if (i10 == 0) {
            ResultKt.a(obj);
            C3255e w6 = za.f.w(this.f45417l);
            Context context = this.m.f45373a;
            if (context == null) {
                Intrinsics.k("context");
                throw null;
            }
            C3396l c3396l = new C3396l(AbstractC3381D.a(context).getData(), w6, 0);
            Ref.ObjectRef objectRef2 = this.n;
            this.f45415j = objectRef2;
            this.f45416k = 1;
            Object n = a0.n(c3396l, this);
            if (n == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
            obj = n;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = this.f45415j;
            ResultKt.a(obj);
        }
        objectRef.f50892a = obj;
        return Unit.INSTANCE;
    }
}
