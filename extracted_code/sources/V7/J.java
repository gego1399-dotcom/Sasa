package V7;

import com.checkout.components.card.CardComponent;
import com.checkout.components.interfaces.component.PaymentButtonAction;
import com.checkout.components.rememberme.data.AuthenticationApi;
import com.checkout.components.rememberme.data.ConsumerApi;
import com.checkout.components.rememberme.model.authentication.RespondChallengeRequest;
import com.google.android.recaptcha.internal.C2565v3;
import f0.C3240h;
import f0.C3245m;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class J extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16805j;

    /* renamed from: k, reason: collision with root package name */
    public int f16806k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f16807l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J(Object obj, Object obj2, Object obj3, Continuation continuation, int i10) {
        super(1, continuation);
        this.f16805j = i10;
        this.f16807l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        switch (this.f16805j) {
            case 0:
                return new J((PaymentButtonAction) this.f16807l, (String) this.m, (CardComponent) this.n, continuation, 0);
            case 1:
                return new J((C3245m) this.f16807l, this.m, (Kj.o) this.n, continuation, 1);
            case 2:
                return new J((yl.k) this.f16807l, (String) this.m, (String) this.n, continuation, 2);
            default:
                return new J((yl.k) this.f16807l, (String) this.m, (RespondChallengeRequest) this.n, continuation, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f16805j) {
        }
        return ((J) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f16805j) {
            case 0:
                CardComponent cardComponent = (CardComponent) this.n;
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f16806k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    int i11 = W7.y.f17749a[((PaymentButtonAction) this.f16807l).ordinal()];
                    if (i11 == 1) {
                        String str = (String) this.m;
                        if (str != null) {
                            V5.f fVar = new V5.f(19);
                            this.f16806k = 1;
                            if (cardComponent.submitWithRememberMe(str, false, fVar, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            cardComponent.clearRememberMeToken();
                            this.f16806k = 2;
                            if (cardComponent.submit(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i11 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        cardComponent.clearRememberMeToken();
                        this.f16806k = 3;
                        if (cardComponent.tokenize(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i10 != 1 && i10 != 2 && i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 1:
                C3245m c3245m = (C3245m) this.f16807l;
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f16806k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    c3245m.i(this.m);
                    C3240h c3240h = new C3240h(c3245m, 1);
                    C2565v3 c2565v3 = new C2565v3((Kj.o) this.n, c3245m, null, 7);
                    this.f16806k = 1;
                    if (androidx.compose.material3.internal.d.a(c3240h, c2565v3, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 2:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i13 = this.f16806k;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                ConsumerApi consumerApi = (ConsumerApi) ((yl.k) this.f16807l).f58618a;
                String str2 = (String) this.m;
                String str3 = (String) this.n;
                this.f16806k = 1;
                Object wallet$default = ConsumerApi.getWallet$default(consumerApi, str2, str3, null, null, this, 12, null);
                return wallet$default == coroutine_suspended3 ? coroutine_suspended3 : wallet$default;
            default:
                Object coroutine_suspended4 = Bj.h.getCOROUTINE_SUSPENDED();
                int i14 = this.f16806k;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                AuthenticationApi authenticationApi = (AuthenticationApi) ((yl.k) this.f16807l).f58618a;
                String str4 = (String) this.m;
                RespondChallengeRequest respondChallengeRequest = (RespondChallengeRequest) this.n;
                this.f16806k = 1;
                Object respondChallenge$default = AuthenticationApi.respondChallenge$default(authenticationApi, str4, null, null, respondChallengeRequest, this, 6, null);
                return respondChallenge$default == coroutine_suspended4 ? coroutine_suspended4 : respondChallenge$default;
        }
    }
}
