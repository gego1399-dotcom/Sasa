package com.checkout.components.rememberme.model.authentication;

import Ig.InterfaceC0532s;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/checkout/components/rememberme/model/authentication/CreateHintResponse;", "", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CreateHintResponse {

    /* renamed from: a, reason: collision with root package name */
    public final String f26422a;

    /* renamed from: b, reason: collision with root package name */
    public final List f26423b;

    public CreateHintResponse(String str, List list) {
        this.f26422a = str;
        this.f26423b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateHintResponse)) {
            return false;
        }
        CreateHintResponse createHintResponse = (CreateHintResponse) obj;
        return Intrinsics.areEqual(this.f26422a, createHintResponse.f26422a) && Intrinsics.areEqual(this.f26423b, createHintResponse.f26423b);
    }

    public final int hashCode() {
        return this.f26423b.hashCode() + (this.f26422a.hashCode() * 31);
    }

    public final String toString() {
        return "CreateHintResponse(id=" + this.f26422a + ", items=" + this.f26423b + ")";
    }
}
