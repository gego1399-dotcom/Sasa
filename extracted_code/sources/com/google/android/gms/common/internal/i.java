package com.google.android.gms.common.internal;

import A.B;
import Ib.m;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* loaded from: classes.dex */
public final class i extends m {

    /* renamed from: g, reason: collision with root package name */
    public final IBinder f29096g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BaseGmsClient f29097h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(BaseGmsClient baseGmsClient, int i10, IBinder iBinder, Bundle bundle) {
        super(baseGmsClient, i10, bundle);
        this.f29097h = baseGmsClient;
        this.f29096g = iBinder;
    }

    @Override // Ib.m
    public final boolean a() {
        IBinder iBinder = this.f29096g;
        try {
            Preconditions.checkNotNull(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            BaseGmsClient baseGmsClient = this.f29097h;
            String serviceDescriptor = baseGmsClient.getServiceDescriptor();
            BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacks = baseGmsClient.u;
            if (!serviceDescriptor.equals(interfaceDescriptor)) {
                String serviceDescriptor2 = baseGmsClient.getServiceDescriptor();
                Log.w("GmsClient", B.r(new StringBuilder(String.valueOf(serviceDescriptor2).length() + 34 + String.valueOf(interfaceDescriptor).length()), "service descriptor mismatch: ", serviceDescriptor2, " vs. ", interfaceDescriptor));
                return false;
            }
            IInterface createServiceInterface = baseGmsClient.createServiceInterface(iBinder);
            if (createServiceInterface == null || !(baseGmsClient.b(2, 4, createServiceInterface) || baseGmsClient.b(3, 4, createServiceInterface))) {
                return false;
            }
            baseGmsClient.f28980A = null;
            Bundle connectionHint = baseGmsClient.getConnectionHint();
            if (baseConnectionCallbacks == null) {
                return true;
            }
            baseConnectionCallbacks.onConnected(connectionHint);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // Ib.m
    public final void b(ConnectionResult connectionResult) {
        BaseGmsClient baseGmsClient = this.f29097h;
        BaseGmsClient.BaseOnConnectionFailedListener baseOnConnectionFailedListener = baseGmsClient.f29003v;
        if (baseOnConnectionFailedListener != null) {
            baseOnConnectionFailedListener.onConnectionFailed(connectionResult);
        }
        baseGmsClient.onConnectionFailed(connectionResult);
    }
}
