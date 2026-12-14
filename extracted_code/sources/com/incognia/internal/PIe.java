package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes4.dex */
public final class PIe {
    public final String DOu;

    /* renamed from: E, reason: collision with root package name */
    public final String f36197E;
    public final String FL;
    public final String IB;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f36198J;

    /* renamed from: L, reason: collision with root package name */
    public final long f36199L;

    /* renamed from: P, reason: collision with root package name */
    public final String f36200P;
    public final boolean PqK;
    public final String Qs;

    /* renamed from: R, reason: collision with root package name */
    public final String f36201R;

    /* renamed from: V, reason: collision with root package name */
    public final String f36202V;

    /* renamed from: W, reason: collision with root package name */
    public final String f36203W;

    /* renamed from: Y, reason: collision with root package name */
    public final Long f36204Y;
    public final dz ar;

    /* renamed from: b, reason: collision with root package name */
    public final long f36205b;

    /* renamed from: f9, reason: collision with root package name */
    public final int f36206f9;
    public final String gmP;

    /* renamed from: n9, reason: collision with root package name */
    public final String f36207n9;
    public final String olU;
    public final String sVU;

    public PIe(long j10, String str, int i10, String str2, String str3, boolean z5, boolean z6, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Long l10, String str12, long j11, String str13, dz dzVar) {
        this.f36205b = j10;
        this.f36203W = str;
        this.f36206f9 = i10;
        this.sVU = str2;
        this.gmP = str3;
        this.f36198J = z5;
        this.PqK = z6;
        this.f36202V = str4;
        this.olU = str5;
        this.f36201R = str6;
        this.DOu = str7;
        this.IB = str8;
        this.Qs = str9;
        this.f36197E = str10;
        this.f36207n9 = str11;
        this.f36204Y = l10;
        this.f36200P = str12;
        this.f36199L = j11;
        this.FL = str13;
        this.ar = dzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PIe)) {
            return false;
        }
        PIe pIe = (PIe) obj;
        return this.f36205b == pIe.f36205b && Intrinsics.areEqual(this.f36203W, pIe.f36203W) && this.f36206f9 == pIe.f36206f9 && Intrinsics.areEqual(this.sVU, pIe.sVU) && Intrinsics.areEqual(this.gmP, pIe.gmP) && this.f36198J == pIe.f36198J && this.PqK == pIe.PqK && Intrinsics.areEqual(this.f36202V, pIe.f36202V) && Intrinsics.areEqual(this.olU, pIe.olU) && Intrinsics.areEqual(this.f36201R, pIe.f36201R) && Intrinsics.areEqual(this.DOu, pIe.DOu) && Intrinsics.areEqual(this.IB, pIe.IB) && Intrinsics.areEqual(this.Qs, pIe.Qs) && Intrinsics.areEqual(this.f36197E, pIe.f36197E) && Intrinsics.areEqual(this.f36207n9, pIe.f36207n9) && Intrinsics.areEqual(this.f36204Y, pIe.f36204Y) && Intrinsics.areEqual(this.f36200P, pIe.f36200P) && this.f36199L == pIe.f36199L && Intrinsics.areEqual(this.FL, pIe.FL) && Intrinsics.areEqual(this.ar, pIe.ar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int b7 = VpS.b(this.gmP, VpS.b(this.sVU, ZnG.b(this.f36206f9, VpS.b(this.f36203W, Long.hashCode(this.f36205b) * 31, 31), 31), 31), 31);
        boolean z5 = this.f36198J;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        int i11 = (b7 + i10) * 31;
        boolean z6 = this.PqK;
        int i12 = (i11 + (z6 ? 1 : z6 ? 1 : 0)) * 31;
        String str = this.f36202V;
        int hashCode = (i12 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.olU;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f36201R;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.DOu;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.IB;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.Qs;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f36197E;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f36207n9;
        int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Long l10 = this.f36204Y;
        int hashCode9 = (hashCode8 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str9 = this.f36200P;
        int b8 = VpS.b(this.FL, lci.b(this.f36199L, (hashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31, 31), 31);
        dz dzVar = this.ar;
        return b8 + (dzVar != null ? dzVar.hashCode() : 0);
    }

    public /* synthetic */ PIe(long j10, String str, String str2, String str3, boolean z5, boolean z6, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Long l10, String str12, String str13, int i10) {
        this(j10, str, 70901, str2, str3, z5, z6, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : str5, (i10 & 512) != 0 ? null : str6, (i10 & 1024) != 0 ? null : str7, (i10 & 2048) != 0 ? null : str8, (i10 & 4096) != 0 ? null : str9, (i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? null : str10, (i10 & 16384) != 0 ? null : str11, (32768 & i10) != 0 ? null : l10, (i10 & 65536) != 0 ? null : str12, 1776277729192L, str13, null);
    }
}
