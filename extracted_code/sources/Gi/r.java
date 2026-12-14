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
public final class r extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f45431j;

    /* renamed from: k, reason: collision with root package name */
    public int f45432k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f45433l;
    public final /* synthetic */ C3380C m;
    public final /* synthetic */ Ref.ObjectRef n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, C3380C c3380c, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.f45433l = str;
        this.m = c3380c;
        this.n = objectRef;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f45433l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((r) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f45432k;
        if (i10 == 0) {
            ResultKt.a(obj);
            C3255e m02 = za.f.m0(this.f45433l);
            Context context = this.m.f45373a;
            if (context == null) {
                Intrinsics.k("context");
                throw null;
            }
            C3396l c3396l = new C3396l(AbstractC3381D.a(context).getData(), m02, 1);
            Ref.ObjectRef objectRef2 = this.n;
            this.f45431j = objectRef2;
            this.f45432k = 1;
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
            objectRef = this.f45431j;
            ResultKt.a(obj);
        }
        objectRef.f50892a = obj;
        return Unit.INSTANCE;
    }
}
