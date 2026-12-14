package com.checkout.components.rememberme.model;

import Ig.E;
import Ig.M;
import Ig.S;
import Ig.r;
import Ig.w;
import Ig.y;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentContainer;
import io.sentry.protocol.User;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/rememberme/model/GetWalletResponseJsonAdapter;", "LIg/r;", "Lcom/checkout/components/rememberme/model/GetWalletResponse;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GetWalletResponseJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f26366o;

    /* renamed from: p, reason: collision with root package name */
    public final r f26367p;

    /* renamed from: q, reason: collision with root package name */
    public final r f26368q;

    /* renamed from: r, reason: collision with root package name */
    public final r f26369r;

    /* renamed from: s, reason: collision with root package name */
    public final r f26370s;

    public GetWalletResponseJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a(User.JsonKeys.ID, "first_name", "last_name", "email", "phone", "email_verified", "phone_verified", "payment_methods", "shipping_addresses");
        u uVar = u.f50854a;
        this.f26366o = moshi.b(String.class, uVar, User.JsonKeys.ID);
        this.f26367p = moshi.b(PhoneNetworkEntity.class, uVar, "phone");
        this.f26368q = moshi.b(Boolean.TYPE, uVar, "emailVerified");
        this.f26369r = moshi.b(S.f(List.class, PaymentMethod.class), uVar, PaymentMethodSelectionUiComponentContainer.ARG_PAYMENT_METHODS);
        this.f26370s = moshi.b(S.f(List.class, ShippingAddress.class), uVar, "shippingAddresses");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        Boolean bool = null;
        Boolean bool2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        PhoneNetworkEntity phoneNetworkEntity = null;
        List list = null;
        List list2 = null;
        while (true) {
            Boolean bool3 = bool;
            Boolean bool4 = bool2;
            String str5 = str;
            if (!reader.hasNext()) {
                String str6 = str2;
                String str7 = str3;
                reader.F();
                if (bool3 == null) {
                    throw Kg.f.g("emailVerified", "email_verified", reader);
                }
                boolean booleanValue = bool3.booleanValue();
                if (bool4 == null) {
                    throw Kg.f.g("phoneVerified", "phone_verified", reader);
                }
                boolean booleanValue2 = bool4.booleanValue();
                if (list == null) {
                    throw Kg.f.g(PaymentMethodSelectionUiComponentContainer.ARG_PAYMENT_METHODS, "payment_methods", reader);
                }
                if (list2 != null) {
                    return new GetWalletResponse(str5, str6, str7, str4, phoneNetworkEntity, booleanValue, booleanValue2, list, list2);
                }
                throw Kg.f.g("shippingAddresses", "shipping_addresses", reader);
            }
            String str8 = str2;
            int h6 = reader.h(this.n);
            r rVar = this.f26368q;
            String str9 = str3;
            r rVar2 = this.f26366o;
            switch (h6) {
                case -1:
                    reader.j();
                    reader.N();
                    bool = bool3;
                    bool2 = bool4;
                    str2 = str8;
                    str = str5;
                    str3 = str9;
                case 0:
                    str = (String) rVar2.fromJson(reader);
                    bool = bool3;
                    bool2 = bool4;
                    str2 = str8;
                    str3 = str9;
                case 1:
                    str2 = (String) rVar2.fromJson(reader);
                    bool = bool3;
                    bool2 = bool4;
                    str = str5;
                    str3 = str9;
                case 2:
                    str3 = (String) rVar2.fromJson(reader);
                    bool = bool3;
                    bool2 = bool4;
                    str2 = str8;
                    str = str5;
                case 3:
                    str4 = (String) rVar2.fromJson(reader);
                    bool = bool3;
                    bool2 = bool4;
                    str2 = str8;
                    str = str5;
                    str3 = str9;
                case 4:
                    phoneNetworkEntity = (PhoneNetworkEntity) this.f26367p.fromJson(reader);
                    bool = bool3;
                    bool2 = bool4;
                    str2 = str8;
                    str = str5;
                    str3 = str9;
                case 5:
                    bool = (Boolean) rVar.fromJson(reader);
                    if (bool == null) {
                        throw Kg.f.m("emailVerified", "email_verified", reader);
                    }
                    bool2 = bool4;
                    str2 = str8;
                    str = str5;
                    str3 = str9;
                case 6:
                    bool2 = (Boolean) rVar.fromJson(reader);
                    if (bool2 == null) {
                        throw Kg.f.m("phoneVerified", "phone_verified", reader);
                    }
                    bool = bool3;
                    str2 = str8;
                    str = str5;
                    str3 = str9;
                case 7:
                    list = (List) this.f26369r.fromJson(reader);
                    if (list == null) {
                        throw Kg.f.m(PaymentMethodSelectionUiComponentContainer.ARG_PAYMENT_METHODS, "payment_methods", reader);
                    }
                    bool = bool3;
                    bool2 = bool4;
                    str2 = str8;
                    str = str5;
                    str3 = str9;
                case 8:
                    list2 = (List) this.f26370s.fromJson(reader);
                    if (list2 == null) {
                        throw Kg.f.m("shippingAddresses", "shipping_addresses", reader);
                    }
                    bool = bool3;
                    bool2 = bool4;
                    str2 = str8;
                    str = str5;
                    str3 = str9;
                default:
                    bool = bool3;
                    bool2 = bool4;
                    str2 = str8;
                    str = str5;
                    str3 = str9;
            }
        }
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        GetWalletResponse getWalletResponse = (GetWalletResponse) obj;
        Intrinsics.d(writer, "writer");
        if (getWalletResponse == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g(User.JsonKeys.ID);
        String str = getWalletResponse.f26357a;
        r rVar = this.f26366o;
        rVar.toJson(writer, str);
        writer.g("first_name");
        rVar.toJson(writer, getWalletResponse.firstName);
        writer.g("last_name");
        rVar.toJson(writer, getWalletResponse.lastName);
        writer.g("email");
        rVar.toJson(writer, getWalletResponse.f26360d);
        writer.g("phone");
        this.f26367p.toJson(writer, getWalletResponse.f26361e);
        writer.g("email_verified");
        Boolean valueOf = Boolean.valueOf(getWalletResponse.emailVerified);
        r rVar2 = this.f26368q;
        rVar2.toJson(writer, valueOf);
        writer.g("phone_verified");
        rVar2.toJson(writer, Boolean.valueOf(getWalletResponse.phoneVerified));
        writer.g("payment_methods");
        this.f26369r.toJson(writer, getWalletResponse.com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentContainer.ARG_PAYMENT_METHODS java.lang.String);
        writer.g("shipping_addresses");
        this.f26370s.toJson(writer, getWalletResponse.shippingAddresses);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(39, "GeneratedJsonAdapter(GetWalletResponse)");
    }
}
