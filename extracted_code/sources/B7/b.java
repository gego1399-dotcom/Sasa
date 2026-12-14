package B7;

import Bj.h;
import Cj.i;
import Gl.r;
import V7.C0998c;
import com.checkout.components.card.operations.network.model.ErrorResponse;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.ComponentResult;
import com.checkout.components.interfaces.model.TokenDetailsResponse;
import dl.G;
import dl.J;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;
import v7.C5028a;
import x7.C5191a;
import x7.c;
import x7.d;
import x7.e;
import x7.f;

/* loaded from: classes3.dex */
public final class b extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f1674j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f1675k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ a f1676l;
    public final /* synthetic */ A7.a m;
    public final /* synthetic */ boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C5028a f1677o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, a aVar, A7.a aVar2, boolean z5, C5028a c5028a, Continuation continuation) {
        super(2, continuation);
        this.f1675k = fVar;
        this.f1676l = aVar;
        this.m = aVar2;
        this.n = z5;
        this.f1677o = c5028a;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f1675k, this.f1676l, this.m, this.n, this.f1677o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        CheckoutError internal;
        String str;
        String str2;
        Object obj2;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.f1674j;
        if (i10 == 0) {
            ResultKt.a(obj);
            f fVar = this.f1675k;
            boolean z5 = fVar instanceof e;
            A7.a aVar = this.m;
            if (z5) {
                e eVar = (e) fVar;
                TokenDetailsResponse tokenDetailsResponse = (TokenDetailsResponse) eVar.f57470a;
                r rVar = eVar.f57471b;
                Function0 function0 = aVar.f685b;
                Function0 function02 = aVar.f687d;
                this.f1674j = 1;
                if (a.a(this.f1676l, tokenDetailsResponse, rVar, function0, function02, this.n, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (!(fVar instanceof d)) {
                    throw new NoWhenBranchMatchedException();
                }
                C5028a c5028a = this.f1677o;
                a aVar2 = this.f1676l;
                if (Intrinsics.areEqual(c5028a, aVar2.f1665b)) {
                    J.x(aVar2.f1673j, null, null, new C0998c(aVar2.f1664a, aVar, (r) null, aVar2, this.n, (Continuation) null), 3);
                } else {
                    d dVar = (d) fVar;
                    Function0 function03 = aVar.f686c;
                    K8.a aVar3 = aVar2.f1668e;
                    boolean z6 = dVar instanceof c;
                    if (z6) {
                        CheckoutErrorCode checkoutErrorCode = CheckoutErrorCode.PAYMENT_METHOD_ATTEMPT_FAILED;
                        K8.b bVar = (K8.b) aVar3;
                        String str3 = bVar.f9096a;
                        String str4 = bVar.f9097b;
                        ComponentName componentName = bVar.f9098c;
                        c cVar = (c) dVar;
                        ErrorResponse errorResponse = cVar.f57468a;
                        internal = new CheckoutError.Request("Card tokenization request is unsuccessful", checkoutErrorCode, new CheckoutErrorDetails.Request(str3, str4, componentName, null, errorResponse != null ? errorResponse.errorCodes : null, errorResponse != null ? errorResponse.requestId : null, Integer.valueOf(cVar.f57469b)));
                    } else if (dVar instanceof x7.b) {
                        K8.b bVar2 = (K8.b) aVar3;
                        internal = new CheckoutError.Request("Error while making a network request to tokenise card", CheckoutErrorCode.PAYMENT_METHOD_ATTEMPT_FAILED, new CheckoutErrorDetails.Request(bVar2.f9096a, bVar2.f9097b, bVar2.f9098c, null, null, null, null));
                    } else {
                        if (!(dVar instanceof C5191a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        internal = new CheckoutError.Internal("Internal error occurred during token parsing", CheckoutErrorCode.PAYMENT_METHOD_ATTEMPT_FAILED, com.checkout.components.interfaces.error.a.b(aVar3));
                    }
                    if (dVar instanceof C5191a) {
                        str2 = k.X(((C5191a) dVar).f57466a);
                    } else if (dVar instanceof x7.b) {
                        str2 = k.X(((x7.b) dVar).f57467a);
                    } else {
                        if (!z6) {
                            throw new NoWhenBranchMatchedException();
                        }
                        c cVar2 = (c) dVar;
                        int i11 = cVar2.f57469b;
                        ErrorResponse errorResponse2 = cVar2.f57468a;
                        Object obj3 = "null";
                        if (errorResponse2 == null || (str = errorResponse2.errorType) == null) {
                            str = "null";
                        }
                        if (errorResponse2 != null && (obj2 = errorResponse2.errorCodes) != null) {
                            obj3 = obj2;
                        }
                        str2 = "serverError: httpStatus=" + i11 + " errorType=" + str + " errorCodes=" + obj3;
                    }
                    function03.invoke();
                    K8.c.b(aVar2.f1667d, internal, str2, 4);
                    aVar2.f1666c.invoke(new ComponentResult.Error(internal), Boolean.FALSE);
                }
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
