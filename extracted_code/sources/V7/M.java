package V7;

import com.checkout.components.interfaces.api.TokenizableComponent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class M extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16817j;

    /* renamed from: k, reason: collision with root package name */
    public int f16818k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ TokenizableComponent f16819l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M(TokenizableComponent tokenizableComponent, Continuation continuation, int i10) {
        super(2, continuation);
        this.f16817j = i10;
        this.f16819l = tokenizableComponent;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f16817j) {
            case 0:
                return new M(this.f16819l, continuation, 0);
            default:
                return new M(this.f16819l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.f16817j) {
            case 0:
                return new M(this.f16819l, continuation, 0).invokeSuspend(Unit.INSTANCE);
            default:
                return new M(this.f16819l, continuation, 1).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f16817j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f16818k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f16818k = 1;
                Object obj2 = this.f16819l.tokenize(this);
                return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f16818k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f16818k = 1;
                Object obj3 = this.f16819l.tokenize(this);
                return obj3 == coroutine_suspended2 ? coroutine_suspended2 : obj3;
        }
    }
}
