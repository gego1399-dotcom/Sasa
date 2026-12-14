package com.braze.managers;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f24795a;

    /* renamed from: b, reason: collision with root package name */
    public final long f24796b;

    public w0(String id2, long j10) {
        Intrinsics.d(id2, "id");
        this.f24795a = id2;
        this.f24796b = j10;
    }

    public final String a() {
        return this.f24795a;
    }

    public final long b() {
        return this.f24796b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return Intrinsics.areEqual(this.f24795a, w0Var.f24795a) && this.f24796b == w0Var.f24796b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f24796b) + (this.f24795a.hashCode() * 31);
    }

    public final String toString() {
        return "CampaignData(id=" + this.f24795a + ", timestamp=" + this.f24796b + ")";
    }
}
