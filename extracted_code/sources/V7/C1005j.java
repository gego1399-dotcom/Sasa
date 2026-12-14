package V7;

import B.C0127b0;
import com.checkout.components.core.network.model.request.PayPaymentSessionRequest$Card;
import com.checkout.components.core.network.model.request.PayPaymentSessionRequest$GooglePay;
import com.checkout.components.core.network.model.request.PayPaymentSessionRequest$RememberMe;
import com.checkout.components.core.network.model.request.PayPaymentSessionRequest$StoredCard;
import com.checkout.components.wallet.BuildConfig;
import com.google.android.recaptcha.internal.C2557u4;
import com.google.android.recaptcha.internal.C2584x4;
import com.google.android.recaptcha.internal.L6;
import k8.C4024a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import r8.C4702c;

/* renamed from: V7.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1005j extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16845j = 1;

    /* renamed from: k, reason: collision with root package name */
    public int f16846k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f16847l;
    public final /* synthetic */ String m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f16848o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f16849p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f16850q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1005j(C2584x4 c2584x4, L6 l62, String str, D0.a aVar, String str2, Continuation continuation) {
        super(1, continuation);
        this.f16848o = c2584x4;
        this.f16849p = l62;
        this.f16847l = str;
        this.f16850q = aVar;
        this.m = str2;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        switch (this.f16845j) {
            case 0:
                return new C1005j((C4702c) this.n, this.f16847l, this.m, (String) this.f16848o, (android.support.v4.media.session.a) this.f16850q, (String) this.f16849p, continuation);
            default:
                return new C1005j((C2584x4) this.f16848o, (L6) this.f16849p, this.f16847l, (D0.a) this.f16850q, this.m, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f16845j) {
        }
        return ((C1005j) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object b7;
        C2584x4 c2584x4;
        Object c2557u4;
        switch (this.f16845j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f16846k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                Z7.a aVar = ((C4702c) this.n).f54532b;
                String p10 = Rh.C.p("Bearer ", this.f16847l);
                String str = (String) this.f16848o;
                android.support.v4.media.session.a aVar2 = (android.support.v4.media.session.a) this.f16850q;
                String str2 = (String) this.f16849p;
                this.f16846k = 1;
                boolean z5 = aVar2 instanceof PayPaymentSessionRequest$Card;
                String str3 = this.m;
                if (z5) {
                    b7 = aVar.f19154a.g("application/json", BuildConfig.SERVICE_NAME, BuildConfig.PRODUCT_VERSION, p10, str3, "0.0.0", str, (PayPaymentSessionRequest$Card) aVar2, this);
                } else if (aVar2 instanceof PayPaymentSessionRequest$GooglePay) {
                    b7 = aVar.f19154a.d("application/json", BuildConfig.SERVICE_NAME, BuildConfig.PRODUCT_VERSION, p10, str3, "0.0.0", str, (PayPaymentSessionRequest$GooglePay) aVar2, this);
                } else if (aVar2 instanceof PayPaymentSessionRequest$RememberMe) {
                    b7 = aVar.f19154a.c("application/json", BuildConfig.SERVICE_NAME, BuildConfig.PRODUCT_VERSION, p10, str3, "0.0.0", str, (PayPaymentSessionRequest$RememberMe) aVar2, this);
                } else if (aVar2 instanceof C4024a) {
                    b7 = aVar.f19154a.e("application/json", BuildConfig.SERVICE_NAME, BuildConfig.PRODUCT_VERSION, p10, str3, "0.0.0", str, (C4024a) aVar2, this);
                } else {
                    if (!(aVar2 instanceof PayPaymentSessionRequest$StoredCard)) {
                        aVar.getClass();
                        throw new NoWhenBranchMatchedException();
                    }
                    b7 = aVar.f19154a.b("application/json", BuildConfig.SERVICE_NAME, BuildConfig.PRODUCT_VERSION, p10, str3, "0.0.0", str2, str, (PayPaymentSessionRequest$StoredCard) aVar2, this);
                }
                return b7 == coroutine_suspended ? coroutine_suspended : b7;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f16846k;
                try {
                    if (i11 == 0) {
                        ResultKt.a(obj);
                        c2584x4 = (C2584x4) this.f16848o;
                        L6 l62 = (L6) this.f16849p;
                        D0.a aVar3 = (D0.a) this.f16850q;
                        String str4 = this.m;
                        this.n = c2584x4;
                        this.f16846k = 1;
                        c2557u4 = new C2557u4(new C0127b0((Object) aVar3, (Object) str4, (Object) l62, (Continuation) null, 15, false));
                        if (c2557u4 == coroutine_suspended2) {
                            return coroutine_suspended2;
                        }
                    } else {
                        if (i11 != 1) {
                            ResultKt.a(obj);
                            return Unit.INSTANCE;
                        }
                        c2584x4 = (C2584x4) this.n;
                        ResultKt.a(obj);
                        c2557u4 = obj;
                    }
                    this.n = null;
                    this.f16846k = 2;
                    if (((C2557u4) c2557u4).f32679a.invoke(c2584x4, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                    return Unit.INSTANCE;
                } catch (Exception e10) {
                    e10.getMessage();
                    throw e10;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1005j(C4702c c4702c, String str, String str2, String str3, android.support.v4.media.session.a aVar, String str4, Continuation continuation) {
        super(1, continuation);
        this.n = c4702c;
        this.f16847l = str;
        this.m = str2;
        this.f16848o = str3;
        this.f16850q = aVar;
        this.f16849p = str4;
    }
}
