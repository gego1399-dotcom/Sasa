package com.checkout.components.rememberme.model;

import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import com.checkout.components.interfaces.model.BillingAddressNetworkEntity;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ@\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/checkout/components/rememberme/model/BillingAddress;", "", "", "firstName", "lastName", "Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "phone", "Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "address", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;)Lcom/checkout/components/rememberme/model/BillingAddress;", "a", "Ljava/lang/String;", "getFirstName", "()Ljava/lang/String;", "getFirstName$annotations", "()V", "b", "getLastName", "getLastName$annotations", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BillingAddress {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String firstName;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String lastName;

    /* renamed from: c, reason: collision with root package name */
    public final PhoneNetworkEntity f26335c;

    /* renamed from: d, reason: collision with root package name */
    public final BillingAddressNetworkEntity f26336d;

    public BillingAddress(@InterfaceC0529o(name = "first_name") String str, @InterfaceC0529o(name = "last_name") String str2, PhoneNetworkEntity phoneNetworkEntity, BillingAddressNetworkEntity billingAddressNetworkEntity) {
        this.firstName = str;
        this.lastName = str2;
        this.f26335c = phoneNetworkEntity;
        this.f26336d = billingAddressNetworkEntity;
    }

    @InterfaceC0529o(name = "first_name")
    public static /* synthetic */ void getFirstName$annotations() {
    }

    @InterfaceC0529o(name = "last_name")
    public static /* synthetic */ void getLastName$annotations() {
    }

    public final BillingAddress copy(@InterfaceC0529o(name = "first_name") String firstName, @InterfaceC0529o(name = "last_name") String lastName, PhoneNetworkEntity phone, BillingAddressNetworkEntity address) {
        return new BillingAddress(firstName, lastName, phone, address);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BillingAddress)) {
            return false;
        }
        BillingAddress billingAddress = (BillingAddress) obj;
        return Intrinsics.areEqual(this.firstName, billingAddress.firstName) && Intrinsics.areEqual(this.lastName, billingAddress.lastName) && Intrinsics.areEqual(this.f26335c, billingAddress.f26335c) && Intrinsics.areEqual(this.f26336d, billingAddress.f26336d);
    }

    public final int hashCode() {
        String str = this.firstName;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lastName;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PhoneNetworkEntity phoneNetworkEntity = this.f26335c;
        int hashCode3 = (hashCode2 + (phoneNetworkEntity == null ? 0 : phoneNetworkEntity.hashCode())) * 31;
        BillingAddressNetworkEntity billingAddressNetworkEntity = this.f26336d;
        return hashCode3 + (billingAddressNetworkEntity != null ? billingAddressNetworkEntity.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("BillingAddress(firstName=", this.firstName, ", lastName=", this.lastName, ", phone=");
        p10.append(this.f26335c);
        p10.append(", address=");
        p10.append(this.f26336d);
        p10.append(")");
        return p10.toString();
    }
}
