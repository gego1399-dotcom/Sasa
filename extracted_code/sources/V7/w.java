package V7;

import com.checkout.components.rememberme.data.ConsumerApi;
import com.checkout.components.rememberme.model.CreateMerchantTokenRequest;
import com.checkout.components.wallet.BuildConfig;
import k8.C4025b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import r8.C4700a;
import r8.C4701b;

/* loaded from: classes3.dex */
public final class w extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16888j;

    /* renamed from: k, reason: collision with root package name */
    public int f16889k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f16890l;
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f16891o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f16892p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(Object obj, String str, String str2, String str3, Object obj2, Continuation continuation, int i10) {
        super(1, continuation);
        this.f16888j = i10;
        this.f16891o = obj;
        this.f16890l = str;
        this.m = str2;
        this.n = str3;
        this.f16892p = obj2;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        switch (this.f16888j) {
            case 0:
                return new w((C4700a) this.f16891o, this.f16890l, this.m, this.n, (C4025b) this.f16892p, continuation, 0);
            case 1:
                return new w((C4701b) this.f16891o, this.f16890l, this.m, this.n, (String) this.f16892p, continuation, 1);
            default:
                return new w((yl.k) this.f16891o, this.f16890l, this.m, this.n, (String) this.f16892p, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f16888j) {
        }
        return ((w) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f16888j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f16889k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                Z7.a aVar = ((C4700a) this.f16891o).f54530b;
                String p10 = Rh.C.p("Bearer ", this.f16890l);
                C4025b c4025b = (C4025b) this.f16892p;
                this.f16889k = 1;
                Object f6 = aVar.f19154a.f("application/json", BuildConfig.SERVICE_NAME, BuildConfig.PRODUCT_VERSION, p10, this.m, "0.0.0", this.n, c4025b, this);
                return f6 == coroutine_suspended ? coroutine_suspended : f6;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f16889k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                Z7.a aVar2 = ((C4701b) this.f16891o).f54531b;
                String p11 = Rh.C.p("Bearer ", this.f16890l);
                String str = (String) this.f16892p;
                this.f16889k = 1;
                Object a2 = aVar2.f19154a.a("application/json", p11, this.m, "0.0.0", BuildConfig.SERVICE_NAME, BuildConfig.PRODUCT_VERSION, this.n, str, this);
                return a2 == coroutine_suspended2 ? coroutine_suspended2 : a2;
            default:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f16889k;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                ConsumerApi consumerApi = (ConsumerApi) ((yl.k) this.f16891o).f58618a;
                CreateMerchantTokenRequest createMerchantTokenRequest = new CreateMerchantTokenRequest(this.m);
                String str2 = (String) this.f16892p;
                this.f16889k = 1;
                Object createMerchantToken$default = ConsumerApi.createMerchantToken$default(consumerApi, this.f16890l, null, null, createMerchantTokenRequest, this.n, str2, this, 6, null);
                return createMerchantToken$default == coroutine_suspended3 ? coroutine_suspended3 : createMerchantToken$default;
        }
    }
}
