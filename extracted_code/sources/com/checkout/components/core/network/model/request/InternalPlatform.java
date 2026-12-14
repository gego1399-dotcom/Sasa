package com.checkout.components.core.network.model.request;

import A.B;
import Ig.InterfaceC0532s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/checkout/components/core/network/model/request/InternalPlatform;", "", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class InternalPlatform {

    /* renamed from: a, reason: collision with root package name */
    public final String f25730a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25731b;

    public InternalPlatform(String str, String str2) {
        this.f25730a = str;
        this.f25731b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternalPlatform)) {
            return false;
        }
        InternalPlatform internalPlatform = (InternalPlatform) obj;
        return Intrinsics.areEqual(this.f25730a, internalPlatform.f25730a) && Intrinsics.areEqual(this.f25731b, internalPlatform.f25731b);
    }

    public final int hashCode() {
        return this.f25731b.hashCode() + (this.f25730a.hashCode() * 31);
    }

    public final String toString() {
        return B.o("InternalPlatform(name=", this.f25730a, ", version=", this.f25731b, ")");
    }
}
