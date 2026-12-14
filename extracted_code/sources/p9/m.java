package P9;

import A0.C0076u;
import A0.M;
import aa.C1138d;
import com.checkout.components.card.operations.network.model.CardMetaDataResponse;
import com.checkout.components.interfaces.model.BillingAddress;
import com.checkout.components.interfaces.model.BillingAddressNetworkEntity;
import com.checkout.components.interfaces.model.CardMetadata;
import com.checkout.components.interfaces.model.Phone;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import com.checkout.components.interfaces.model.TokenDetails;
import com.checkout.components.interfaces.model.TokenDetailsResponse;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import com.checkout.components.interfaces.uicustomisation.designtoken.ColorTokens;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultFonts;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontName;
import com.checkout.components.interfaces.uicustomisation.font.FontStyle;
import com.checkout.components.interfaces.uicustomisation.font.FontWeight;
import com.checkout.components.ui.utils.extensions.Utils;
import h1.AbstractC3530i;
import h1.o;
import h1.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p8.C4566b;
import q1.w;
import r3.AbstractC4694c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class m implements L8.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12420a;

    public /* synthetic */ m(int i10) {
        this.f12420a = i10;
    }

    @Override // L8.a
    public final Object a(Object obj) {
        TokenDetailsResponse tokenDetailsResponse;
        Font copy$default;
        O.f a2;
        ColorTokens colorTokens;
        ColorTokens colorTokens2;
        ColorTokens colorTokens3;
        Map<FontName, Font> fonts;
        ArrayList arrayList;
        int collectionSizeOrDefault;
        switch (this.f12420a) {
            case 0:
                TokenDetailsResponse from = (TokenDetailsResponse) obj;
                Intrinsics.d(from, "from");
                int expiryMonth = from.getExpiryMonth();
                int expiryYear = from.getExpiryYear();
                String last4 = from.getLast4();
                String bin = from.getBin();
                String type = from.getType();
                String token = from.getToken();
                String expiresOn = from.getExpiresOn();
                String scheme = from.getScheme();
                String schemeLocal = from.getSchemeLocal();
                String cardType = from.getCardType();
                String cardCategory = from.getCardCategory();
                String issuer = from.getIssuer();
                String issuerCountry = from.getIssuerCountry();
                String productId = from.getProductId();
                String productType = from.getProductType();
                BillingAddressNetworkEntity billingAddress = from.getBillingAddress();
                Phone phone = null;
                BillingAddress billingAddress2 = billingAddress != null ? new BillingAddress(billingAddress.getAddressLine1(), billingAddress.getAddressLine2(), billingAddress.getCity(), billingAddress.getState(), billingAddress.getZip(), billingAddress.getCountry()) : null;
                PhoneNetworkEntity phone2 = from.getPhone();
                if (phone2 != null) {
                    tokenDetailsResponse = from;
                    phone = new Phone(phone2.getCountryCode(), phone2.getNumber());
                } else {
                    tokenDetailsResponse = from;
                }
                return new TokenDetails(expiryMonth, expiryYear, last4, bin, type, token, expiresOn, scheme, schemeLocal, cardType, cardCategory, issuer, issuerCountry, productId, productType, billingAddress2, phone, tokenDetailsResponse.getName());
            case 1:
                Z9.b from2 = (Z9.b) obj;
                Intrinsics.d(from2, "from");
                InterfaceC4837r d7 = androidx.compose.foundation.a.a(C4834o.f54997a, C0076u.f325g, M.f243a).d(androidx.compose.foundation.layout.c.f20740a);
                if (from2.f19182c != null) {
                    d7 = androidx.compose.foundation.layout.c.b(d7, r2.intValue());
                }
                if (from2.f19181b != null) {
                    d7 = androidx.compose.foundation.layout.c.k(d7, r2.intValue());
                }
                return from2.f19183d != null ? androidx.compose.foundation.layout.b.h(d7, r0.f17836c, r0.f17834a, r0.f17837d, r0.f17835b) : d7;
            case 2:
                Z9.g from3 = (Z9.g) obj;
                Intrinsics.d(from3, "from");
                Z9.h hVar = from3.f19220c;
                return new C1138d(hVar.f19228g, 87, Ol.d.N(hVar, from3.f19221d));
            case 3:
                DesignTokens designTokens = (DesignTokens) obj;
                if (designTokens == null || (fonts = designTokens.getFonts()) == null || (copy$default = fonts.get(FontName.Subheading)) == null) {
                    copy$default = Font.copy$default(DefaultFonts.INSTANCE.getSUBHEADING(), null, null, FontWeight.SemiBold, 0, null, null, 59, null);
                }
                Utils utils = Utils.INSTANCE;
                Font footnoteFont = utils.footnoteFont(designTokens);
                Font labelFont = utils.labelFont(designTokens);
                long g8 = w.g(copy$default.getFontSize());
                FontStyle fontStyle = copy$default.getFontStyle();
                Intrinsics.d(fontStyle, "<this>");
                FontStyle fontStyle2 = FontStyle.Normal;
                int i10 = fontStyle == fontStyle2 ? 0 : 1;
                s q5 = AbstractC4694c.q(copy$default.getFontWeight());
                AbstractC3530i p10 = AbstractC4694c.p(copy$default.getFontFamily());
                Integer letterSpacing = copy$default.getLetterSpacing();
                long g9 = letterSpacing != null ? w.g(letterSpacing.intValue()) : s8.e.f54855a;
                Integer lineHeight = copy$default.getLineHeight();
                d1.M m = new d1.M((designTokens == null || (colorTokens3 = designTokens.getColorTokens()) == null) ? M.d(DefaultColors.PRIMARY) : M.d(colorTokens3.getColorPrimary()), g8, q5, new o(i10), p10, g9, 0, lineHeight != null ? w.g(lineHeight.intValue()) : s8.e.f54856b, 0, 16645968);
                long g10 = w.g(labelFont.getFontSize());
                FontStyle fontStyle3 = labelFont.getFontStyle();
                Intrinsics.d(fontStyle3, "<this>");
                int i11 = fontStyle3 == fontStyle2 ? 0 : 1;
                s q10 = AbstractC4694c.q(labelFont.getFontWeight());
                AbstractC3530i p11 = AbstractC4694c.p(labelFont.getFontFamily());
                Integer letterSpacing2 = labelFont.getLetterSpacing();
                long g11 = letterSpacing2 != null ? w.g(letterSpacing2.intValue()) : s8.e.f54855a;
                Integer lineHeight2 = labelFont.getLineHeight();
                d1.M m6 = new d1.M((designTokens == null || (colorTokens2 = designTokens.getColorTokens()) == null) ? M.d(DefaultColors.PRIMARY) : M.d(colorTokens2.getColorPrimary()), g10, q10, new o(i11), p11, g11, 0, lineHeight2 != null ? w.g(lineHeight2.intValue()) : s8.e.f54856b, 0, 16645968);
                long g12 = w.g(footnoteFont.getFontSize());
                FontStyle fontStyle4 = footnoteFont.getFontStyle();
                Intrinsics.d(fontStyle4, "<this>");
                int i12 = fontStyle4 == fontStyle2 ? 0 : 1;
                s q11 = AbstractC4694c.q(footnoteFont.getFontWeight());
                AbstractC3530i p12 = AbstractC4694c.p(footnoteFont.getFontFamily());
                Integer letterSpacing3 = footnoteFont.getLetterSpacing();
                long g13 = letterSpacing3 != null ? w.g(letterSpacing3.intValue()) : s8.e.f54855a;
                Integer lineHeight3 = footnoteFont.getLineHeight();
                d1.M m8 = new d1.M((designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? M.d(DefaultColors.SECONDARY) : M.d(colorTokens.getColorSecondary()), g12, q11, new o(i12), p12, g13, 0, lineHeight3 != null ? w.g(lineHeight3.intValue()) : s8.e.f54856b, 0, 16645968);
                if (designTokens == null || (a2 = utils.toFormShape(designTokens)) == null) {
                    a2 = O.g.a(0);
                }
                return new p8.c(m, m6, m8, a2, new C4566b(M.d(utils.borderColor(designTokens)), M.d(utils.primaryColor(designTokens)), M.d(utils.actionColor(designTokens)), M.d(utils.backgroundColor(designTokens)), M.d(utils.successColor(designTokens))));
            case 4:
                StoredCardInstrument from4 = (StoredCardInstrument) obj;
                Intrinsics.d(from4, "from");
                String bin2 = from4.getBin();
                if (bin2 == null) {
                    return null;
                }
                String str = !StringsKt.G1(bin2) ? bin2 : null;
                if (str == null) {
                    return null;
                }
                String scheme2 = from4.getScheme();
                if (scheme2 == null) {
                    scheme2 = "";
                }
                return new CardMetadata(scheme2, from4.getSchemeLocal(), from4.getCardType(), from4.getCardCategory(), null, from4.getIssuer(), from4.getIssuerCountry(), null, from4.getProductId(), null, from4.getProductType(), null, str, null, null, 27280, null);
            case 5:
                CardMetaDataResponse from5 = (CardMetaDataResponse) obj;
                Intrinsics.d(from5, "from");
                String e02 = za.i.e0(from5.f25659a);
                String str2 = from5.schemeLocal;
                String str3 = from5.cardType;
                String str4 = from5.cardCategory;
                String str5 = from5.f25663e;
                String str6 = from5.f25664f;
                String str7 = from5.issuerCountry;
                String str8 = from5.issuerCountryName;
                String str9 = from5.productId;
                String str10 = from5.subProductId;
                String str11 = from5.productType;
                Boolean bool = from5.regulatedIndicator;
                String str12 = from5.m;
                String str13 = from5.binMax;
                List list = from5.localSchemes;
                if (list != null) {
                    collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
                    arrayList = new ArrayList(collectionSizeOrDefault);
                    for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                        arrayList.add(za.i.e0((String) it.next()));
                    }
                } else {
                    arrayList = null;
                }
                return new CardMetadata(e02, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, bool, str12, str13, arrayList);
            default:
                TokenDetailsResponse from6 = (TokenDetailsResponse) obj;
                Intrinsics.d(from6, "from");
                int expiryMonth2 = from6.getExpiryMonth();
                int expiryYear2 = from6.getExpiryYear();
                String last42 = from6.getLast4();
                String bin3 = from6.getBin();
                String type2 = from6.getType();
                String token2 = from6.getToken();
                String expiresOn2 = from6.getExpiresOn();
                String scheme3 = from6.getScheme();
                String schemeLocal2 = from6.getSchemeLocal();
                String cardType2 = from6.getCardType();
                String cardCategory2 = from6.getCardCategory();
                String issuer2 = from6.getIssuer();
                String issuerCountry2 = from6.getIssuerCountry();
                String productId2 = from6.getProductId();
                String productType2 = from6.getProductType();
                BillingAddressNetworkEntity billingAddress3 = from6.getBillingAddress();
                BillingAddress billingAddress4 = billingAddress3 != null ? new BillingAddress(billingAddress3.getAddressLine1(), billingAddress3.getAddressLine2(), billingAddress3.getCity(), billingAddress3.getState(), billingAddress3.getZip(), billingAddress3.getCountry()) : null;
                PhoneNetworkEntity phone3 = from6.getPhone();
                return new TokenDetails(expiryMonth2, expiryYear2, last42, bin3, type2, token2, expiresOn2, scheme3, schemeLocal2, cardType2, cardCategory2, issuer2, issuerCountry2, productId2, productType2, billingAddress4, phone3 != null ? new Phone(phone3.getCountryCode(), phone3.getNumber()) : null, from6.getName());
        }
    }
}
