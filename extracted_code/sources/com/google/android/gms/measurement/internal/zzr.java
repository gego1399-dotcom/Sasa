package com.google.android.gms.measurement.internal;

import Fb.r;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import za.f;

/* loaded from: classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new r(11);

    /* renamed from: A, reason: collision with root package name */
    public final long f30845A;

    /* renamed from: B, reason: collision with root package name */
    public final String f30846B;

    /* renamed from: C, reason: collision with root package name */
    public final String f30847C;

    /* renamed from: D, reason: collision with root package name */
    public final long f30848D;

    /* renamed from: E, reason: collision with root package name */
    public final int f30849E;

    /* renamed from: F, reason: collision with root package name */
    public final long f30850F;

    /* renamed from: a, reason: collision with root package name */
    public final String f30851a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30852b;

    /* renamed from: c, reason: collision with root package name */
    public final String f30853c;

    /* renamed from: d, reason: collision with root package name */
    public final String f30854d;

    /* renamed from: e, reason: collision with root package name */
    public final long f30855e;

    /* renamed from: f, reason: collision with root package name */
    public final long f30856f;

    /* renamed from: g, reason: collision with root package name */
    public final String f30857g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f30858h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f30859i;

    /* renamed from: j, reason: collision with root package name */
    public final long f30860j;

    /* renamed from: k, reason: collision with root package name */
    public final String f30861k;

    /* renamed from: l, reason: collision with root package name */
    public final long f30862l;
    public final int m;
    public final boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f30863o;

    /* renamed from: p, reason: collision with root package name */
    public final Boolean f30864p;

    /* renamed from: q, reason: collision with root package name */
    public final long f30865q;

    /* renamed from: r, reason: collision with root package name */
    public final List f30866r;

    /* renamed from: s, reason: collision with root package name */
    public final String f30867s;

    /* renamed from: t, reason: collision with root package name */
    public final String f30868t;
    public final String u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f30869v;

    /* renamed from: w, reason: collision with root package name */
    public final long f30870w;

    /* renamed from: x, reason: collision with root package name */
    public final int f30871x;

    /* renamed from: y, reason: collision with root package name */
    public final String f30872y;

    /* renamed from: z, reason: collision with root package name */
    public final int f30873z;

    public zzr(String str, String str2, String str3, long j10, String str4, long j11, long j12, String str5, boolean z5, boolean z6, String str6, long j13, int i10, boolean z10, boolean z11, Boolean bool, long j14, List list, String str7, String str8, String str9, boolean z12, long j15, int i11, String str10, int i12, long j16, String str11, String str12, long j17, int i13, long j18) {
        Preconditions.checkNotEmpty(str);
        this.f30851a = str;
        this.f30852b = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f30853c = str3;
        this.f30860j = j10;
        this.f30854d = str4;
        this.f30855e = j11;
        this.f30856f = j12;
        this.f30857g = str5;
        this.f30858h = z5;
        this.f30859i = z6;
        this.f30861k = str6;
        this.f30862l = j13;
        this.m = i10;
        this.n = z10;
        this.f30863o = z11;
        this.f30864p = bool;
        this.f30865q = j14;
        this.f30866r = list;
        this.f30867s = str7;
        this.f30868t = str8;
        this.u = str9;
        this.f30869v = z12;
        this.f30870w = j15;
        this.f30871x = i11;
        this.f30872y = str10;
        this.f30873z = i12;
        this.f30845A = j16;
        this.f30846B = str11;
        this.f30847C = str12;
        this.f30848D = j17;
        this.f30849E = i13;
        this.f30850F = j18;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f30851a, false);
        f.P0(parcel, 3, this.f30852b, false);
        f.P0(parcel, 4, this.f30853c, false);
        f.P0(parcel, 5, this.f30854d, false);
        f.U0(parcel, 6, 8);
        parcel.writeLong(this.f30855e);
        f.U0(parcel, 7, 8);
        parcel.writeLong(this.f30856f);
        f.P0(parcel, 8, this.f30857g, false);
        f.U0(parcel, 9, 4);
        parcel.writeInt(this.f30858h ? 1 : 0);
        f.U0(parcel, 10, 4);
        parcel.writeInt(this.f30859i ? 1 : 0);
        f.U0(parcel, 11, 8);
        parcel.writeLong(this.f30860j);
        f.P0(parcel, 12, this.f30861k, false);
        f.U0(parcel, 14, 8);
        parcel.writeLong(this.f30862l);
        f.U0(parcel, 15, 4);
        parcel.writeInt(this.m);
        f.U0(parcel, 16, 4);
        parcel.writeInt(this.n ? 1 : 0);
        f.U0(parcel, 18, 4);
        parcel.writeInt(this.f30863o ? 1 : 0);
        Boolean bool = this.f30864p;
        if (bool != null) {
            f.U0(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        f.U0(parcel, 22, 8);
        parcel.writeLong(this.f30865q);
        f.R0(parcel, 23, this.f30866r);
        f.P0(parcel, 25, this.f30867s, false);
        f.P0(parcel, 26, this.f30868t, false);
        f.P0(parcel, 27, this.u, false);
        f.U0(parcel, 28, 4);
        parcel.writeInt(this.f30869v ? 1 : 0);
        f.U0(parcel, 29, 8);
        parcel.writeLong(this.f30870w);
        f.U0(parcel, 30, 4);
        parcel.writeInt(this.f30871x);
        f.P0(parcel, 31, this.f30872y, false);
        f.U0(parcel, 32, 4);
        parcel.writeInt(this.f30873z);
        f.U0(parcel, 34, 8);
        parcel.writeLong(this.f30845A);
        f.P0(parcel, 35, this.f30846B, false);
        f.P0(parcel, 36, this.f30847C, false);
        f.U0(parcel, 37, 8);
        parcel.writeLong(this.f30848D);
        f.U0(parcel, 38, 4);
        parcel.writeInt(this.f30849E);
        f.U0(parcel, 39, 8);
        parcel.writeLong(this.f30850F);
        f.W0(V0, parcel);
    }

    public zzr(String str, String str2, String str3, String str4, long j10, long j11, String str5, boolean z5, boolean z6, long j12, String str6, long j13, int i10, boolean z10, boolean z11, Boolean bool, long j14, ArrayList arrayList, String str7, String str8, String str9, boolean z12, long j15, int i11, String str10, int i12, long j16, String str11, String str12, long j17, int i13, long j18) {
        this.f30851a = str;
        this.f30852b = str2;
        this.f30853c = str3;
        this.f30860j = j12;
        this.f30854d = str4;
        this.f30855e = j10;
        this.f30856f = j11;
        this.f30857g = str5;
        this.f30858h = z5;
        this.f30859i = z6;
        this.f30861k = str6;
        this.f30862l = j13;
        this.m = i10;
        this.n = z10;
        this.f30863o = z11;
        this.f30864p = bool;
        this.f30865q = j14;
        this.f30866r = arrayList;
        this.f30867s = str7;
        this.f30868t = str8;
        this.u = str9;
        this.f30869v = z12;
        this.f30870w = j15;
        this.f30871x = i11;
        this.f30872y = str10;
        this.f30873z = i12;
        this.f30845A = j16;
        this.f30846B = str11;
        this.f30847C = str12;
        this.f30848D = j17;
        this.f30849E = i13;
        this.f30850F = j18;
    }
}
