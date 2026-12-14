package com.checkout.components.interfaces.model.paymentsession;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\b\n\u0002\bK\b\u0087\b\u0018\u00002\u00020\u0001B©\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010%J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010%J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010%J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010%J\u0018\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010'J\u0018\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b/\u0010'J\u0018\u00100\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u0010'J\u0012\u00101\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010%J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u0010%J\u0012\u0010;\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b=\u0010)J\u0012\u0010>\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b>\u0010)J\u0018\u0010?\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b?\u0010'J\u0012\u0010@\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b@\u0010%J\u0012\u0010A\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\bA\u0010BJ´\u0002\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00042\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010!\u001a\u0004\u0018\u00010 HÆ\u0001¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bE\u0010%J\u0010\u0010G\u001a\u00020FHÖ\u0001¢\u0006\u0004\bG\u0010HJ\u001a\u0010J\u001a\u00020\u00062\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bJ\u0010KR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010%R(\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bO\u0010P\u0012\u0004\bR\u0010S\u001a\u0004\bQ\u0010'R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bT\u0010U\u0012\u0004\bW\u0010S\u001a\u0004\bV\u0010)R\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bX\u0010M\u0012\u0004\bZ\u0010S\u001a\u0004\bY\u0010%R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b[\u0010M\u0012\u0004\b]\u0010S\u001a\u0004\b\\\u0010%R\"\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b^\u0010M\u0012\u0004\b`\u0010S\u001a\u0004\b_\u0010%R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\ba\u0010M\u0012\u0004\bc\u0010S\u001a\u0004\bb\u0010%R(\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bd\u0010P\u0012\u0004\bf\u0010S\u001a\u0004\be\u0010'R(\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bg\u0010P\u0012\u0004\bi\u0010S\u001a\u0004\bh\u0010'R(\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bj\u0010P\u0012\u0004\bl\u0010S\u001a\u0004\bk\u0010'R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u00102R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u00104R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bs\u0010t\u0012\u0004\bv\u0010S\u001a\u0004\bu\u00106R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bw\u0010x\u0012\u0004\bz\u0010S\u001a\u0004\by\u00108R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b{\u0010M\u001a\u0004\b|\u0010%R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b}\u0010M\u001a\u0004\b~\u0010%R\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\u000e\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0005\b\u0081\u0001\u0010<R%\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010U\u0012\u0005\b\u0084\u0001\u0010S\u001a\u0005\b\u0083\u0001\u0010)R%\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010U\u0012\u0005\b\u0087\u0001\u0010S\u001a\u0005\b\u0086\u0001\u0010)R!\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010P\u001a\u0005\b\u0089\u0001\u0010'R%\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010M\u0012\u0005\b\u008c\u0001\u0010S\u001a\u0005\b\u008b\u0001\u0010%R&\u0010!\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u0016\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u0012\u0005\b\u0090\u0001\u0010S\u001a\u0005\b\u008f\u0001\u0010B¨\u0006\u0091\u0001"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/PaymentMethod;", "", "", "type", "", "cardSchemes", "", "schemeChoiceEnabled", "storePaymentDetails", "displayName", "countryCode", "currencyCode", "merchantCapabilities", "supportedNetworks", "countryCallingCodes", "Lcom/checkout/components/interfaces/model/paymentsession/Total;", "total", "Lcom/checkout/components/interfaces/model/paymentsession/Merchant;", "merchant", "Lcom/checkout/components/interfaces/model/paymentsession/TransactionInfo;", "transactionInfo", "Lcom/checkout/components/interfaces/model/paymentsession/CardParameters;", "cardParameters", "email", "name", "Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "phone", "captureCvv", "hidePrefilledData", "Lcom/checkout/components/interfaces/model/paymentsession/StoredCardInstrument;", "instruments", "storedCardConsentType", "Lcom/checkout/components/interfaces/model/paymentsession/AuthenticationHints;", "authenticationHints", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/checkout/components/interfaces/model/paymentsession/Total;Lcom/checkout/components/interfaces/model/paymentsession/Merchant;Lcom/checkout/components/interfaces/model/paymentsession/TransactionInfo;Lcom/checkout/components/interfaces/model/paymentsession/CardParameters;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Lcom/checkout/components/interfaces/model/paymentsession/AuthenticationHints;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "()Lcom/checkout/components/interfaces/model/paymentsession/Total;", "component12", "()Lcom/checkout/components/interfaces/model/paymentsession/Merchant;", "component13", "()Lcom/checkout/components/interfaces/model/paymentsession/TransactionInfo;", "component14", "()Lcom/checkout/components/interfaces/model/paymentsession/CardParameters;", "component15", "component16", "component17", "()Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "component18", "component19", "component20", "component21", "component22", "()Lcom/checkout/components/interfaces/model/paymentsession/AuthenticationHints;", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/checkout/components/interfaces/model/paymentsession/Total;Lcom/checkout/components/interfaces/model/paymentsession/Merchant;Lcom/checkout/components/interfaces/model/paymentsession/TransactionInfo;Lcom/checkout/components/interfaces/model/paymentsession/CardParameters;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Lcom/checkout/components/interfaces/model/paymentsession/AuthenticationHints;)Lcom/checkout/components/interfaces/model/paymentsession/PaymentMethod;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getType", "b", "Ljava/util/List;", "getCardSchemes", "getCardSchemes$annotations", "()V", "c", "Ljava/lang/Boolean;", "getSchemeChoiceEnabled", "getSchemeChoiceEnabled$annotations", "d", "getStorePaymentDetails", "getStorePaymentDetails$annotations", "e", "getDisplayName", "getDisplayName$annotations", "f", "getCountryCode", "getCountryCode$annotations", "g", "getCurrencyCode", "getCurrencyCode$annotations", "h", "getMerchantCapabilities", "getMerchantCapabilities$annotations", "i", "getSupportedNetworks", "getSupportedNetworks$annotations", "j", "getCountryCallingCodes", "getCountryCallingCodes$annotations", "k", "Lcom/checkout/components/interfaces/model/paymentsession/Total;", "getTotal", "l", "Lcom/checkout/components/interfaces/model/paymentsession/Merchant;", "getMerchant", "m", "Lcom/checkout/components/interfaces/model/paymentsession/TransactionInfo;", "getTransactionInfo", "getTransactionInfo$annotations", "n", "Lcom/checkout/components/interfaces/model/paymentsession/CardParameters;", "getCardParameters", "getCardParameters$annotations", "o", "getEmail", "p", "getName", "q", "Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "getPhone", "r", "getCaptureCvv", "getCaptureCvv$annotations", "s", "getHidePrefilledData", "getHidePrefilledData$annotations", "t", "getInstruments", "u", "getStoredCardConsentType", "getStoredCardConsentType$annotations", "v", "Lcom/checkout/components/interfaces/model/paymentsession/AuthenticationHints;", "getAuthenticationHints", "getAuthenticationHints$annotations", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PaymentMethod {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String type;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List cardSchemes;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Boolean schemeChoiceEnabled;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String storePaymentDetails;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String displayName;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String countryCode;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String currencyCode;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final List merchantCapabilities;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List supportedNetworks;

    /* renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final List countryCallingCodes;

    /* renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Total total;

    /* renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Merchant merchant;

    /* renamed from: m, reason: from kotlin metadata */
    private final TransactionInfo transactionInfo;

    /* renamed from: n, reason: from kotlin metadata */
    private final CardParameters cardParameters;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final String email;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final PhoneNetworkEntity phone;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Boolean captureCvv;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final Boolean hidePrefilledData;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final List instruments;

    /* renamed from: u, reason: from kotlin metadata */
    private final String storedCardConsentType;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final AuthenticationHints authenticationHints;

    public PaymentMethod(String type, @InterfaceC0529o(name = "card_schemes") List<String> list, @InterfaceC0529o(name = "scheme_choice_enabled") Boolean bool, @InterfaceC0529o(name = "store_payment_details") String str, @InterfaceC0529o(name = "display_name") String str2, @InterfaceC0529o(name = "country_code") String str3, @InterfaceC0529o(name = "currency_code") String str4, @InterfaceC0529o(name = "merchant_capabilities") List<String> list2, @InterfaceC0529o(name = "supported_networks") List<String> list3, @InterfaceC0529o(name = "country_calling_codes") List<String> list4, Total total, Merchant merchant, @InterfaceC0529o(name = "transaction_info") TransactionInfo transactionInfo, @InterfaceC0529o(name = "card_parameters") CardParameters cardParameters, String str5, String str6, PhoneNetworkEntity phoneNetworkEntity, @InterfaceC0529o(name = "capture_cvv") Boolean bool2, @InterfaceC0529o(name = "hide_prefilled_data") Boolean bool3, List<StoredCardInstrument> list5, @InterfaceC0529o(name = "stored_card_consent_type") String str7, @InterfaceC0529o(name = "authentication_hints") AuthenticationHints authenticationHints) {
        Intrinsics.d(type, "type");
        this.type = type;
        this.cardSchemes = list;
        this.schemeChoiceEnabled = bool;
        this.storePaymentDetails = str;
        this.displayName = str2;
        this.countryCode = str3;
        this.currencyCode = str4;
        this.merchantCapabilities = list2;
        this.supportedNetworks = list3;
        this.countryCallingCodes = list4;
        this.total = total;
        this.merchant = merchant;
        this.transactionInfo = transactionInfo;
        this.cardParameters = cardParameters;
        this.email = str5;
        this.name = str6;
        this.phone = phoneNetworkEntity;
        this.captureCvv = bool2;
        this.hidePrefilledData = bool3;
        this.instruments = list5;
        this.storedCardConsentType = str7;
        this.authenticationHints = authenticationHints;
    }

    public static /* synthetic */ PaymentMethod copy$default(PaymentMethod paymentMethod, String str, List list, Boolean bool, String str2, String str3, String str4, String str5, List list2, List list3, List list4, Total total, Merchant merchant, TransactionInfo transactionInfo, CardParameters cardParameters, String str6, String str7, PhoneNetworkEntity phoneNetworkEntity, Boolean bool2, Boolean bool3, List list5, String str8, AuthenticationHints authenticationHints, int i10, Object obj) {
        AuthenticationHints authenticationHints2;
        String str9;
        String str10 = (i10 & 1) != 0 ? paymentMethod.type : str;
        List list6 = (i10 & 2) != 0 ? paymentMethod.cardSchemes : list;
        Boolean bool4 = (i10 & 4) != 0 ? paymentMethod.schemeChoiceEnabled : bool;
        String str11 = (i10 & 8) != 0 ? paymentMethod.storePaymentDetails : str2;
        String str12 = (i10 & 16) != 0 ? paymentMethod.displayName : str3;
        String str13 = (i10 & 32) != 0 ? paymentMethod.countryCode : str4;
        String str14 = (i10 & 64) != 0 ? paymentMethod.currencyCode : str5;
        List list7 = (i10 & 128) != 0 ? paymentMethod.merchantCapabilities : list2;
        List list8 = (i10 & 256) != 0 ? paymentMethod.supportedNetworks : list3;
        List list9 = (i10 & 512) != 0 ? paymentMethod.countryCallingCodes : list4;
        Total total2 = (i10 & 1024) != 0 ? paymentMethod.total : total;
        Merchant merchant2 = (i10 & 2048) != 0 ? paymentMethod.merchant : merchant;
        TransactionInfo transactionInfo2 = (i10 & 4096) != 0 ? paymentMethod.transactionInfo : transactionInfo;
        CardParameters cardParameters2 = (i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? paymentMethod.cardParameters : cardParameters;
        String str15 = str10;
        String str16 = (i10 & 16384) != 0 ? paymentMethod.email : str6;
        String str17 = (i10 & 32768) != 0 ? paymentMethod.name : str7;
        PhoneNetworkEntity phoneNetworkEntity2 = (i10 & 65536) != 0 ? paymentMethod.phone : phoneNetworkEntity;
        Boolean bool5 = (i10 & 131072) != 0 ? paymentMethod.captureCvv : bool2;
        Boolean bool6 = (i10 & 262144) != 0 ? paymentMethod.hidePrefilledData : bool3;
        List list10 = (i10 & 524288) != 0 ? paymentMethod.instruments : list5;
        String str18 = (i10 & 1048576) != 0 ? paymentMethod.storedCardConsentType : str8;
        if ((i10 & 2097152) != 0) {
            str9 = str18;
            authenticationHints2 = paymentMethod.authenticationHints;
        } else {
            authenticationHints2 = authenticationHints;
            str9 = str18;
        }
        return paymentMethod.copy(str15, list6, bool4, str11, str12, str13, str14, list7, list8, list9, total2, merchant2, transactionInfo2, cardParameters2, str16, str17, phoneNetworkEntity2, bool5, bool6, list10, str9, authenticationHints2);
    }

    @InterfaceC0529o(name = "authentication_hints")
    public static /* synthetic */ void getAuthenticationHints$annotations() {
    }

    @InterfaceC0529o(name = "capture_cvv")
    public static /* synthetic */ void getCaptureCvv$annotations() {
    }

    @InterfaceC0529o(name = "card_parameters")
    public static /* synthetic */ void getCardParameters$annotations() {
    }

    @InterfaceC0529o(name = "card_schemes")
    public static /* synthetic */ void getCardSchemes$annotations() {
    }

    @InterfaceC0529o(name = "country_calling_codes")
    public static /* synthetic */ void getCountryCallingCodes$annotations() {
    }

    @InterfaceC0529o(name = "country_code")
    public static /* synthetic */ void getCountryCode$annotations() {
    }

    @InterfaceC0529o(name = "currency_code")
    public static /* synthetic */ void getCurrencyCode$annotations() {
    }

    @InterfaceC0529o(name = "display_name")
    public static /* synthetic */ void getDisplayName$annotations() {
    }

    @InterfaceC0529o(name = "hide_prefilled_data")
    public static /* synthetic */ void getHidePrefilledData$annotations() {
    }

    @InterfaceC0529o(name = "merchant_capabilities")
    public static /* synthetic */ void getMerchantCapabilities$annotations() {
    }

    @InterfaceC0529o(name = "scheme_choice_enabled")
    public static /* synthetic */ void getSchemeChoiceEnabled$annotations() {
    }

    @InterfaceC0529o(name = "store_payment_details")
    public static /* synthetic */ void getStorePaymentDetails$annotations() {
    }

    @InterfaceC0529o(name = "stored_card_consent_type")
    public static /* synthetic */ void getStoredCardConsentType$annotations() {
    }

    @InterfaceC0529o(name = "supported_networks")
    public static /* synthetic */ void getSupportedNetworks$annotations() {
    }

    @InterfaceC0529o(name = "transaction_info")
    public static /* synthetic */ void getTransactionInfo$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final List<String> component10() {
        return this.countryCallingCodes;
    }

    /* renamed from: component11, reason: from getter */
    public final Total getTotal() {
        return this.total;
    }

    /* renamed from: component12, reason: from getter */
    public final Merchant getMerchant() {
        return this.merchant;
    }

    /* renamed from: component13, reason: from getter */
    public final TransactionInfo getTransactionInfo() {
        return this.transactionInfo;
    }

    /* renamed from: component14, reason: from getter */
    public final CardParameters getCardParameters() {
        return this.cardParameters;
    }

    /* renamed from: component15, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: component16, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component17, reason: from getter */
    public final PhoneNetworkEntity getPhone() {
        return this.phone;
    }

    /* renamed from: component18, reason: from getter */
    public final Boolean getCaptureCvv() {
        return this.captureCvv;
    }

    /* renamed from: component19, reason: from getter */
    public final Boolean getHidePrefilledData() {
        return this.hidePrefilledData;
    }

    public final List<String> component2() {
        return this.cardSchemes;
    }

    public final List<StoredCardInstrument> component20() {
        return this.instruments;
    }

    /* renamed from: component21, reason: from getter */
    public final String getStoredCardConsentType() {
        return this.storedCardConsentType;
    }

    /* renamed from: component22, reason: from getter */
    public final AuthenticationHints getAuthenticationHints() {
        return this.authenticationHints;
    }

    /* renamed from: component3, reason: from getter */
    public final Boolean getSchemeChoiceEnabled() {
        return this.schemeChoiceEnabled;
    }

    /* renamed from: component4, reason: from getter */
    public final String getStorePaymentDetails() {
        return this.storePaymentDetails;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final List<String> component8() {
        return this.merchantCapabilities;
    }

    public final List<String> component9() {
        return this.supportedNetworks;
    }

    public final PaymentMethod copy(String type, @InterfaceC0529o(name = "card_schemes") List<String> cardSchemes, @InterfaceC0529o(name = "scheme_choice_enabled") Boolean schemeChoiceEnabled, @InterfaceC0529o(name = "store_payment_details") String storePaymentDetails, @InterfaceC0529o(name = "display_name") String displayName, @InterfaceC0529o(name = "country_code") String countryCode, @InterfaceC0529o(name = "currency_code") String currencyCode, @InterfaceC0529o(name = "merchant_capabilities") List<String> merchantCapabilities, @InterfaceC0529o(name = "supported_networks") List<String> supportedNetworks, @InterfaceC0529o(name = "country_calling_codes") List<String> countryCallingCodes, Total total, Merchant merchant, @InterfaceC0529o(name = "transaction_info") TransactionInfo transactionInfo, @InterfaceC0529o(name = "card_parameters") CardParameters cardParameters, String email, String name, PhoneNetworkEntity phone, @InterfaceC0529o(name = "capture_cvv") Boolean captureCvv, @InterfaceC0529o(name = "hide_prefilled_data") Boolean hidePrefilledData, List<StoredCardInstrument> instruments, @InterfaceC0529o(name = "stored_card_consent_type") String storedCardConsentType, @InterfaceC0529o(name = "authentication_hints") AuthenticationHints authenticationHints) {
        Intrinsics.d(type, "type");
        return new PaymentMethod(type, cardSchemes, schemeChoiceEnabled, storePaymentDetails, displayName, countryCode, currencyCode, merchantCapabilities, supportedNetworks, countryCallingCodes, total, merchant, transactionInfo, cardParameters, email, name, phone, captureCvv, hidePrefilledData, instruments, storedCardConsentType, authenticationHints);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethod)) {
            return false;
        }
        PaymentMethod paymentMethod = (PaymentMethod) other;
        return Intrinsics.areEqual(this.type, paymentMethod.type) && Intrinsics.areEqual(this.cardSchemes, paymentMethod.cardSchemes) && Intrinsics.areEqual(this.schemeChoiceEnabled, paymentMethod.schemeChoiceEnabled) && Intrinsics.areEqual(this.storePaymentDetails, paymentMethod.storePaymentDetails) && Intrinsics.areEqual(this.displayName, paymentMethod.displayName) && Intrinsics.areEqual(this.countryCode, paymentMethod.countryCode) && Intrinsics.areEqual(this.currencyCode, paymentMethod.currencyCode) && Intrinsics.areEqual(this.merchantCapabilities, paymentMethod.merchantCapabilities) && Intrinsics.areEqual(this.supportedNetworks, paymentMethod.supportedNetworks) && Intrinsics.areEqual(this.countryCallingCodes, paymentMethod.countryCallingCodes) && Intrinsics.areEqual(this.total, paymentMethod.total) && Intrinsics.areEqual(this.merchant, paymentMethod.merchant) && Intrinsics.areEqual(this.transactionInfo, paymentMethod.transactionInfo) && Intrinsics.areEqual(this.cardParameters, paymentMethod.cardParameters) && Intrinsics.areEqual(this.email, paymentMethod.email) && Intrinsics.areEqual(this.name, paymentMethod.name) && Intrinsics.areEqual(this.phone, paymentMethod.phone) && Intrinsics.areEqual(this.captureCvv, paymentMethod.captureCvv) && Intrinsics.areEqual(this.hidePrefilledData, paymentMethod.hidePrefilledData) && Intrinsics.areEqual(this.instruments, paymentMethod.instruments) && Intrinsics.areEqual(this.storedCardConsentType, paymentMethod.storedCardConsentType) && Intrinsics.areEqual(this.authenticationHints, paymentMethod.authenticationHints);
    }

    public final AuthenticationHints getAuthenticationHints() {
        return this.authenticationHints;
    }

    public final Boolean getCaptureCvv() {
        return this.captureCvv;
    }

    public final CardParameters getCardParameters() {
        return this.cardParameters;
    }

    public final List<String> getCardSchemes() {
        return this.cardSchemes;
    }

    public final List<String> getCountryCallingCodes() {
        return this.countryCallingCodes;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getEmail() {
        return this.email;
    }

    public final Boolean getHidePrefilledData() {
        return this.hidePrefilledData;
    }

    public final List<StoredCardInstrument> getInstruments() {
        return this.instruments;
    }

    public final Merchant getMerchant() {
        return this.merchant;
    }

    public final List<String> getMerchantCapabilities() {
        return this.merchantCapabilities;
    }

    public final String getName() {
        return this.name;
    }

    public final PhoneNetworkEntity getPhone() {
        return this.phone;
    }

    public final Boolean getSchemeChoiceEnabled() {
        return this.schemeChoiceEnabled;
    }

    public final String getStorePaymentDetails() {
        return this.storePaymentDetails;
    }

    public final String getStoredCardConsentType() {
        return this.storedCardConsentType;
    }

    public final List<String> getSupportedNetworks() {
        return this.supportedNetworks;
    }

    public final Total getTotal() {
        return this.total;
    }

    public final TransactionInfo getTransactionInfo() {
        return this.transactionInfo;
    }

    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        List list = this.cardSchemes;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.schemeChoiceEnabled;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.storePaymentDetails;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.displayName;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.countryCode;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.currencyCode;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List list2 = this.merchantCapabilities;
        int hashCode8 = (hashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.supportedNetworks;
        int hashCode9 = (hashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.countryCallingCodes;
        int hashCode10 = (hashCode9 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Total total = this.total;
        int hashCode11 = (hashCode10 + (total == null ? 0 : total.hashCode())) * 31;
        Merchant merchant = this.merchant;
        int hashCode12 = (hashCode11 + (merchant == null ? 0 : merchant.hashCode())) * 31;
        TransactionInfo transactionInfo = this.transactionInfo;
        int hashCode13 = (hashCode12 + (transactionInfo == null ? 0 : transactionInfo.hashCode())) * 31;
        CardParameters cardParameters = this.cardParameters;
        int hashCode14 = (hashCode13 + (cardParameters == null ? 0 : cardParameters.hashCode())) * 31;
        String str5 = this.email;
        int hashCode15 = (hashCode14 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.name;
        int hashCode16 = (hashCode15 + (str6 == null ? 0 : str6.hashCode())) * 31;
        PhoneNetworkEntity phoneNetworkEntity = this.phone;
        int hashCode17 = (hashCode16 + (phoneNetworkEntity == null ? 0 : phoneNetworkEntity.hashCode())) * 31;
        Boolean bool2 = this.captureCvv;
        int hashCode18 = (hashCode17 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.hidePrefilledData;
        int hashCode19 = (hashCode18 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        List list5 = this.instruments;
        int hashCode20 = (hashCode19 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str7 = this.storedCardConsentType;
        int hashCode21 = (hashCode20 + (str7 == null ? 0 : str7.hashCode())) * 31;
        AuthenticationHints authenticationHints = this.authenticationHints;
        return hashCode21 + (authenticationHints != null ? authenticationHints.hashCode() : 0);
    }

    public final String toString() {
        String str = this.type;
        List list = this.cardSchemes;
        Boolean bool = this.schemeChoiceEnabled;
        String str2 = this.storePaymentDetails;
        String str3 = this.displayName;
        String str4 = this.countryCode;
        String str5 = this.currencyCode;
        List list2 = this.merchantCapabilities;
        List list3 = this.supportedNetworks;
        List list4 = this.countryCallingCodes;
        Total total = this.total;
        Merchant merchant = this.merchant;
        TransactionInfo transactionInfo = this.transactionInfo;
        CardParameters cardParameters = this.cardParameters;
        String str6 = this.email;
        String str7 = this.name;
        PhoneNetworkEntity phoneNetworkEntity = this.phone;
        Boolean bool2 = this.captureCvv;
        Boolean bool3 = this.hidePrefilledData;
        List list5 = this.instruments;
        String str8 = this.storedCardConsentType;
        AuthenticationHints authenticationHints = this.authenticationHints;
        StringBuilder sb2 = new StringBuilder("PaymentMethod(type=");
        sb2.append(str);
        sb2.append(", cardSchemes=");
        sb2.append(list);
        sb2.append(", schemeChoiceEnabled=");
        sb2.append(bool);
        sb2.append(", storePaymentDetails=");
        sb2.append(str2);
        sb2.append(", displayName=");
        B.z(sb2, str3, ", countryCode=", str4, ", currencyCode=");
        sb2.append(str5);
        sb2.append(", merchantCapabilities=");
        sb2.append(list2);
        sb2.append(", supportedNetworks=");
        sb2.append(list3);
        sb2.append(", countryCallingCodes=");
        sb2.append(list4);
        sb2.append(", total=");
        sb2.append(total);
        sb2.append(", merchant=");
        sb2.append(merchant);
        sb2.append(", transactionInfo=");
        sb2.append(transactionInfo);
        sb2.append(", cardParameters=");
        sb2.append(cardParameters);
        sb2.append(", email=");
        B.z(sb2, str6, ", name=", str7, ", phone=");
        sb2.append(phoneNetworkEntity);
        sb2.append(", captureCvv=");
        sb2.append(bool2);
        sb2.append(", hidePrefilledData=");
        sb2.append(bool3);
        sb2.append(", instruments=");
        sb2.append(list5);
        sb2.append(", storedCardConsentType=");
        sb2.append(str8);
        sb2.append(", authenticationHints=");
        sb2.append(authenticationHints);
        sb2.append(")");
        return sb2.toString();
    }

    public /* synthetic */ PaymentMethod(String str, List list, Boolean bool, String str2, String str3, String str4, String str5, List list2, List list3, List list4, Total total, Merchant merchant, TransactionInfo transactionInfo, CardParameters cardParameters, String str6, String str7, PhoneNetworkEntity phoneNetworkEntity, Boolean bool2, Boolean bool3, List list5, String str8, AuthenticationHints authenticationHints, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : bool, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : list2, (i10 & 256) != 0 ? null : list3, (i10 & 512) != 0 ? null : list4, (i10 & 1024) != 0 ? null : total, (i10 & 2048) != 0 ? null : merchant, (i10 & 4096) != 0 ? null : transactionInfo, (i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? null : cardParameters, (i10 & 16384) != 0 ? null : str6, (i10 & 32768) != 0 ? null : str7, (i10 & 65536) != 0 ? null : phoneNetworkEntity, (i10 & 131072) != 0 ? null : bool2, (i10 & 262144) != 0 ? null : bool3, (i10 & 524288) != 0 ? null : list5, (i10 & 1048576) != 0 ? null : str8, (i10 & 2097152) != 0 ? null : authenticationHints);
    }
}
