package Ag;

import com.google.gson.r;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import com.oppwa.mobile.connect.checkout.dialog.fragment.CheckoutFragment;
import com.oppwa.mobile.connect.checkout.dialog.fragment.card.CardPaymentDetailsFragment;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.card.token.CardTokenUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentContainer;
import com.oppwa.mobile.connect.core.nfc.EmvCardParser;
import com.oppwa.mobile.connect.core.nfc.exception.EmvCardParserException;
import com.oppwa.mobile.connect.payment.BrandInfo;
import com.oppwa.mobile.connect.payment.amazonpay.AmazonPayConfig;
import com.oppwa.mobile.connect.payment.processor.cashapppay.CashAppPayConfig;
import com.oppwa.mobile.connect.provider.parser.AbstractResponseParser;
import com.oppwa.mobile.connect.provider.parser.CheckoutInfoResponseParser;
import java.util.LinkedHashMap;
import java.util.function.Supplier;

/* loaded from: classes4.dex */
public final /* synthetic */ class c implements Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f828a;

    public /* synthetic */ c(int i10) {
        this.f828a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        IllegalStateException v10;
        IllegalStateException m;
        r b7;
        IllegalStateException a2;
        IllegalArgumentException e10;
        IllegalArgumentException f6;
        IllegalArgumentException g8;
        IllegalArgumentException j10;
        IllegalArgumentException h6;
        IllegalArgumentException i10;
        IllegalArgumentException c2;
        IllegalArgumentException d7;
        IllegalStateException a10;
        IllegalStateException e11;
        IllegalStateException p10;
        IllegalStateException q5;
        IllegalStateException o3;
        IllegalStateException c4;
        IllegalStateException f10;
        IllegalStateException d8;
        IllegalStateException e12;
        IllegalStateException g9;
        IllegalStateException h10;
        EmvCardParserException a11;
        IllegalArgumentException a12;
        IllegalArgumentException b8;
        IllegalArgumentException c10;
        IllegalArgumentException a13;
        IllegalArgumentException a14;
        switch (this.f828a) {
            case 0:
                v10 = CardTokenUiComponentContainer.v();
                return v10;
            case 1:
                m = PaymentMethodSelectionUiComponentContainer.m();
                return m;
            case 2:
                b7 = AbstractResponseParser.b();
                return b7;
            case 3:
                a2 = AbstractResponseParser.a();
                return a2;
            case 4:
                e10 = CheckoutInfoResponseParser.e();
                return e10;
            case 5:
                f6 = CheckoutInfoResponseParser.f();
                return f6;
            case 6:
                g8 = CheckoutInfoResponseParser.g();
                return g8;
            case 7:
                j10 = CheckoutInfoResponseParser.j();
                return j10;
            case 8:
                h6 = CheckoutInfoResponseParser.h();
                return h6;
            case 9:
                i10 = CheckoutInfoResponseParser.i();
                return i10;
            case 10:
                c2 = CheckoutInfoResponseParser.c();
                return c2;
            case 11:
                d7 = CheckoutInfoResponseParser.d();
                return d7;
            case 12:
                a10 = CheckoutFragment.a();
                return a10;
            case 13:
                e11 = CardPaymentDetailsFragment.e();
                return e11;
            case 14:
                p10 = PaymentDetailsUiComponentContainer.p();
                return p10;
            case 15:
                q5 = PaymentDetailsUiComponentContainer.q();
                return q5;
            case 16:
                o3 = PaymentDetailsUiComponentContainer.o();
                return o3;
            case 17:
                c4 = UiComponentContainer.c();
                return c4;
            case 18:
                f10 = UiComponentContainer.f();
                return f10;
            case 19:
                d8 = UiComponentContainer.d();
                return d8;
            case 20:
                e12 = UiComponentContainer.e();
                return e12;
            case 21:
                g9 = UiComponentContainer.g();
                return g9;
            case 22:
                h10 = UiComponentContainer.h();
                return h10;
            case 23:
                a11 = EmvCardParser.a();
                return a11;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                a12 = BrandInfo.a();
                return a12;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                b8 = BrandInfo.b();
                return b8;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                c10 = BrandInfo.c();
                return c10;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return new LinkedHashMap();
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                a13 = AmazonPayConfig.a();
                return a13;
            default:
                a14 = CashAppPayConfig.a();
                return a14;
        }
    }
}
