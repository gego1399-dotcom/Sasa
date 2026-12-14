package com.checkout.components.core.network.model.request;

import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import com.checkout.components.interfaces.model.BillingAddressNetworkEntity;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ>\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\u0013\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/checkout/components/core/network/model/request/Source;", "", "", "token", "Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "billingAddress", "Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "phone", "", "storeForFutureUse", "<init>", "(Ljava/lang/String;Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Ljava/lang/Boolean;)V", "copy", "(Ljava/lang/String;Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Ljava/lang/Boolean;)Lcom/checkout/components/core/network/model/request/Source;", "a", "Ljava/lang/String;", "getToken", "()Ljava/lang/String;", "getToken$annotations", "()V", "b", "Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "getBillingAddress", "()Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "getBillingAddress$annotations", "c", "Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "getPhone", "()Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "getPhone$annotations", "d", "Ljava/lang/Boolean;", "getStoreForFutureUse", "()Ljava/lang/Boolean;", "getStoreForFutureUse$annotations", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Source {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String token;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final BillingAddressNetworkEntity billingAddress;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final PhoneNetworkEntity phone;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Boolean storeForFutureUse;

    public Source(@InterfaceC0529o(name = "token") String token, @InterfaceC0529o(name = "billing_address") BillingAddressNetworkEntity billingAddressNetworkEntity, @InterfaceC0529o(name = "phone") PhoneNetworkEntity phoneNetworkEntity, @InterfaceC0529o(name = "store_for_future_use") Boolean bool) {
        Intrinsics.d(token, "token");
        this.token = token;
        this.billingAddress = billingAddressNetworkEntity;
        this.phone = phoneNetworkEntity;
        this.storeForFutureUse = bool;
    }

    @InterfaceC0529o(name = "billing_address")
    public static /* synthetic */ void getBillingAddress$annotations() {
    }

    @InterfaceC0529o(name = "phone")
    public static /* synthetic */ void getPhone$annotations() {
    }

    @InterfaceC0529o(name = "store_for_future_use")
    public static /* synthetic */ void getStoreForFutureUse$annotations() {
    }

    @InterfaceC0529o(name = "token")
    public static /* synthetic */ void getToken$annotations() {
    }

    public final Source copy(@InterfaceC0529o(name = "token") String token, @InterfaceC0529o(name = "billing_address") BillingAddressNetworkEntity billingAddress, @InterfaceC0529o(name = "phone") PhoneNetworkEntity phone, @InterfaceC0529o(name = "store_for_future_use") Boolean storeForFutureUse) {
        Intrinsics.d(token, "token");
        return new Source(token, billingAddress, phone, storeForFutureUse);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Source)) {
            return false;
        }
        Source source = (Source) obj;
        return Intrinsics.areEqual(this.token, source.token) && Intrinsics.areEqual(this.billingAddress, source.billingAddress) && Intrinsics.areEqual(this.phone, source.phone) && Intrinsics.areEqual(this.storeForFutureUse, source.storeForFutureUse);
    }

    public final int hashCode() {
        int hashCode = this.token.hashCode() * 31;
        BillingAddressNetworkEntity billingAddressNetworkEntity = this.billingAddress;
        int hashCode2 = (hashCode + (billingAddressNetworkEntity == null ? 0 : billingAddressNetworkEntity.hashCode())) * 31;
        PhoneNetworkEntity phoneNetworkEntity = this.phone;
        int hashCode3 = (hashCode2 + (phoneNetworkEntity == null ? 0 : phoneNetworkEntity.hashCode())) * 31;
        Boolean bool = this.storeForFutureUse;
        return hashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "Source(token=" + this.token + ", billingAddress=" + this.billingAddress + ", phone=" + this.phone + ", storeForFutureUse=" + this.storeForFutureUse + ")";
    }

    public /* synthetic */ Source(String str, BillingAddressNetworkEntity billingAddressNetworkEntity, PhoneNetworkEntity phoneNetworkEntity, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : billingAddressNetworkEntity, (i10 & 4) != 0 ? null : phoneNetworkEntity, (i10 & 8) != 0 ? null : bool);
    }
}
