package com.checkout.risk;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final x f26586a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26587b;

    /* renamed from: c, reason: collision with root package name */
    public final y f26588c;

    /* renamed from: d, reason: collision with root package name */
    public final String f26589d;

    /* renamed from: e, reason: collision with root package name */
    public final String f26590e;

    /* renamed from: f, reason: collision with root package name */
    public final A f26591f;

    /* renamed from: g, reason: collision with root package name */
    public final F f26592g;

    public E(x config) {
        Intrinsics.d(config, "config");
        this.f26586a = config;
        this.f26587b = config.f26636a;
        y yVar = config.f26637b;
        this.f26588c = yVar;
        this.f26591f = A.f26568b;
        this.f26592g = F.f26593b;
        int ordinal = yVar.ordinal();
        if (ordinal == 0) {
            this.f26589d = "https://prism-qa.ckotech.co";
            this.f26590e = "https://fpjs.cko-qa.ckotech.co";
        } else if (ordinal == 1) {
            this.f26589d = "https://risk.sandbox.checkout.com";
            this.f26590e = "https://fpjs.sandbox.checkout.com";
        } else {
            if (ordinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.f26589d = "https://risk.checkout.com";
            this.f26590e = "https://fpjs.checkout.com";
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof E) && Intrinsics.areEqual(this.f26586a, ((E) obj).f26586a);
    }

    public final int hashCode() {
        return this.f26586a.hashCode();
    }

    public final String toString() {
        return "RiskSDKInternalConfigImpl(config=" + this.f26586a + ')';
    }
}
