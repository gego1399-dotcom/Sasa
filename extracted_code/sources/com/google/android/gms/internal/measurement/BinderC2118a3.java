package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.measurement.a3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC2118a3 extends Q2 implements InterfaceC2168f3 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f30132a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f30133b;

    public BinderC2118a3() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        this.f30132a = new AtomicReference();
    }

    public static final Object I0(Class cls, Bundle bundle) {
        Object obj;
        if (bundle == null || (obj = bundle.get("r")) == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException e10) {
            Log.w("AM", A.B.B("Unexpected object type. Expected, Received: ", cls.getCanonicalName(), ", ", obj.getClass().getCanonicalName()), e10);
            throw e10;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) R2.a(parcel, Bundle.CREATOR);
        R2.d(parcel);
        p0(bundle);
        parcel2.writeNoException();
        return true;
    }

    public final String F0(long j10) {
        return (String) I0(String.class, H0(j10));
    }

    public final Long G0(long j10) {
        return (Long) I0(Long.class, H0(j10));
    }

    public final Bundle H0(long j10) {
        Bundle bundle;
        AtomicReference atomicReference = this.f30132a;
        synchronized (atomicReference) {
            if (!this.f30133b) {
                try {
                    atomicReference.wait(j10);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f30132a.get();
        }
        return bundle;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2168f3
    public final void p0(Bundle bundle) {
        AtomicReference atomicReference = this.f30132a;
        synchronized (atomicReference) {
            try {
                try {
                    atomicReference.set(bundle);
                    this.f30133b = true;
                } finally {
                    this.f30132a.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
