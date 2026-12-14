package com.google.android.gms.internal.identity;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
import tc.C4874j;

/* renamed from: com.google.android.gms.internal.location.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2113t extends LocationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4874j f29528a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F f29529b;

    public C2113t(F f6, C4874j c4874j) {
        this.f29528a = c4874j;
        this.f29529b = f6;
    }

    @Override // com.google.android.gms.location.LocationCallback
    public final void onLocationResult(LocationResult locationResult) {
        this.f29528a.d(locationResult.getLastLocation());
        try {
            this.f29529b.l(ListenerHolders.createListenerKey(this, "GetCurrentLocation"), false, new C4874j());
        } catch (RemoteException unused) {
        }
    }
}
