package V7;

import com.checkout.components.card.CardComponent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: V7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0996a extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16823j;

    /* renamed from: k, reason: collision with root package name */
    public int f16824k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ CardComponent f16825l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0996a(CardComponent cardComponent, Continuation continuation, int i10) {
        super(1, continuation);
        this.f16823j = i10;
        this.f16825l = cardComponent;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        switch (this.f16823j) {
            case 0:
                return new C0996a(this.f16825l, continuation, 0);
            case 1:
                return new C0996a(this.f16825l, continuation, 1);
            default:
                return new C0996a(this.f16825l, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f16823j) {
            case 0:
                return new C0996a(this.f16825l, continuation, 0).invokeSuspend(Unit.INSTANCE);
            case 1:
                return new C0996a(this.f16825l, continuation, 1).invokeSuspend(Unit.INSTANCE);
            default:
                return new C0996a(this.f16825l, continuation, 2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f16823j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f16824k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    CardComponent cardComponent = this.f16825l;
                    cardComponent.clearRememberMeToken();
                    this.f16824k = 1;
                    if (cardComponent.tokenize(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f16824k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    this.f16824k = 1;
                    if (this.f16825l.tokenize(this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f16824k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    this.f16824k = 1;
                    if (this.f16825l.tokenize(this) == coroutine_suspended3) {
                        return coroutine_suspended3;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
