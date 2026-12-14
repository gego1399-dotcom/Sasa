package com.checkout.components.rememberme.model;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import Rh.C;
import com.checkout.components.interfaces.model.BillingAddressNetworkEntity;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import h1.AbstractC3533l;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJX\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0003\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u0012\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0018\u0010\u0014R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u0012\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001b\u0010\u0014R \u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b \u0010\u0016\u001a\u0004\b\f\u0010\u001f¨\u0006!"}, d2 = {"Lcom/checkout/components/rememberme/model/ShippingAddress;", "", "", User.JsonKeys.ID, "firstName", "lastName", "companyName", "Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "phone", "Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "address", "", "isDefaultShippingAddress", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;Z)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;Z)Lcom/checkout/components/rememberme/model/ShippingAddress;", "b", "Ljava/lang/String;", "getFirstName", "()Ljava/lang/String;", "getFirstName$annotations", "()V", "c", "getLastName", "getLastName$annotations", "d", "getCompanyName", "getCompanyName$annotations", "g", "Z", "()Z", "isDefaultShippingAddress$annotations", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ShippingAddress {

    /* renamed from: a, reason: collision with root package name */
    public final String f26385a;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String firstName;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final String lastName;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String companyName;

    /* renamed from: e, reason: collision with root package name */
    public final PhoneNetworkEntity f26389e;

    /* renamed from: f, reason: collision with root package name */
    public final BillingAddressNetworkEntity f26390f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final boolean isDefaultShippingAddress;

    public ShippingAddress(String id2, @InterfaceC0529o(name = "first_name") String firstName, @InterfaceC0529o(name = "last_name") String lastName, @InterfaceC0529o(name = "company_name") String str, PhoneNetworkEntity phone, BillingAddressNetworkEntity address, @InterfaceC0529o(name = "is_default_shipping_address") boolean z5) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(firstName, "firstName");
        Intrinsics.d(lastName, "lastName");
        Intrinsics.d(phone, "phone");
        Intrinsics.d(address, "address");
        this.f26385a = id2;
        this.firstName = firstName;
        this.lastName = lastName;
        this.companyName = str;
        this.f26389e = phone;
        this.f26390f = address;
        this.isDefaultShippingAddress = z5;
    }

    @InterfaceC0529o(name = "company_name")
    public static /* synthetic */ void getCompanyName$annotations() {
    }

    @InterfaceC0529o(name = "first_name")
    public static /* synthetic */ void getFirstName$annotations() {
    }

    @InterfaceC0529o(name = "last_name")
    public static /* synthetic */ void getLastName$annotations() {
    }

    @InterfaceC0529o(name = "is_default_shipping_address")
    public static /* synthetic */ void isDefaultShippingAddress$annotations() {
    }

    public final ShippingAddress copy(String id2, @InterfaceC0529o(name = "first_name") String firstName, @InterfaceC0529o(name = "last_name") String lastName, @InterfaceC0529o(name = "company_name") String companyName, PhoneNetworkEntity phone, BillingAddressNetworkEntity address, @InterfaceC0529o(name = "is_default_shipping_address") boolean isDefaultShippingAddress) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(firstName, "firstName");
        Intrinsics.d(lastName, "lastName");
        Intrinsics.d(phone, "phone");
        Intrinsics.d(address, "address");
        return new ShippingAddress(id2, firstName, lastName, companyName, phone, address, isDefaultShippingAddress);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShippingAddress)) {
            return false;
        }
        ShippingAddress shippingAddress = (ShippingAddress) obj;
        return Intrinsics.areEqual(this.f26385a, shippingAddress.f26385a) && Intrinsics.areEqual(this.firstName, shippingAddress.firstName) && Intrinsics.areEqual(this.lastName, shippingAddress.lastName) && Intrinsics.areEqual(this.companyName, shippingAddress.companyName) && Intrinsics.areEqual(this.f26389e, shippingAddress.f26389e) && Intrinsics.areEqual(this.f26390f, shippingAddress.f26390f) && this.isDefaultShippingAddress == shippingAddress.isDefaultShippingAddress;
    }

    public final int hashCode() {
        int e10 = C.e(C.e(this.f26385a.hashCode() * 31, 31, this.firstName), 31, this.lastName);
        String str = this.companyName;
        return Boolean.hashCode(this.isDefaultShippingAddress) + ((this.f26390f.hashCode() + ((this.f26389e.hashCode() + ((e10 + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("ShippingAddress(id=", this.f26385a, ", firstName=", this.firstName, ", lastName=");
        B.z(p10, this.lastName, ", companyName=", this.companyName, ", phone=");
        p10.append(this.f26389e);
        p10.append(", address=");
        p10.append(this.f26390f);
        p10.append(", isDefaultShippingAddress=");
        return AbstractC3533l.l(p10, this.isDefaultShippingAddress, ")");
    }
}
