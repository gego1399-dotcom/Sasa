package com.google.android.gms.common.internal;

import Fb.r;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public class MethodInvocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new r(2);

    /* renamed from: a, reason: collision with root package name */
    public final int f29060a;

    /* renamed from: b, reason: collision with root package name */
    public final int f29061b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29062c;

    /* renamed from: d, reason: collision with root package name */
    public final long f29063d;

    /* renamed from: e, reason: collision with root package name */
    public final long f29064e;

    /* renamed from: f, reason: collision with root package name */
    public final String f29065f;

    /* renamed from: g, reason: collision with root package name */
    public final String f29066g;

    /* renamed from: h, reason: collision with root package name */
    public final int f29067h;

    /* renamed from: i, reason: collision with root package name */
    public final int f29068i;

    @Deprecated
    public MethodInvocation(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13) {
        this(i10, i11, i12, j10, j11, str, str2, i13, -1);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29060a);
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(this.f29061b);
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(this.f29062c);
        za.f.U0(parcel, 4, 8);
        parcel.writeLong(this.f29063d);
        za.f.U0(parcel, 5, 8);
        parcel.writeLong(this.f29064e);
        za.f.P0(parcel, 6, this.f29065f, false);
        za.f.P0(parcel, 7, this.f29066g, false);
        za.f.U0(parcel, 8, 4);
        parcel.writeInt(this.f29067h);
        za.f.U0(parcel, 9, 4);
        parcel.writeInt(this.f29068i);
        za.f.W0(V0, parcel);
    }

    public MethodInvocation(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13, int i14) {
        this.f29060a = i10;
        this.f29061b = i11;
        this.f29062c = i12;
        this.f29063d = j10;
        this.f29064e = j11;
        this.f29065f = str;
        this.f29066g = str2;
        this.f29067h = i13;
        this.f29068i = i14;
    }
}
