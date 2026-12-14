package Cg;

import android.os.Bundle;
import com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection.PaymentMethodSelectionFragment;
import com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentInteraction;
import com.oppwa.mobile.connect.payment.BrandInfo;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.payment.Cart;
import com.oppwa.mobile.connect.payment.ShippingAddress;
import com.oppwa.mobile.connect.provider.model.response.CheckoutDataResponse;
import com.oppwa.mobile.connect.provider.parser.CheckoutDataResponseParser;
import com.oppwa.mobile.connect.utils.Utils;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class f implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2697a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2698b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2699c;

    public /* synthetic */ f(int i10, Object obj, Object obj2) {
        this.f2697a = i10;
        this.f2698b = obj;
        this.f2699c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f2697a) {
            case 0:
                ((CheckoutDataResponseParser) this.f2698b).a((Cart.Builder) this.f2699c, (List) obj);
                break;
            case 1:
                ((CheckoutDataResponseParser) this.f2698b).a((ShippingAddress.Builder) this.f2699c, (CheckoutDataResponse.Customer) obj);
                break;
            case 2:
                ((PaymentMethodSelectionFragment) this.f2698b).a((PaymentMethodSelectionUiComponentInteraction) this.f2699c, (String) obj);
                break;
            case 3:
                BrandsValidation.a((Bundle) this.f2698b, (String) this.f2699c, (BrandInfo) obj);
                break;
            default:
                Utils.a((AtomicInteger) this.f2698b, (Bundle) this.f2699c, (String) obj);
                break;
        }
    }
}
