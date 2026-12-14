package com.checkout.components.rememberme.model;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/checkout/components/rememberme/model/CreateMerchantTokenRequest;", "", "", "publicKey", "<init>", "(Ljava/lang/String;)V", "copy", "(Ljava/lang/String;)Lcom/checkout/components/rememberme/model/CreateMerchantTokenRequest;", "a", "Ljava/lang/String;", "getPublicKey", "()Ljava/lang/String;", "getPublicKey$annotations", "()V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CreateMerchantTokenRequest {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String publicKey;

    public CreateMerchantTokenRequest(@InterfaceC0529o(name = "merchant_public_key") String publicKey) {
        Intrinsics.d(publicKey, "publicKey");
        this.publicKey = publicKey;
    }

    @InterfaceC0529o(name = "merchant_public_key")
    public static /* synthetic */ void getPublicKey$annotations() {
    }

    public final CreateMerchantTokenRequest copy(@InterfaceC0529o(name = "merchant_public_key") String publicKey) {
        Intrinsics.d(publicKey, "publicKey");
        return new CreateMerchantTokenRequest(publicKey);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CreateMerchantTokenRequest) && Intrinsics.areEqual(this.publicKey, ((CreateMerchantTokenRequest) obj).publicKey);
    }

    public final int hashCode() {
        return this.publicKey.hashCode();
    }

    public final String toString() {
        return B.m("CreateMerchantTokenRequest(publicKey=", this.publicKey, ")");
    }
}
