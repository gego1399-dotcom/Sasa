package V7;

import B.C0128c;
import com.checkout.components.rememberme.CheckoutRememberMe;
import h0.H0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: V7.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1007l extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16854j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f16855k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f16856l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1007l(Object obj, Object obj2, Continuation continuation, int i10) {
        super(1, continuation);
        this.f16854j = i10;
        this.f16855k = obj;
        this.f16856l = obj2;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        switch (this.f16854j) {
            case 0:
                return new C1007l((CheckoutRememberMe) this.f16855k, (W7.g) this.f16856l, continuation, 0);
            case 1:
                return new C1007l((CheckoutRememberMe) this.f16855k, (W7.g) this.f16856l, continuation, 1);
            default:
                return new C1007l((C0128c) this.f16855k, this.f16856l, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f16854j) {
            case 0:
                return new C1007l((CheckoutRememberMe) this.f16855k, (W7.g) this.f16856l, continuation, 0).invokeSuspend(Unit.INSTANCE);
            case 1:
                return new C1007l((CheckoutRememberMe) this.f16855k, (W7.g) this.f16856l, continuation, 1).invokeSuspend(Unit.INSTANCE);
            default:
                return ((C1007l) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f16854j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                String customerJWTTokenOrShowError = ((CheckoutRememberMe) this.f16855k).getCustomerJWTTokenOrShowError((W7.g) this.f16856l);
                return new m9.j(customerJWTTokenOrShowError != null, customerJWTTokenOrShowError);
            case 1:
                ResultKt.a(obj);
                CheckoutRememberMe checkoutRememberMe = (CheckoutRememberMe) this.f16855k;
                if (!checkoutRememberMe.isSaveCardChecked()) {
                    return new m9.j(true, null);
                }
                String customerJWTTokenOrShowError2 = checkoutRememberMe.getCustomerJWTTokenOrShowError((W7.g) this.f16856l);
                return new m9.j(customerJWTTokenOrShowError2 != null, customerJWTTokenOrShowError2);
            default:
                ResultKt.a(obj);
                C0128c c0128c = (C0128c) this.f16855k;
                C0128c.b(c0128c);
                Object a2 = C0128c.a(c0128c, this.f16856l);
                ((H0) c0128c.f1134c.f1235b).setValue(a2);
                ((H0) c0128c.f1136e).setValue(a2);
                return Unit.INSTANCE;
        }
    }
}
