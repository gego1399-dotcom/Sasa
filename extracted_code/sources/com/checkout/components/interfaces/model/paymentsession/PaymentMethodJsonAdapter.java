package com.checkout.components.interfaces.model.paymentsession;

import Ig.E;
import Ig.M;
import Ig.S;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import java.lang.reflect.Constructor;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/PaymentMethodJsonAdapter;", "LIg/r;", "Lcom/checkout/components/interfaces/model/paymentsession/PaymentMethod;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "", "toString", "()Ljava/lang/String;", "LIg/y;", "reader", "fromJson", "(LIg/y;)Lcom/checkout/components/interfaces/model/paymentsession/PaymentMethod;", "LIg/E;", "writer", "value_", "", "toJson", "(LIg/E;Lcom/checkout/components/interfaces/model/paymentsession/PaymentMethod;)V", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentMethodJsonAdapter extends r {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final w f26183a;

    /* renamed from: b, reason: collision with root package name */
    private final r f26184b;

    /* renamed from: c, reason: collision with root package name */
    private final r f26185c;

    /* renamed from: d, reason: collision with root package name */
    private final r f26186d;

    /* renamed from: e, reason: collision with root package name */
    private final r f26187e;

    /* renamed from: f, reason: collision with root package name */
    private final r f26188f;

    /* renamed from: g, reason: collision with root package name */
    private final r f26189g;

    /* renamed from: h, reason: collision with root package name */
    private final r f26190h;

    /* renamed from: i, reason: collision with root package name */
    private final r f26191i;

    /* renamed from: j, reason: collision with root package name */
    private final r f26192j;

    /* renamed from: k, reason: collision with root package name */
    private final r f26193k;

    /* renamed from: l, reason: collision with root package name */
    private final r f26194l;
    private volatile Constructor m;

    public PaymentMethodJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.f26183a = w.a("type", "card_schemes", "scheme_choice_enabled", "store_payment_details", "display_name", "country_code", "currency_code", "merchant_capabilities", "supported_networks", "country_calling_codes", "total", "merchant", "transaction_info", "card_parameters", "email", "name", "phone", "capture_cvv", "hide_prefilled_data", "instruments", "stored_card_consent_type", "authentication_hints");
        u uVar = u.f50854a;
        this.f26184b = moshi.b(String.class, uVar, "type");
        this.f26185c = moshi.b(S.f(List.class, String.class), uVar, "cardSchemes");
        this.f26186d = moshi.b(Boolean.class, uVar, "schemeChoiceEnabled");
        this.f26187e = moshi.b(String.class, uVar, "storePaymentDetails");
        this.f26188f = moshi.b(Total.class, uVar, "total");
        this.f26189g = moshi.b(Merchant.class, uVar, "merchant");
        this.f26190h = moshi.b(TransactionInfo.class, uVar, "transactionInfo");
        this.f26191i = moshi.b(CardParameters.class, uVar, "cardParameters");
        this.f26192j = moshi.b(PhoneNetworkEntity.class, uVar, "phone");
        this.f26193k = moshi.b(S.f(List.class, StoredCardInstrument.class), uVar, "instruments");
        this.f26194l = moshi.b(AuthenticationHints.class, uVar, "authenticationHints");
    }

    public final String toString() {
        return AbstractC4307q.f(35, "GeneratedJsonAdapter(PaymentMethod)");
    }

    @Override // Ig.r
    public final PaymentMethod fromJson(y reader) {
        int i10;
        int i11;
        Intrinsics.d(reader, "reader");
        reader.D();
        int i12 = -1;
        String str = null;
        List list = null;
        Boolean bool = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        Total total = null;
        Merchant merchant = null;
        TransactionInfo transactionInfo = null;
        CardParameters cardParameters = null;
        String str6 = null;
        String str7 = null;
        PhoneNetworkEntity phoneNetworkEntity = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        List list5 = null;
        String str8 = null;
        AuthenticationHints authenticationHints = null;
        while (reader.hasNext()) {
            switch (reader.h(this.f26183a)) {
                case -1:
                    reader.j();
                    reader.N();
                    continue;
                case 0:
                    str = (String) this.f26184b.fromJson(reader);
                    if (str == null) {
                        throw f.m("type", "type", reader);
                    }
                    continue;
                case 1:
                    i11 = -3;
                    list = (List) this.f26185c.fromJson(reader);
                    break;
                case 2:
                    i11 = -5;
                    bool = (Boolean) this.f26186d.fromJson(reader);
                    break;
                case 3:
                    i11 = -9;
                    str2 = (String) this.f26187e.fromJson(reader);
                    break;
                case 4:
                    i11 = -17;
                    str3 = (String) this.f26187e.fromJson(reader);
                    break;
                case 5:
                    i11 = -33;
                    str4 = (String) this.f26187e.fromJson(reader);
                    break;
                case 6:
                    i11 = -65;
                    str5 = (String) this.f26187e.fromJson(reader);
                    break;
                case 7:
                    i11 = -129;
                    list2 = (List) this.f26185c.fromJson(reader);
                    break;
                case 8:
                    i11 = -257;
                    list3 = (List) this.f26185c.fromJson(reader);
                    break;
                case 9:
                    i11 = -513;
                    list4 = (List) this.f26185c.fromJson(reader);
                    break;
                case 10:
                    i11 = -1025;
                    total = (Total) this.f26188f.fromJson(reader);
                    break;
                case 11:
                    i11 = -2049;
                    merchant = (Merchant) this.f26189g.fromJson(reader);
                    break;
                case 12:
                    i11 = -4097;
                    transactionInfo = (TransactionInfo) this.f26190h.fromJson(reader);
                    break;
                case 13:
                    i11 = -8193;
                    cardParameters = (CardParameters) this.f26191i.fromJson(reader);
                    break;
                case 14:
                    i11 = -16385;
                    str6 = (String) this.f26187e.fromJson(reader);
                    break;
                case 15:
                    i11 = -32769;
                    str7 = (String) this.f26187e.fromJson(reader);
                    break;
                case 16:
                    i11 = -65537;
                    phoneNetworkEntity = (PhoneNetworkEntity) this.f26192j.fromJson(reader);
                    break;
                case 17:
                    i11 = -131073;
                    bool2 = (Boolean) this.f26186d.fromJson(reader);
                    break;
                case 18:
                    i11 = -262145;
                    bool3 = (Boolean) this.f26186d.fromJson(reader);
                    break;
                case 19:
                    i11 = -524289;
                    list5 = (List) this.f26193k.fromJson(reader);
                    break;
                case 20:
                    i11 = -1048577;
                    str8 = (String) this.f26187e.fromJson(reader);
                    break;
                case 21:
                    i11 = -2097153;
                    authenticationHints = (AuthenticationHints) this.f26194l.fromJson(reader);
                    break;
            }
            i12 &= i11;
        }
        reader.F();
        if (i12 == -4194303) {
            List list6 = list3;
            List list7 = list2;
            String str9 = str5;
            String str10 = str4;
            String str11 = str3;
            String str12 = str2;
            Boolean bool4 = bool;
            List list8 = list;
            String str13 = str;
            if (str13 != null) {
                return new PaymentMethod(str13, list8, bool4, str12, str11, str10, str9, list7, list6, list4, total, merchant, transactionInfo, cardParameters, str6, str7, phoneNetworkEntity, bool2, bool3, list5, str8, authenticationHints);
            }
            throw f.g("type", "type", reader);
        }
        List list9 = list3;
        List list10 = list2;
        String str14 = str5;
        String str15 = str4;
        String str16 = str3;
        String str17 = str2;
        Boolean bool5 = bool;
        List list11 = list;
        String str18 = str;
        Constructor constructor = this.m;
        if (constructor == null) {
            i10 = i12;
            constructor = PaymentMethod.class.getDeclaredConstructor(String.class, List.class, Boolean.class, String.class, String.class, String.class, String.class, List.class, List.class, List.class, Total.class, Merchant.class, TransactionInfo.class, CardParameters.class, String.class, String.class, PhoneNetworkEntity.class, Boolean.class, Boolean.class, List.class, String.class, AuthenticationHints.class, Integer.TYPE, f.f9238c);
            this.m = constructor;
            Intrinsics.c(constructor, "also(...)");
        } else {
            i10 = i12;
        }
        Constructor constructor2 = constructor;
        if (str18 == null) {
            throw f.g("type", "type", reader);
        }
        Object newInstance = constructor2.newInstance(str18, list11, bool5, str17, str16, str15, str14, list10, list9, list4, total, merchant, transactionInfo, cardParameters, str6, str7, phoneNetworkEntity, bool2, bool3, list5, str8, authenticationHints, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (PaymentMethod) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, PaymentMethod value_) {
        Intrinsics.d(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("type");
        this.f26184b.toJson(writer, value_.getType());
        writer.g("card_schemes");
        this.f26185c.toJson(writer, value_.getCardSchemes());
        writer.g("scheme_choice_enabled");
        this.f26186d.toJson(writer, value_.getSchemeChoiceEnabled());
        writer.g("store_payment_details");
        this.f26187e.toJson(writer, value_.getStorePaymentDetails());
        writer.g("display_name");
        this.f26187e.toJson(writer, value_.getDisplayName());
        writer.g("country_code");
        this.f26187e.toJson(writer, value_.getCountryCode());
        writer.g("currency_code");
        this.f26187e.toJson(writer, value_.getCurrencyCode());
        writer.g("merchant_capabilities");
        this.f26185c.toJson(writer, value_.getMerchantCapabilities());
        writer.g("supported_networks");
        this.f26185c.toJson(writer, value_.getSupportedNetworks());
        writer.g("country_calling_codes");
        this.f26185c.toJson(writer, value_.getCountryCallingCodes());
        writer.g("total");
        this.f26188f.toJson(writer, value_.getTotal());
        writer.g("merchant");
        this.f26189g.toJson(writer, value_.getMerchant());
        writer.g("transaction_info");
        this.f26190h.toJson(writer, value_.getTransactionInfo());
        writer.g("card_parameters");
        this.f26191i.toJson(writer, value_.getCardParameters());
        writer.g("email");
        this.f26187e.toJson(writer, value_.getEmail());
        writer.g("name");
        this.f26187e.toJson(writer, value_.getName());
        writer.g("phone");
        this.f26192j.toJson(writer, value_.getPhone());
        writer.g("capture_cvv");
        this.f26186d.toJson(writer, value_.getCaptureCvv());
        writer.g("hide_prefilled_data");
        this.f26186d.toJson(writer, value_.getHidePrefilledData());
        writer.g("instruments");
        this.f26193k.toJson(writer, value_.getInstruments());
        writer.g("stored_card_consent_type");
        this.f26187e.toJson(writer, value_.getStoredCardConsentType());
        writer.g("authentication_hints");
        this.f26194l.toJson(writer, value_.getAuthenticationHints());
        writer.e();
    }
}
