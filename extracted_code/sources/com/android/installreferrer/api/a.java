package com.android.installreferrer.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.android.installreferrer.commons.InstallReferrerCommons;
import vb.AbstractBinderC5048b;
import vb.C5047a;
import vb.InterfaceC5049c;

/* loaded from: classes3.dex */
public final class a implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final InstallReferrerStateListener f24283a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f24284b;

    public a(b bVar, InstallReferrerStateListener installReferrerStateListener) {
        this.f24284b = bVar;
        if (installReferrerStateListener == null) {
            throw new RuntimeException("Please specify a listener to know when setup is done.");
        }
        this.f24283a = installReferrerStateListener;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC5049c c5047a;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service connected.");
        int i10 = AbstractBinderC5048b.f56788a;
        if (iBinder == null) {
            c5047a = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            c5047a = queryLocalInterface instanceof InterfaceC5049c ? (InterfaceC5049c) queryLocalInterface : new C5047a(iBinder);
        }
        b bVar = this.f24284b;
        bVar.f24287c = c5047a;
        bVar.f24285a = 2;
        this.f24283a.onInstallReferrerSetupFinished(0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Install Referrer service disconnected.");
        b bVar = this.f24284b;
        bVar.f24287c = null;
        bVar.f24285a = 0;
        this.f24283a.onInstallReferrerServiceDisconnected();
    }
}
