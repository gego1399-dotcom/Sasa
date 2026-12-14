package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Xqi {

    /* renamed from: W, reason: collision with root package name */
    public final i3p f36748W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36749b;

    /* renamed from: f9, reason: collision with root package name */
    public final i3p f36750f9;
    public final String gmP;
    public final String sVU;

    public Xqi(String str, i3p i3pVar, i3p i3pVar2, String str2, String str3) {
        this.f36749b = str;
        this.f36748W = i3pVar;
        this.f36750f9 = i3pVar2;
        this.sVU = str2;
        this.gmP = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Xqi)) {
            return false;
        }
        Xqi xqi = (Xqi) obj;
        return Intrinsics.areEqual(this.f36749b, xqi.f36749b) && Intrinsics.areEqual(this.f36748W, xqi.f36748W) && Intrinsics.areEqual(this.f36750f9, xqi.f36750f9) && Intrinsics.areEqual(this.sVU, xqi.sVU) && Intrinsics.areEqual(this.gmP, xqi.gmP);
    }

    public final int hashCode() {
        int hashCode = this.f36749b.hashCode() * 31;
        i3p i3pVar = this.f36748W;
        int hashCode2 = (hashCode + (i3pVar == null ? 0 : i3pVar.hashCode())) * 31;
        i3p i3pVar2 = this.f36750f9;
        int hashCode3 = (hashCode2 + (i3pVar2 == null ? 0 : i3pVar2.hashCode())) * 31;
        String str = this.sVU;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gmP;
        return hashCode4 + (str2 != null ? str2.hashCode() : 0);
    }
}
