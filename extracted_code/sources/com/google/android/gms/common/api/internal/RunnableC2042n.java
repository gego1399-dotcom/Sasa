package com.google.android.gms.common.api.internal;

import Ib.InterfaceC0512a;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;

/* renamed from: com.google.android.gms.common.api.internal.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC2042n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConnectionResult f28902a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2043o f28903b;

    public RunnableC2042n(C2043o c2043o, ConnectionResult connectionResult) {
        this.f28902a = connectionResult;
        this.f28903b = c2043o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC0512a interfaceC0512a;
        C2043o c2043o = this.f28903b;
        GoogleApiManager googleApiManager = c2043o.f28909f;
        Api.Client client = c2043o.f28904a;
        C2040l c2040l = (C2040l) googleApiManager.f28805j.get(c2043o.f28905b);
        if (c2040l == null) {
            return;
        }
        ConnectionResult connectionResult = this.f28902a;
        if (!connectionResult.f()) {
            c2040l.m(connectionResult, null);
            return;
        }
        c2043o.f28908e = true;
        if (client.requiresSignIn()) {
            if (!c2043o.f28908e || (interfaceC0512a = c2043o.f28906c) == null) {
                return;
            }
            client.getRemoteService(interfaceC0512a, c2043o.f28907d);
            return;
        }
        try {
            client.getRemoteService(null, client.getScopesForConnectionlessNonSignIn());
        } catch (SecurityException e10) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e10);
            client.disconnect("Failed to get service from broker.");
            c2040l.m(new ConnectionResult(10, null, null), null);
        }
    }
}
