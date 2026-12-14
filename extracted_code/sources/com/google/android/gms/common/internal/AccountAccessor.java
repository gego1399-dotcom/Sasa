package com.google.android.gms.common.internal;

import Ib.InterfaceC0512a;
import Ib.y;
import ac.AbstractBinderC1140a;
import android.accounts.Account;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* loaded from: classes3.dex */
public class AccountAccessor extends AbstractBinderC1140a implements InterfaceC0512a {
    public static InterfaceC0512a G0(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        return queryLocalInterface instanceof InterfaceC0512a ? (InterfaceC0512a) queryLocalInterface : new y(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 0);
    }

    public static Account getAccountBinderSafe(InterfaceC0512a interfaceC0512a) {
        if (interfaceC0512a == null) {
            return null;
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return interfaceC0512a.d();
        } catch (RemoteException unused) {
            Log.w("AccountAccessor", "Remote account accessor probably died");
            return null;
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // ac.AbstractBinderC1140a
    public final boolean F0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 2) {
            return false;
        }
        throw null;
    }

    @Override // Ib.InterfaceC0512a
    public final Account d() {
        throw null;
    }

    public final boolean equals(Object obj) {
        throw null;
    }
}
