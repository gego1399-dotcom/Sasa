package com.google.android.gms.common;

import Ib.A;
import Ib.B;
import V3.C0984n;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes3.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new C0984n(18);

    /* renamed from: a, reason: collision with root package name */
    public final String f29295a;

    /* renamed from: b, reason: collision with root package name */
    public final l f29296b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f29297c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f29298d;

    public zzt(String str, l lVar, boolean z5, boolean z6) {
        this.f29295a = str;
        this.f29296b = lVar;
        this.f29297c = z5;
        this.f29298d = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.P0(parcel, 1, this.f29295a, false);
        l lVar = this.f29296b;
        if (lVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            lVar = null;
        }
        za.f.J0(parcel, 2, lVar);
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(this.f29297c ? 1 : 0);
        za.f.U0(parcel, 4, 4);
        parcel.writeInt(this.f29298d ? 1 : 0);
        za.f.W0(V0, parcel);
    }

    public zzt(String str, IBinder iBinder, boolean z5, boolean z6) {
        this.f29295a = str;
        l lVar = null;
        if (iBinder != null) {
            try {
                int i10 = k.f29121q;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                Ub.c f6 = (queryLocalInterface instanceof B ? (B) queryLocalInterface : new A(iBinder, "com.google.android.gms.common.internal.ICertData", 0)).f();
                byte[] bArr = f6 == null ? null : (byte[]) ObjectWrapper.unwrap(f6);
                if (bArr != null) {
                    lVar = new l(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e10) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e10);
            }
        }
        this.f29296b = lVar;
        this.f29297c = z5;
        this.f29298d = z6;
    }
}
