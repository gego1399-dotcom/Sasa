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

/* loaded from: classes.dex */
public final class v extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f45446j;

    /* renamed from: k, reason: collision with root package name */
    public int f45447k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f45448l;
    public final /* synthetic */ C3380C m;
    public final /* synthetic */ Ref.ObjectRef n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, C3380C c3380c, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.f45448l = str;
        this.m = c3380c;
        this.n = objectRef;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f45448l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f45447k;
        if (i10 == 0) {
            ResultKt.a(obj);
            C3255e y02 = za.f.y0(this.f45448l);
            Context context = this.m.f45373a;
            if (context == null) {
                Intrinsics.k("context");
                throw null;
            }
            u uVar = new u(AbstractC3381D.a(context).getData(), y02, 0);
            Ref.ObjectRef objectRef2 = this.n;
            this.f45446j = objectRef2;
            this.f45447k = 1;
            Object n = a0.n(uVar, this);
            if (n == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
            obj = n;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = this.f45446j;
            ResultKt.a(obj);
        }
        objectRef.f50892a = obj;
        return Unit.INSTANCE;
    }
}
