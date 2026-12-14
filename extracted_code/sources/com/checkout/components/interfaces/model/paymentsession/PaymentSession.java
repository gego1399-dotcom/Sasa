package com.checkout.components.interfaces.model.paymentsession;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import android.support.v4.media.session.a;
import com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentContainer;
import io.sentry.protocol.User;
import j0.f;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0010\b\u0001\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u001e\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b%\u0010&J\u009e\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\u000e\b\u0003\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u0017J\u0010\u0010*\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b*\u0010\u001bJ\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0017R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u00100\u0012\u0004\b4\u00105\u001a\u0004\b3\u0010\u0017R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u00100\u0012\u0004\b8\u00105\u001a\u0004\b7\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u00100\u001a\u0004\b=\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u00100\u001a\u0004\b?\u0010\u0017R&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b@\u0010A\u0012\u0004\bC\u00105\u001a\u0004\bB\u0010\u001fR(\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010A\u0012\u0004\bF\u00105\u001a\u0004\bE\u0010\u001fR%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010\"R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010$R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010&¨\u0006P"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/PaymentSession;", "", "", User.JsonKeys.ID, "entityId", "processingChannelId", "", "amount", "locale", "currency", "", "Lcom/checkout/components/interfaces/model/paymentsession/PaymentMethod;", PaymentMethodSelectionUiComponentContainer.ARG_PAYMENT_METHODS, "featureFlags", "", "experiments", "Lcom/checkout/components/interfaces/model/paymentsession/Risk;", "risk", "Lcom/checkout/components/interfaces/model/paymentsession/Links;", "links", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/checkout/components/interfaces/model/paymentsession/Risk;Lcom/checkout/components/interfaces/model/paymentsession/Links;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "component6", "component7", "()Ljava/util/List;", "component8", "component9", "()Ljava/util/Map;", "component10", "()Lcom/checkout/components/interfaces/model/paymentsession/Risk;", "component11", "()Lcom/checkout/components/interfaces/model/paymentsession/Links;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/checkout/components/interfaces/model/paymentsession/Risk;Lcom/checkout/components/interfaces/model/paymentsession/Links;)Lcom/checkout/components/interfaces/model/paymentsession/PaymentSession;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "b", "getEntityId", "getEntityId$annotations", "()V", "c", "getProcessingChannelId", "getProcessingChannelId$annotations", "d", "I", "getAmount", "e", "getLocale", "f", "getCurrency", "g", "Ljava/util/List;", "getPaymentMethods", "getPaymentMethods$annotations", "h", "getFeatureFlags", "getFeatureFlags$annotations", "i", "Ljava/util/Map;", "getExperiments", "j", "Lcom/checkout/components/interfaces/model/paymentsession/Risk;", "getRisk", "k", "Lcom/checkout/components/interfaces/model/paymentsession/Links;", "getLinks", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PaymentSession {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String id;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String entityId;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String processingChannelId;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int amount;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String locale;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String currency;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List paymentMethods;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final List featureFlags;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Map experiments;

    /* renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Risk risk;

    /* renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Links links;

    public PaymentSession(String id2, @InterfaceC0529o(name = "entity_id") String entityId, @InterfaceC0529o(name = "processing_channel_id") String processingChannelId, int i10, String locale, String currency, @InterfaceC0529o(name = "payment_methods") List<PaymentMethod> paymentMethods, @InterfaceC0529o(name = "feature_flags") List<String> list, Map<String, String> map, Risk risk, Links links) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(entityId, "entityId");
        Intrinsics.d(processingChannelId, "processingChannelId");
        Intrinsics.d(locale, "locale");
        Intrinsics.d(currency, "currency");
        Intrinsics.d(paymentMethods, "paymentMethods");
        this.id = id2;
        this.entityId = entityId;
        this.processingChannelId = processingChannelId;
        this.amount = i10;
        this.locale = locale;
        this.currency = currency;
        this.paymentMethods = paymentMethods;
        this.featureFlags = list;
        this.experiments = map;
        this.risk = risk;
        this.links = links;
    }

    public static /* synthetic */ PaymentSession copy$default(PaymentSession paymentSession, String str, String str2, String str3, int i10, String str4, String str5, List list, List list2, Map map, Risk risk, Links links, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = paymentSession.id;
        }
        if ((i11 & 2) != 0) {
            str2 = paymentSession.entityId;
        }
        if ((i11 & 4) != 0) {
            str3 = paymentSession.processingChannelId;
        }
        if ((i11 & 8) != 0) {
            i10 = paymentSession.amount;
        }
        if ((i11 & 16) != 0) {
            str4 = paymentSession.locale;
        }
        if ((i11 & 32) != 0) {
            str5 = paymentSession.currency;
        }
        if ((i11 & 64) != 0) {
            list = paymentSession.paymentMethods;
        }
        if ((i11 & 128) != 0) {
            list2 = paymentSession.featureFlags;
        }
        if ((i11 & 256) != 0) {
            map = paymentSession.experiments;
        }
        if ((i11 & 512) != 0) {
            risk = paymentSession.risk;
        }
        if ((i11 & 1024) != 0) {
            links = paymentSession.links;
        }
        Risk risk2 = risk;
        Links links2 = links;
        List list3 = list2;
        Map map2 = map;
        String str6 = str5;
        List list4 = list;
        String str7 = str4;
        String str8 = str3;
        return paymentSession.copy(str, str2, str8, i10, str7, str6, list4, list3, map2, risk2, links2);
    }

    @InterfaceC0529o(name = "entity_id")
    public static /* synthetic */ void getEntityId$annotations() {
    }

    @InterfaceC0529o(name = "feature_flags")
    public static /* synthetic */ void getFeatureFlags$annotations() {
    }

    @InterfaceC0529o(name = "payment_methods")
    public static /* synthetic */ void getPaymentMethods$annotations() {
    }

    @InterfaceC0529o(name = "processing_channel_id")
    public static /* synthetic */ void getProcessingChannelId$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final Risk getRisk() {
        return this.risk;
    }

    /* renamed from: component11, reason: from getter */
    public final Links getLinks() {
        return this.links;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getProcessingChannelId() {
        return this.processingChannelId;
    }

    /* renamed from: component4, reason: from getter */
    public final int getAmount() {
        return this.amount;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    public final List<PaymentMethod> component7() {
        return this.paymentMethods;
    }

    public final List<String> component8() {
        return this.featureFlags;
    }

    public final Map<String, String> component9() {
        return this.experiments;
    }

    public final PaymentSession copy(String id2, @InterfaceC0529o(name = "entity_id") String entityId, @InterfaceC0529o(name = "processing_channel_id") String processingChannelId, int amount, String locale, String currency, @InterfaceC0529o(name = "payment_methods") List<PaymentMethod> paymentMethods, @InterfaceC0529o(name = "feature_flags") List<String> featureFlags, Map<String, String> experiments, Risk risk, Links links) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(entityId, "entityId");
        Intrinsics.d(processingChannelId, "processingChannelId");
        Intrinsics.d(locale, "locale");
        Intrinsics.d(currency, "currency");
        Intrinsics.d(paymentMethods, "paymentMethods");
        return new PaymentSession(id2, entityId, processingChannelId, amount, locale, currency, paymentMethods, featureFlags, experiments, risk, links);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSession)) {
            return false;
        }
        PaymentSession paymentSession = (PaymentSession) other;
        return Intrinsics.areEqual(this.id, paymentSession.id) && Intrinsics.areEqual(this.entityId, paymentSession.entityId) && Intrinsics.areEqual(this.processingChannelId, paymentSession.processingChannelId) && this.amount == paymentSession.amount && Intrinsics.areEqual(this.locale, paymentSession.locale) && Intrinsics.areEqual(this.currency, paymentSession.currency) && Intrinsics.areEqual(this.paymentMethods, paymentSession.paymentMethods) && Intrinsics.areEqual(this.featureFlags, paymentSession.featureFlags) && Intrinsics.areEqual(this.experiments, paymentSession.experiments) && Intrinsics.areEqual(this.risk, paymentSession.risk) && Intrinsics.areEqual(this.links, paymentSession.links);
    }

    public final int getAmount() {
        return this.amount;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getEntityId() {
        return this.entityId;
    }

    public final Map<String, String> getExperiments() {
        return this.experiments;
    }

    public final List<String> getFeatureFlags() {
        return this.featureFlags;
    }

    public final String getId() {
        return this.id;
    }

    public final Links getLinks() {
        return this.links;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final List<PaymentMethod> getPaymentMethods() {
        return this.paymentMethods;
    }

    public final String getProcessingChannelId() {
        return this.processingChannelId;
    }

    public final Risk getRisk() {
        return this.risk;
    }

    public final int hashCode() {
        int g8 = B.g(a.e(this.currency, a.e(this.locale, B.e(this.amount, a.e(this.processingChannelId, a.e(this.entityId, this.id.hashCode() * 31)), 31))), 31, this.paymentMethods);
        List list = this.featureFlags;
        int hashCode = (g8 + (list == null ? 0 : list.hashCode())) * 31;
        Map map = this.experiments;
        int hashCode2 = (hashCode + (map == null ? 0 : map.hashCode())) * 31;
        Risk risk = this.risk;
        int hashCode3 = (hashCode2 + (risk == null ? 0 : risk.hashCode())) * 31;
        Links links = this.links;
        return hashCode3 + (links != null ? links.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.entityId;
        String str3 = this.processingChannelId;
        int i10 = this.amount;
        String str4 = this.locale;
        String str5 = this.currency;
        List list = this.paymentMethods;
        List list2 = this.featureFlags;
        Map map = this.experiments;
        Risk risk = this.risk;
        Links links = this.links;
        StringBuilder p10 = f.p("PaymentSession(id=", str, ", entityId=", str2, ", processingChannelId=");
        p10.append(str3);
        p10.append(", amount=");
        p10.append(i10);
        p10.append(", locale=");
        B.z(p10, str4, ", currency=", str5, ", paymentMethods=");
        p10.append(list);
        p10.append(", featureFlags=");
        p10.append(list2);
        p10.append(", experiments=");
        p10.append(map);
        p10.append(", risk=");
        p10.append(risk);
        p10.append(", links=");
        p10.append(links);
        p10.append(")");
        return p10.toString();
    }
}
