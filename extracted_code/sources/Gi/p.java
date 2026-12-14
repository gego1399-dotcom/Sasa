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

/* loaded from: classes4.dex */
public final class p extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f45425j;

    /* renamed from: k, reason: collision with root package name */
    public int f45426k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f45427l;
    public final /* synthetic */ C3380C m;
    public final /* synthetic */ Ref.ObjectRef n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, C3380C c3380c, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.f45427l = str;
        this.m = c3380c;
        this.n = objectRef;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f45427l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((p) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f45426k;
        if (i10 == 0) {
            ResultKt.a(obj);
            C3255e y02 = za.f.y0(this.f45427l);
            C3380C c3380c = this.m;
            Context context = c3380c.f45373a;
            if (context == null) {
                Intrinsics.k("context");
                throw null;
            }
            C3399o c3399o = new C3399o(AbstractC3381D.a(context).getData(), y02, c3380c, 0);
            Ref.ObjectRef objectRef2 = this.n;
            this.f45425j = objectRef2;
            this.f45426k = 1;
            Object n = a0.n(c3399o, this);
            if (n == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
            obj = n;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = this.f45425j;
            ResultKt.a(obj);
        }
        objectRef.f50892a = obj;
        return Unit.INSTANCE;
    }
}
