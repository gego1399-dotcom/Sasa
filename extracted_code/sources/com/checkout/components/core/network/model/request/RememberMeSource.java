package com.checkout.components.core.network.model.request;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import Rh.C;
import com.checkout.components.interfaces.model.BillingAddressNetworkEntity;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJF\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u000f\u0012\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001a\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/checkout/components/core/network/model/request/RememberMeSource;", "", "", "token", "tokenReference", "", "storeForFutureUse", "Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "billingAddress", "cvvToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;Ljava/lang/String;)Lcom/checkout/components/core/network/model/request/RememberMeSource;", "b", "Ljava/lang/String;", "getTokenReference", "()Ljava/lang/String;", "getTokenReference$annotations", "()V", "c", "Z", "getStoreForFutureUse", "()Z", "getStoreForFutureUse$annotations", "e", "getCvvToken", "getCvvToken$annotations", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RememberMeSource {

    /* renamed from: a, reason: collision with root package name */
    public final String f25788a;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String tokenReference;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final boolean storeForFutureUse;

    /* renamed from: d, reason: collision with root package name */
    public final BillingAddressNetworkEntity f25791d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final String cvvToken;

    public RememberMeSource(String token, @InterfaceC0529o(name = "token_reference") String tokenReference, @InterfaceC0529o(name = "store_for_future_use") boolean z5, BillingAddressNetworkEntity billingAddressNetworkEntity, @InterfaceC0529o(name = "cvv") String str) {
        Intrinsics.d(token, "token");
        Intrinsics.d(tokenReference, "tokenReference");
        this.f25788a = token;
        this.tokenReference = tokenReference;
        this.storeForFutureUse = z5;
        this.f25791d = billingAddressNetworkEntity;
        this.cvvToken = str;
    }

    @InterfaceC0529o(name = "cvv")
    public static /* synthetic */ void getCvvToken$annotations() {
    }

    @InterfaceC0529o(name = "store_for_future_use")
    public static /* synthetic */ void getStoreForFutureUse$annotations() {
    }

    @InterfaceC0529o(name = "token_reference")
    public static /* synthetic */ void getTokenReference$annotations() {
    }

    public final RememberMeSource copy(String token, @InterfaceC0529o(name = "token_reference") String tokenReference, @InterfaceC0529o(name = "store_for_future_use") boolean storeForFutureUse, BillingAddressNetworkEntity billingAddress, @InterfaceC0529o(name = "cvv") String cvvToken) {
        Intrinsics.d(token, "token");
        Intrinsics.d(tokenReference, "tokenReference");
        return new RememberMeSource(token, tokenReference, storeForFutureUse, billingAddress, cvvToken);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RememberMeSource)) {
            return false;
        }
        RememberMeSource rememberMeSource = (RememberMeSource) obj;
        return Intrinsics.areEqual(this.f25788a, rememberMeSource.f25788a) && Intrinsics.areEqual(this.tokenReference, rememberMeSource.tokenReference) && this.storeForFutureUse == rememberMeSource.storeForFutureUse && Intrinsics.areEqual(this.f25791d, rememberMeSource.f25791d) && Intrinsics.areEqual(this.cvvToken, rememberMeSource.cvvToken);
    }

    public final int hashCode() {
        int h6 = B.h(C.e(this.f25788a.hashCode() * 31, 31, this.tokenReference), 31, this.storeForFutureUse);
        BillingAddressNetworkEntity billingAddressNetworkEntity = this.f25791d;
        int hashCode = (h6 + (billingAddressNetworkEntity == null ? 0 : billingAddressNetworkEntity.hashCode())) * 31;
        String str = this.cvvToken;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder p10 = f.p("RememberMeSource(token=", this.f25788a, ", tokenReference=", this.tokenReference, ", storeForFutureUse=");
        p10.append(this.storeForFutureUse);
        p10.append(", billingAddress=");
        p10.append(this.f25791d);
        p10.append(", cvvToken=");
        return B.q(p10, this.cvvToken, ")");
    }

    public /* synthetic */ RememberMeSource(String str, String str2, boolean z5, BillingAddressNetworkEntity billingAddressNetworkEntity, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z5, (i10 & 8) != 0 ? null : billingAddressNetworkEntity, (i10 & 16) != 0 ? null : str3);
    }
}
