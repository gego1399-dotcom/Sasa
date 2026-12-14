package com.checkout.components.core.network.model.request;

import Ig.InterfaceC0532s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/checkout/components/core/network/model/request/ConfigurationOverrides;", "", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ConfigurationOverrides {

    /* renamed from: a, reason: collision with root package name */
    public final int f25725a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25726b;

    public ConfigurationOverrides(int i10, String str) {
        this.f25725a = i10;
        this.f25726b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigurationOverrides)) {
            return false;
        }
        ConfigurationOverrides configurationOverrides = (ConfigurationOverrides) obj;
        return this.f25725a == configurationOverrides.f25725a && Intrinsics.areEqual(this.f25726b, configurationOverrides.f25726b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f25725a) * 31;
        String str = this.f25726b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ConfigurationOverrides(amount=" + this.f25725a + ", currency=" + this.f25726b + ")";
    }
}
