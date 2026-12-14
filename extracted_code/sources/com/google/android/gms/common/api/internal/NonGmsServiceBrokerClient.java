package com.google.android.gms.common.api.internal;

import Ib.InterfaceC0512a;
import ac.HandlerC1144e;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes3.dex */
public final class NonGmsServiceBrokerClient implements Api.Client, ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final String f28838a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28839b;

    /* renamed from: c, reason: collision with root package name */
    public final ComponentName f28840c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f28841d;

    /* renamed from: e, reason: collision with root package name */
    public final ConnectionCallbacks f28842e;

    /* renamed from: f, reason: collision with root package name */
    public final HandlerC1144e f28843f;

    /* renamed from: g, reason: collision with root package name */
    public final OnConnectionFailedListener f28844g;

    /* renamed from: h, reason: collision with root package name */
    public IBinder f28845h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f28846i;

    /* renamed from: j, reason: collision with root package name */
    public String f28847j;

    public NonGmsServiceBrokerClient(Context context, Looper looper, ComponentName componentName, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
        this(context, looper, null, null, componentName, connectionCallbacks, onConnectionFailedListener);
    }

    public final void a() {
        if (Thread.currentThread() != this.f28843f.getLooper().getThread()) {
            throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient's handler thread.");
        }
    }

    public final void b() {
        String.valueOf(this.f28845h);
        String.valueOf(this.f28846i);
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void connect(BaseGmsClient.ConnectionProgressReportCallbacks connectionProgressReportCallbacks) {
        a();
        b();
        if (isConnected()) {
            try {
                disconnect("connect() called when already connected");
            } catch (Exception unused) {
            }
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = this.f28840c;
            if (componentName != null) {
                intent.setComponent(componentName);
            } else {
                intent.setPackage(this.f28838a).setAction(this.f28839b);
            }
            boolean bindService = this.f28841d.bindService(intent, this, GmsClientSupervisor.getDefaultBindFlags());
            this.f28846i = bindService;
            if (!bindService) {
                this.f28845h = null;
                this.f28844g.onConnectionFailed(new ConnectionResult(16, null, null));
            }
            b();
        } catch (SecurityException e10) {
            this.f28846i = false;
            this.f28845h = null;
            throw e10;
        }
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void disconnect() {
        a();
        b();
        try {
            this.f28841d.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        this.f28846i = false;
        this.f28845h = null;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final Feature[] getAvailableFeatures() {
        return new Feature[0];
    }

    public IBinder getBinder() {
        a();
        return this.f28845h;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final String getEndpointPackageName() {
        String str = this.f28838a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f28840c;
        Preconditions.checkNotNull(componentName);
        return componentName.getPackageName();
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final String getLastDisconnectMessage() {
        return this.f28847j;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return 0;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void getRemoteService(InterfaceC0512a interfaceC0512a, Set set) {
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final Feature[] getRequiredFeatures() {
        return new Feature[0];
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final Set getScopesForConnectionlessNonSignIn() {
        return Collections.EMPTY_SET;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final IBinder getServiceBrokerBinder() {
        return null;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final Intent getSignInIntent() {
        return new Intent();
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean isConnected() {
        a();
        return this.f28845h != null;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean isConnecting() {
        a();
        return this.f28846i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f28843f.post(new L(2, this, iBinder, false));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f28843f.post(new Dc.f(17, this));
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void onUserSignOut(BaseGmsClient.SignOutCallbacks signOutCallbacks) {
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean providesSignIn() {
        return false;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean requiresAccount() {
        return false;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean requiresGooglePlayServices() {
        return false;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean requiresSignIn() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        if (r7 != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NonGmsServiceBrokerClient(android.content.Context r3, android.os.Looper r4, java.lang.String r5, java.lang.String r6, android.content.ComponentName r7, com.google.android.gms.common.api.internal.ConnectionCallbacks r8, com.google.android.gms.common.api.internal.OnConnectionFailedListener r9) {
        /*
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f28846i = r0
            r0 = 0
            r2.f28847j = r0
            r2.f28841d = r3
            ac.e r3 = new ac.e
            r1 = 0
            r3.<init>(r4, r1)
            r2.f28843f = r3
            r2.f28842e = r8
            r2.f28844g = r9
            if (r5 == 0) goto L1f
            if (r6 == 0) goto L1f
            if (r7 != 0) goto L28
            r7 = r0
            goto L21
        L1f:
            if (r7 == 0) goto L28
        L21:
            r2.f28838a = r5
            r2.f28839b = r6
            r2.f28840c = r7
            return
        L28:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            java.lang.String r4 = "Must specify either package or component, but not both"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.NonGmsServiceBrokerClient.<init>(android.content.Context, android.os.Looper, java.lang.String, java.lang.String, android.content.ComponentName, com.google.android.gms.common.api.internal.ConnectionCallbacks, com.google.android.gms.common.api.internal.OnConnectionFailedListener):void");
    }

    public NonGmsServiceBrokerClient(Context context, Looper looper, String str, String str2, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
        this(context, looper, str, str2, null, connectionCallbacks, onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void disconnect(String str) {
        a();
        this.f28847j = str;
        disconnect();
    }
}
