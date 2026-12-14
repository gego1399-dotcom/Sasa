package com.google.android.gms.internal.identity;

import V3.C0984n;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import za.f;

/* loaded from: classes3.dex */
public final class zzee extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzee> CREATOR = new C0984n(19);

    /* renamed from: a, reason: collision with root package name */
    public final int f29541a;

    /* renamed from: b, reason: collision with root package name */
    public final IBinder f29542b;

    /* renamed from: c, reason: collision with root package name */
    public final IBinder f29543c;

    /* renamed from: d, reason: collision with root package name */
    public final PendingIntent f29544d;

    /* renamed from: e, reason: collision with root package name */
    public final String f29545e;

    public zzee(int i10, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str) {
        this.f29541a = i10;
        this.f29542b = iBinder;
        this.f29543c = iBinder2;
        this.f29544d = pendingIntent;
        this.f29545e = str;
    }

    public static zzee R(B b7, B b8, String str) {
        if (b7 == null) {
            b7 = null;
        }
        return new zzee(2, b7, b8, null, str);
    }

    public static zzee c0(PendingIntent pendingIntent) {
        return new zzee(3, null, null, pendingIntent, null);
    }

    public static zzee f(E e10, E e11, String str) {
        if (e10 == null) {
            e10 = null;
        }
        return new zzee(1, e10, e11, null, str);
    }

    public static zzee x0(BinderC2112s binderC2112s) {
        return new zzee(4, null, binderC2112s, null, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29541a);
        f.J0(parcel, 2, this.f29542b);
        f.J0(parcel, 3, this.f29543c);
        f.O0(parcel, 4, this.f29544d, i10);
        f.P0(parcel, 6, this.f29545e, false);
        f.W0(V0, parcel);
    }
}
