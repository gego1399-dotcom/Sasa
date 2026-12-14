package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.core.CheckoutComponentsFactory;
import com.checkout.components.interfaces.error.CheckoutError;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public G8.n f16882j;

    /* renamed from: k, reason: collision with root package name */
    public CheckoutError.Request f16883k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f16884l;
    public final /* synthetic */ CheckoutComponentsFactory m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(CheckoutComponentsFactory checkoutComponentsFactory, Continuation continuation) {
        super(continuation);
        this.m = checkoutComponentsFactory;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16884l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.fetchPaymentSessionAndCreateCheckoutComponents$core_standardRelease(null, this);
    }
}
