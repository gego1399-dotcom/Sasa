package com.google.android.gms.common.stats;

import A.B;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import lc.m;
import za.f;

@Deprecated
/* loaded from: classes3.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new m(28);

    /* renamed from: a, reason: collision with root package name */
    public final int f29223a;

    /* renamed from: b, reason: collision with root package name */
    public final long f29224b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29225c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29226d;

    /* renamed from: e, reason: collision with root package name */
    public final String f29227e;

    /* renamed from: f, reason: collision with root package name */
    public final String f29228f;

    /* renamed from: g, reason: collision with root package name */
    public final int f29229g;

    /* renamed from: h, reason: collision with root package name */
    public final List f29230h;

    /* renamed from: i, reason: collision with root package name */
    public final String f29231i;

    /* renamed from: j, reason: collision with root package name */
    public final long f29232j;

    /* renamed from: k, reason: collision with root package name */
    public final int f29233k;

    /* renamed from: l, reason: collision with root package name */
    public final String f29234l;
    public final float m;
    public final long n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f29235o;

    public WakeLockEvent(int i10, long j10, int i11, String str, int i12, ArrayList arrayList, String str2, long j11, int i13, String str3, String str4, float f6, long j12, String str5, boolean z5) {
        this.f29223a = i10;
        this.f29224b = j10;
        this.f29225c = i11;
        this.f29226d = str;
        this.f29227e = str3;
        this.f29228f = str5;
        this.f29229g = i12;
        this.f29230h = arrayList;
        this.f29231i = str2;
        this.f29232j = j11;
        this.f29233k = i13;
        this.f29234l = str4;
        this.m = f6;
        this.n = j12;
        this.f29235o = z5;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int R() {
        return this.f29225c;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String c0() {
        List list = this.f29230h;
        String join = list == null ? "" : TextUtils.join(",", list);
        String str = this.f29226d;
        int length = String.valueOf(str).length();
        int i10 = this.f29229g;
        int length2 = String.valueOf(i10).length() + length + 2;
        int length3 = String.valueOf(join).length();
        int i11 = this.f29233k;
        int length4 = String.valueOf(i11).length() + length2 + 1 + length3 + 1;
        String str2 = this.f29227e;
        if (str2 == null) {
            str2 = "";
        }
        int length5 = str2.length() + length4 + 1 + 1;
        String str3 = this.f29234l;
        if (str3 == null) {
            str3 = "";
        }
        int length6 = str3.length() + length5 + 1;
        float f6 = this.m;
        int length7 = String.valueOf(f6).length() + length6 + 1;
        String str4 = this.f29228f;
        String str5 = str4 != null ? str4 : "";
        int length8 = str5.length() + length7 + 1;
        boolean z5 = this.f29235o;
        StringBuilder sb2 = new StringBuilder(length8 + String.valueOf(z5).length());
        sb2.append("\t");
        sb2.append(str);
        sb2.append("\t");
        sb2.append(i10);
        sb2.append("\t");
        sb2.append(join);
        sb2.append("\t");
        sb2.append(i11);
        B.z(sb2, "\t", str2, "\t", str3);
        sb2.append("\t");
        sb2.append(f6);
        sb2.append("\t");
        sb2.append(str5);
        sb2.append("\t");
        sb2.append(z5);
        return sb2.toString();
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long f() {
        return this.f29224b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29223a);
        f.U0(parcel, 2, 8);
        parcel.writeLong(this.f29224b);
        f.P0(parcel, 4, this.f29226d, false);
        f.U0(parcel, 5, 4);
        parcel.writeInt(this.f29229g);
        f.R0(parcel, 6, this.f29230h);
        f.U0(parcel, 8, 8);
        parcel.writeLong(this.f29232j);
        f.P0(parcel, 10, this.f29227e, false);
        f.U0(parcel, 11, 4);
        parcel.writeInt(this.f29225c);
        f.P0(parcel, 12, this.f29231i, false);
        f.P0(parcel, 13, this.f29234l, false);
        f.U0(parcel, 14, 4);
        parcel.writeInt(this.f29233k);
        f.U0(parcel, 15, 4);
        parcel.writeFloat(this.m);
        f.U0(parcel, 16, 8);
        parcel.writeLong(this.n);
        f.P0(parcel, 17, this.f29228f, false);
        f.U0(parcel, 18, 4);
        parcel.writeInt(this.f29235o ? 1 : 0);
        f.W0(V0, parcel);
    }
}
