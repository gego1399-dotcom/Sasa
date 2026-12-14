package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class zzah extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzah> CREATOR = new C3546a(26);

    /* renamed from: a, reason: collision with root package name */
    public String f30808a;

    /* renamed from: b, reason: collision with root package name */
    public String f30809b;

    /* renamed from: c, reason: collision with root package name */
    public zzpl f30810c;

    /* renamed from: d, reason: collision with root package name */
    public long f30811d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f30812e;

    /* renamed from: f, reason: collision with root package name */
    public String f30813f;

    /* renamed from: g, reason: collision with root package name */
    public final zzbh f30814g;

    /* renamed from: h, reason: collision with root package name */
    public long f30815h;

    /* renamed from: i, reason: collision with root package name */
    public zzbh f30816i;

    /* renamed from: j, reason: collision with root package name */
    public final long f30817j;

    /* renamed from: k, reason: collision with root package name */
    public final zzbh f30818k;

    public zzah(zzah zzahVar) {
        Preconditions.checkNotNull(zzahVar);
        this.f30808a = zzahVar.f30808a;
        this.f30809b = zzahVar.f30809b;
        this.f30810c = zzahVar.f30810c;
        this.f30811d = zzahVar.f30811d;
        this.f30812e = zzahVar.f30812e;
        this.f30813f = zzahVar.f30813f;
        this.f30814g = zzahVar.f30814g;
        this.f30815h = zzahVar.f30815h;
        this.f30816i = zzahVar.f30816i;
        this.f30817j = zzahVar.f30817j;
        this.f30818k = zzahVar.f30818k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f30808a, false);
        f.P0(parcel, 3, this.f30809b, false);
        f.O0(parcel, 4, this.f30810c, i10);
        long j10 = this.f30811d;
        f.U0(parcel, 5, 8);
        parcel.writeLong(j10);
        boolean z5 = this.f30812e;
        f.U0(parcel, 6, 4);
        parcel.writeInt(z5 ? 1 : 0);
        f.P0(parcel, 7, this.f30813f, false);
        f.O0(parcel, 8, this.f30814g, i10);
        long j11 = this.f30815h;
        f.U0(parcel, 9, 8);
        parcel.writeLong(j11);
        f.O0(parcel, 10, this.f30816i, i10);
        f.U0(parcel, 11, 8);
        parcel.writeLong(this.f30817j);
        f.O0(parcel, 12, this.f30818k, i10);
        f.W0(V0, parcel);
    }

    public zzah(String str, String str2, zzpl zzplVar, long j10, boolean z5, String str3, zzbh zzbhVar, long j11, zzbh zzbhVar2, long j12, zzbh zzbhVar3) {
        this.f30808a = str;
        this.f30809b = str2;
        this.f30810c = zzplVar;
        this.f30811d = j10;
        this.f30812e = z5;
        this.f30813f = str3;
        this.f30814g = zzbhVar;
        this.f30815h = j11;
        this.f30816i = zzbhVar2;
        this.f30817j = j12;
        this.f30818k = zzbhVar3;
    }
}
