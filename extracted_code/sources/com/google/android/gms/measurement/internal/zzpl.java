package com.google.android.gms.measurement.internal;

import Fb.r;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import nc.I1;

/* loaded from: classes.dex */
public final class zzpl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzpl> CREATOR = new r(10);

    /* renamed from: a, reason: collision with root package name */
    public final int f30838a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30839b;

    /* renamed from: c, reason: collision with root package name */
    public final long f30840c;

    /* renamed from: d, reason: collision with root package name */
    public final Long f30841d;

    /* renamed from: e, reason: collision with root package name */
    public final String f30842e;

    /* renamed from: f, reason: collision with root package name */
    public final String f30843f;

    /* renamed from: g, reason: collision with root package name */
    public final Double f30844g;

    public zzpl(int i10, String str, long j10, Long l10, Float f6, String str2, String str3, Double d7) {
        this.f30838a = i10;
        this.f30839b = str;
        this.f30840c = j10;
        this.f30841d = l10;
        this.f30844g = i10 == 1 ? f6 != null ? Double.valueOf(f6.doubleValue()) : null : d7;
        this.f30842e = str2;
        this.f30843f = str3;
    }

    public final Object f() {
        Long l10 = this.f30841d;
        if (l10 != null) {
            return l10;
        }
        Double d7 = this.f30844g;
        if (d7 != null) {
            return d7;
        }
        String str = this.f30842e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        r.c(this, parcel);
    }

    public zzpl(I1 i12) {
        this(i12.f52352d, i12.f52353e, i12.f52351c, i12.f52350b);
    }

    public zzpl(long j10, Object obj, String str, String str2) {
        Preconditions.checkNotEmpty(str);
        this.f30838a = 2;
        this.f30839b = str;
        this.f30840c = j10;
        this.f30843f = str2;
        if (obj == null) {
            this.f30841d = null;
            this.f30844g = null;
            this.f30842e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f30841d = (Long) obj;
            this.f30844g = null;
            this.f30842e = null;
        } else if (obj instanceof String) {
            this.f30841d = null;
            this.f30844g = null;
            this.f30842e = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f30841d = null;
                this.f30844g = (Double) obj;
                this.f30842e = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
