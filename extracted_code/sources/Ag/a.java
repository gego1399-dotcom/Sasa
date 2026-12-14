package Ag;

import android.view.ViewParent;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.card.token.CardTokenUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.util.view.EditTextWrapper;
import com.oppwa.mobile.connect.databinding.OppwaUiComponentContainerFragmentBinding;
import com.oppwa.mobile.connect.payment.BrandInfo;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.payment.CartItem;
import com.oppwa.mobile.connect.payment.ImageDetail;
import com.oppwa.mobile.connect.payment.token.BankAccount;
import com.oppwa.mobile.connect.payment.token.Card;
import com.oppwa.mobile.connect.payment.token.Token;
import com.oppwa.mobile.connect.payment.token.VirtualAccount;
import com.oppwa.mobile.connect.provider.model.response.CheckoutDataResponse;
import com.oppwa.mobile.connect.provider.model.response.Image;
import com.oppwa.mobile.connect.provider.parser.AbstractResponseParser;
import com.oppwa.mobile.connect.provider.parser.BrandsValidationResponseParser;
import com.oppwa.mobile.connect.provider.parser.CheckoutDataResponseParser;
import com.oppwa.mobile.connect.provider.parser.ImagesResponseParser;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f824a;

    public /* synthetic */ a(int i10) {
        this.f824a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Boolean a2;
        Type b7;
        Boolean a10;
        BrandInfo a11;
        CartItem.Builder a12;
        Integer a13;
        Boolean b8;
        Integer a14;
        BrandInfo a15;
        switch (this.f824a) {
            case 0:
                a2 = CardTokenUiComponentContainer.a((EditTextWrapper) obj);
                return a2;
            case 1:
                return ((EditTextWrapper) obj).getInput();
            case 2:
                return ((ParameterizedType) obj).getActualTypeArguments();
            case 3:
                b7 = AbstractResponseParser.b((Type[]) obj);
                return b7;
            case 4:
                a10 = BrandsValidationResponseParser.a((Boolean) obj);
                return a10;
            case 5:
                a11 = BrandsValidationResponseParser.a((BrandInfo) obj);
                return a11;
            case 6:
                a12 = CheckoutDataResponseParser.a((CheckoutDataResponse.CartItem) obj);
                return a12;
            case 7:
                return ((CartItem.Builder) obj).build();
            case 8:
                return (ImageDetail) ((Map.Entry) obj).getValue();
            case 9:
                return ((Image) obj).getWidth();
            case 10:
                a13 = ImagesResponseParser.a((String) obj);
                return a13;
            case 11:
                return ((Image) obj).getUrl();
            case 12:
                return ((Image) obj).getType();
            case 13:
                return ((ImageDetail) obj).getUrl();
            case 14:
                b8 = ImagesResponseParser.b((String) obj);
                return b8;
            case 15:
                return (String) ((Map.Entry) obj).getKey();
            case 16:
                return new ArrayList();
            case 17:
                return new ArrayList();
            case 18:
                return new ArrayList();
            case 19:
                return new ArrayList();
            case 20:
                return ((ViewParent) obj).getParent();
            case 21:
                return ((Token) obj).getPaymentBrand();
            case 22:
                a14 = UiComponentContainer.a((OppwaUiComponentContainerFragmentBinding) obj);
                return a14;
            case 23:
                return Boolean.valueOf(((BrandInfo) obj).isCardBrand());
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return ((BrandInfo) obj).getCardBrandInfo();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return ((BrandInfo) obj).getBrand();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                a15 = BrandsValidation.Filter.a((BrandInfo) obj);
                return a15;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return ((Card) obj).m41clone();
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return ((BankAccount) obj).m40clone();
            default:
                return ((VirtualAccount) obj).m43clone();
        }
    }
}
