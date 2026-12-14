package G8;

import com.checkout.components.interfaces.component.CardCvvTokenizeHandler;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y implements CardCvvTokenizeHandler {

    /* renamed from: a, reason: collision with root package name */
    public static final y f5673a = new y();

    @Override // com.checkout.components.interfaces.component.CardCvvTokenizeHandler
    public final Object invoke(String str, Continuation continuation) {
        return new l(new CheckoutError.Integration("CardCvvTokenizeHandler is not configured.", CheckoutErrorCode.DEPENDENCY_NOT_PROVIDED, new CheckoutErrorDetails.Integration("", "", null)));
    }
}
