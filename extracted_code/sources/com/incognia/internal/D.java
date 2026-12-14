package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: J, reason: collision with root package name */
    public final String f35293J;
    public final String PqK;

    /* renamed from: V, reason: collision with root package name */
    public final String f35294V;

    /* renamed from: W, reason: collision with root package name */
    public final long f35295W;

    /* renamed from: b, reason: collision with root package name */
    public final long f35296b;

    /* renamed from: f9, reason: collision with root package name */
    public final long f35297f9;
    public final String gmP;
    public final String olU;
    public final String sVU;

    public D(long j10, long j11, long j12, String str, String str2, String str3, String str4, String str5, String str6) {
        this.f35296b = j10;
        this.f35295W = j11;
        this.f35297f9 = j12;
        this.sVU = str;
        this.gmP = str2;
        this.f35293J = str3;
        this.PqK = str4;
        this.f35294V = str5;
        this.olU = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d7 = (D) obj;
        return this.f35296b == d7.f35296b && this.f35295W == d7.f35295W && this.f35297f9 == d7.f35297f9 && Intrinsics.areEqual(this.sVU, d7.sVU) && Intrinsics.areEqual(this.gmP, d7.gmP) && Intrinsics.areEqual(this.f35293J, d7.f35293J) && Intrinsics.areEqual(this.PqK, d7.PqK) && Intrinsics.areEqual(this.f35294V, d7.f35294V) && Intrinsics.areEqual(this.olU, d7.olU);
    }

    public final int hashCode() {
        int b7 = lci.b(this.f35297f9, lci.b(this.f35295W, Long.hashCode(this.f35296b) * 31, 31), 31);
        String str = this.sVU;
        int hashCode = (b7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gmP;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f35293J;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.PqK;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f35294V;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.olU;
        return hashCode5 + (str6 != null ? str6.hashCode() : 0);
    }
}
