package com.google.android.gms.internal.auth;

import android.os.Parcel;
import com.google.android.gms.auth.api.proxy.ProxyResponse;

/* renamed from: com.google.android.gms.internal.auth.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC2052d extends Yb.h implements InterfaceC2056f {
    public AbstractBinderC2052d() {
        super("com.google.android.gms.auth.api.internal.IAuthCallbacks", 2);
    }

    @Override // Yb.h
    public final boolean H0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 == 1) {
            ProxyResponse proxyResponse = (ProxyResponse) AbstractC2078q.a(parcel, ProxyResponse.CREATOR);
            AbstractC2078q.b(parcel);
            e(proxyResponse);
        } else {
            if (i10 != 2) {
                return false;
            }
            String readString = parcel.readString();
            AbstractC2078q.b(parcel);
            Y(readString);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2056f
    public void Y(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2056f
    public void e(ProxyResponse proxyResponse) {
        throw new UnsupportedOperationException();
    }
}
