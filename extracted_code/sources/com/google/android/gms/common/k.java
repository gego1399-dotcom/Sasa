package com.google.android.gms.common;

import Ib.B;
import ac.AbstractBinderC1140a;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class k extends AbstractBinderC1140a implements B {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f29121q = 0;

    /* renamed from: b, reason: collision with root package name */
    public final int f29122b;

    public k(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 1);
        Preconditions.checkArgument(bArr.length == 25);
        this.f29122b = Arrays.hashCode(bArr);
    }

    @Override // ac.AbstractBinderC1140a
    public final boolean F0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 == 1) {
            Ub.c f6 = f();
            parcel2.writeNoException();
            cc.j.b(parcel2, f6);
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f29122b);
        return true;
    }

    public abstract byte[] G0();

    @Override // Ib.B
    public final int a() {
        return this.f29122b;
    }

    public final boolean equals(Object obj) {
        Ub.c f6;
        if (obj instanceof B) {
            try {
                B b7 = (B) obj;
                if (b7.a() == this.f29122b && (f6 = b7.f()) != null) {
                    return Arrays.equals(G0(), (byte[]) ObjectWrapper.unwrap(f6));
                }
            } catch (RemoteException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                return false;
            }
        }
        return false;
    }

    @Override // Ib.B
    public final Ub.c f() {
        return ObjectWrapper.wrap(G0());
    }

    public final int hashCode() {
        return this.f29122b;
    }
}
