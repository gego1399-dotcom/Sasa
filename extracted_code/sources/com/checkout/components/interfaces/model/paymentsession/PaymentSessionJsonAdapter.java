package com.checkout.components.interfaces.model.paymentsession;

import Ig.E;
import Ig.M;
import Ig.S;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentContainer;
import io.sentry.protocol.User;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/PaymentSessionJsonAdapter;", "LIg/r;", "Lcom/checkout/components/interfaces/model/paymentsession/PaymentSession;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "", "toString", "()Ljava/lang/String;", "LIg/y;", "reader", "fromJson", "(LIg/y;)Lcom/checkout/components/interfaces/model/paymentsession/PaymentSession;", "LIg/E;", "writer", "value_", "", "toJson", "(LIg/E;Lcom/checkout/components/interfaces/model/paymentsession/PaymentSession;)V", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentSessionJsonAdapter extends r {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final w f26206a;

    /* renamed from: b, reason: collision with root package name */
    private final r f26207b;

    /* renamed from: c, reason: collision with root package name */
    private final r f26208c;

    /* renamed from: d, reason: collision with root package name */
    private final r f26209d;

    /* renamed from: e, reason: collision with root package name */
    private final r f26210e;

    /* renamed from: f, reason: collision with root package name */
    private final r f26211f;

    /* renamed from: g, reason: collision with root package name */
    private final r f26212g;

    /* renamed from: h, reason: collision with root package name */
    private final r f26213h;

    public PaymentSessionJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.f26206a = w.a(User.JsonKeys.ID, "entity_id", "processing_channel_id", "amount", "locale", "currency", "payment_methods", "feature_flags", "experiments", "risk", "links");
        u uVar = u.f50854a;
        this.f26207b = moshi.b(String.class, uVar, User.JsonKeys.ID);
        this.f26208c = moshi.b(Integer.TYPE, uVar, "amount");
        this.f26209d = moshi.b(S.f(List.class, PaymentMethod.class), uVar, PaymentMethodSelectionUiComponentContainer.ARG_PAYMENT_METHODS);
        this.f26210e = moshi.b(S.f(List.class, String.class), uVar, "featureFlags");
        this.f26211f = moshi.b(S.f(Map.class, String.class, String.class), uVar, "experiments");
        this.f26212g = moshi.b(Risk.class, uVar, "risk");
        this.f26213h = moshi.b(Links.class, uVar, "links");
    }

    public final String toString() {
        return AbstractC4307q.f(36, "GeneratedJsonAdapter(PaymentSession)");
    }

    @Override // Ig.r
    public final PaymentSession fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        Integer num = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        List list = null;
        List list2 = null;
        Map map = null;
        Risk risk = null;
        Links links = null;
        while (true) {
            Integer num2 = num;
            String str6 = str;
            String str7 = str2;
            String str8 = str3;
            String str9 = str4;
            String str10 = str5;
            List list3 = list;
            if (!reader.hasNext()) {
                List list4 = list2;
                reader.F();
                if (str6 == null) {
                    throw f.g(User.JsonKeys.ID, User.JsonKeys.ID, reader);
                }
                if (str7 == null) {
                    throw f.g("entityId", "entity_id", reader);
                }
                if (str8 == null) {
                    throw f.g("processingChannelId", "processing_channel_id", reader);
                }
                if (num2 == null) {
                    throw f.g("amount", "amount", reader);
                }
                int intValue = num2.intValue();
                if (str9 == null) {
                    throw f.g("locale", "locale", reader);
                }
                if (str10 == null) {
                    throw f.g("currency", "currency", reader);
                }
                if (list3 != null) {
                    return new PaymentSession(str6, str7, str8, intValue, str9, str10, list3, list4, map, risk, links);
                }
                throw f.g(PaymentMethodSelectionUiComponentContainer.ARG_PAYMENT_METHODS, "payment_methods", reader);
            }
            List list5 = list2;
            switch (reader.h(this.f26206a)) {
                case -1:
                    reader.j();
                    reader.N();
                    num = num2;
                    list2 = list5;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    list = list3;
                case 0:
                    str = (String) this.f26207b.fromJson(reader);
                    if (str == null) {
                        throw f.m(User.JsonKeys.ID, User.JsonKeys.ID, reader);
                    }
                    num = num2;
                    list2 = list5;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    list = list3;
                case 1:
                    str2 = (String) this.f26207b.fromJson(reader);
                    if (str2 == null) {
                        throw f.m("entityId", "entity_id", reader);
                    }
                    num = num2;
                    list2 = list5;
                    str = str6;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    list = list3;
                case 2:
                    str3 = (String) this.f26207b.fromJson(reader);
                    if (str3 == null) {
                        throw f.m("processingChannelId", "processing_channel_id", reader);
                    }
                    num = num2;
                    list2 = list5;
                    str = str6;
                    str2 = str7;
                    str4 = str9;
                    str5 = str10;
                    list = list3;
                case 3:
                    num = (Integer) this.f26208c.fromJson(reader);
                    if (num == null) {
                        throw f.m("amount", "amount", reader);
                    }
                    list2 = list5;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    list = list3;
                case 4:
                    str4 = (String) this.f26207b.fromJson(reader);
                    if (str4 == null) {
                        throw f.m("locale", "locale", reader);
                    }
                    num = num2;
                    list2 = list5;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str5 = str10;
                    list = list3;
                case 5:
                    str5 = (String) this.f26207b.fromJson(reader);
                    if (str5 == null) {
                        throw f.m("currency", "currency", reader);
                    }
                    num = num2;
                    list2 = list5;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    list = list3;
                case 6:
                    list = (List) this.f26209d.fromJson(reader);
                    if (list == null) {
                        throw f.m(PaymentMethodSelectionUiComponentContainer.ARG_PAYMENT_METHODS, "payment_methods", reader);
                    }
                    num = num2;
                    list2 = list5;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                case 7:
                    list2 = (List) this.f26210e.fromJson(reader);
                    num = num2;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    list = list3;
                case 8:
                    map = (Map) this.f26211f.fromJson(reader);
                    num = num2;
                    list2 = list5;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    list = list3;
                case 9:
                    risk = (Risk) this.f26212g.fromJson(reader);
                    num = num2;
                    list2 = list5;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    list = list3;
                case 10:
                    links = (Links) this.f26213h.fromJson(reader);
                    num = num2;
                    list2 = list5;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    list = list3;
                default:
                    num = num2;
                    list2 = list5;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    list = list3;
            }
        }
    }

    @Override // Ig.r
    public final void toJson(E writer, PaymentSession value_) {
        Intrinsics.d(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g(User.JsonKeys.ID);
        this.f26207b.toJson(writer, value_.getId());
        writer.g("entity_id");
        this.f26207b.toJson(writer, value_.getEntityId());
        writer.g("processing_channel_id");
        this.f26207b.toJson(writer, value_.getProcessingChannelId());
        writer.g("amount");
        this.f26208c.toJson(writer, Integer.valueOf(value_.getAmount()));
        writer.g("locale");
        this.f26207b.toJson(writer, value_.getLocale());
        writer.g("currency");
        this.f26207b.toJson(writer, value_.getCurrency());
        writer.g("payment_methods");
        this.f26209d.toJson(writer, value_.getPaymentMethods());
        writer.g("feature_flags");
        this.f26210e.toJson(writer, value_.getFeatureFlags());
        writer.g("experiments");
        this.f26211f.toJson(writer, value_.getExperiments());
        writer.g("risk");
        this.f26212g.toJson(writer, value_.getRisk());
        writer.g("links");
        this.f26213h.toJson(writer, value_.getLinks());
        writer.e();
    }
}
