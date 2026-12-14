package f2;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: f2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3253c extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f44409j;

    /* renamed from: k, reason: collision with root package name */
    public int f44410k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f44411l;
    public final /* synthetic */ Cj.i m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3253c(Function2 function2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f44409j = i10;
        switch (i10) {
            case 1:
                this.m = (Cj.i) function2;
                super(2, continuation);
                break;
            default:
                this.m = (Cj.i) function2;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f44409j) {
            case 0:
                C3253c c3253c = new C3253c(this.m, continuation, 0);
                c3253c.f44411l = obj;
                return c3253c;
            default:
                C3253c c3253c2 = new C3253c(this.m, continuation, 1);
                c3253c2.f44411l = obj;
                return c3253c2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AbstractC3257g abstractC3257g = (AbstractC3257g) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f44409j) {
        }
        return ((C3253c) create(abstractC3257g, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r1v3, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f44409j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f44410k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    AbstractC3257g abstractC3257g = (AbstractC3257g) this.f44411l;
                    this.f44410k = 1;
                    obj = this.m.invoke(abstractC3257g, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                AbstractC3257g abstractC3257g2 = (AbstractC3257g) obj;
                Intrinsics.b(abstractC3257g2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
                ((AtomicBoolean) ((C3252b) abstractC3257g2).f44408b.f19319b).set(true);
                return abstractC3257g2;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f44410k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C3252b c3252b = (C3252b) this.f44411l;
                    ResultKt.a(obj);
                    return c3252b;
                }
                ResultKt.a(obj);
                C3252b c2 = ((AbstractC3257g) this.f44411l).c();
                this.f44411l = c2;
                this.f44410k = 1;
                return this.m.invoke(c2, this) == coroutine_suspended2 ? coroutine_suspended2 : c2;
        }
    }
}
