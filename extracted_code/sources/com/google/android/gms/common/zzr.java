package com.google.android.gms.common;

import V3.C0984n;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes3.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new C0984n(17);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f29290a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29291b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29292c;

    /* renamed from: d, reason: collision with root package name */
    public final int f29293d;

    /* renamed from: e, reason: collision with root package name */
    public final long f29294e;

    public zzr(int i10, int i11, long j10, String str, boolean z5) {
        this.f29290a = z5;
        this.f29291b = str;
        this.f29292c = com.bumptech.glide.d.R(i10) - 1;
        int i12 = 1;
        int[] iArr = {1, 2, 3};
        int i13 = 0;
        while (true) {
            if (i13 >= 3) {
                break;
            }
            int i14 = iArr[i13];
            int i15 = i14 - 1;
            if (i14 == 0) {
                throw null;
            }
            if (i15 == i11) {
                i12 = i14;
                break;
            }
            i13++;
        }
        this.f29293d = i12 - 1;
        this.f29294e = j10;
    }

    public final String R() {
        return this.f29291b;
    }

    public final int c0() {
        return com.bumptech.glide.d.R(this.f29292c);
    }

    public final boolean f() {
        return this.f29290a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29290a ? 1 : 0);
        za.f.P0(parcel, 2, this.f29291b, false);
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(this.f29292c);
        za.f.U0(parcel, 4, 4);
        parcel.writeInt(this.f29293d);
        za.f.U0(parcel, 5, 8);
        parcel.writeLong(this.f29294e);
        za.f.W0(V0, parcel);
    }

    public final int x0() {
        int[] iArr = {1, 2, 3};
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = iArr[i10];
            int i12 = i11 - 1;
            if (i11 == 0) {
                throw null;
            }
            if (i12 == this.f29293d) {
                return i11;
            }
        }
        return 1;
    }
}
