package com.checkout.components.card.operations.tokenisation.network.model;

import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import com.checkout.components.interfaces.model.BillingAddressNetworkEntity;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJL\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u0012\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\u0011R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u000f\u0012\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0018\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/checkout/components/card/operations/tokenisation/network/model/Shipping;", "", "", "firstName", "lastName", "companyName", "Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "phone", "Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "address", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;)Lcom/checkout/components/card/operations/tokenisation/network/model/Shipping;", "a", "Ljava/lang/String;", "getFirstName", "()Ljava/lang/String;", "getFirstName$annotations", "()V", "b", "getLastName", "getLastName$annotations", "c", "getCompanyName", "getCompanyName$annotations", "card_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Shipping {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String firstName;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String lastName;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final String companyName;

    /* renamed from: d, reason: collision with root package name */
    public final PhoneNetworkEntity f25689d;

    /* renamed from: e, reason: collision with root package name */
    public final BillingAddressNetworkEntity f25690e;

    public Shipping(@InterfaceC0529o(name = "first_name") String str, @InterfaceC0529o(name = "last_name") String str2, @InterfaceC0529o(name = "company_name") String str3, PhoneNetworkEntity phoneNetworkEntity, BillingAddressNetworkEntity billingAddressNetworkEntity) {
        this.firstName = str;
        this.lastName = str2;
        this.companyName = str3;
        this.f25689d = phoneNetworkEntity;
        this.f25690e = billingAddressNetworkEntity;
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

    public final Shipping copy(@InterfaceC0529o(name = "first_name") String firstName, @InterfaceC0529o(name = "last_name") String lastName, @InterfaceC0529o(name = "company_name") String companyName, PhoneNetworkEntity phone, BillingAddressNetworkEntity address) {
        return new Shipping(firstName, lastName, companyName, phone, address);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shipping)) {
            return false;
        }
        Shipping shipping = (Shipping) obj;
        return Intrinsics.areEqual(this.firstName, shipping.firstName) && Intrinsics.areEqual(this.lastName, shipping.lastName) && Intrinsics.areEqual(this.companyName, shipping.companyName) && Intrinsics.areEqual(this.f25689d, shipping.f25689d) && Intrinsics.areEqual(this.f25690e, shipping.f25690e);
    }

    public final int hashCode() {
        String str = this.firstName;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lastName;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.companyName;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PhoneNetworkEntity phoneNetworkEntity = this.f25689d;
        int hashCode4 = (hashCode3 + (phoneNetworkEntity == null ? 0 : phoneNetworkEntity.hashCode())) * 31;
        BillingAddressNetworkEntity billingAddressNetworkEntity = this.f25690e;
        return hashCode4 + (billingAddressNetworkEntity != null ? billingAddressNetworkEntity.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder p10 = f.p("Shipping(firstName=", this.firstName, ", lastName=", this.lastName, ", companyName=");
        p10.append(this.companyName);
        p10.append(", phone=");
        p10.append(this.f25689d);
        p10.append(", address=");
        p10.append(this.f25690e);
        p10.append(")");
        return p10.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ Shipping(java.lang.String r2, java.lang.String r3, java.lang.String r4, com.checkout.components.interfaces.model.PhoneNetworkEntity r5, com.checkout.components.interfaces.model.BillingAddressNetworkEntity r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            r0 = 0
            if (r8 == 0) goto L6
            r2 = r0
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r7 & 4
            if (r7 == 0) goto L16
            r7 = r6
            r6 = r5
            r5 = r0
        L12:
            r4 = r3
            r3 = r2
            r2 = r1
            goto L1a
        L16:
            r7 = r6
            r6 = r5
            r5 = r4
            goto L12
        L1a:
            r2.<init>(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.card.operations.tokenisation.network.model.Shipping.<init>(java.lang.String, java.lang.String, java.lang.String, com.checkout.components.interfaces.model.PhoneNetworkEntity, com.checkout.components.interfaces.model.BillingAddressNetworkEntity, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
