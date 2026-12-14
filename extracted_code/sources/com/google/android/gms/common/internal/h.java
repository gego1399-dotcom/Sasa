package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public final class h implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final int f29094a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseGmsClient f29095b;

    public h(BaseGmsClient baseGmsClient, int i10) {
        this.f29095b = baseGmsClient;
        this.f29094a = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        BaseGmsClient baseGmsClient = this.f29095b;
        if (iBinder == null) {
            baseGmsClient.c();
            return;
        }
        synchronized (baseGmsClient.n) {
            try {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                baseGmsClient.f28997o = (queryLocalInterface == null || !(queryLocalInterface instanceof IGmsServiceBroker)) ? new f(iBinder) : (IGmsServiceBroker) queryLocalInterface;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        BaseGmsClient baseGmsClient2 = this.f29095b;
        int i10 = this.f29094a;
        baseGmsClient2.getClass();
        j jVar = new j(baseGmsClient2, 0, null);
        Handler handler = baseGmsClient2.f28996l;
        handler.sendMessage(handler.obtainMessage(7, i10, -1, jVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        BaseGmsClient baseGmsClient = this.f29095b;
        synchronized (baseGmsClient.n) {
            baseGmsClient.f28997o = null;
        }
        BaseGmsClient baseGmsClient2 = this.f29095b;
        int i10 = this.f29094a;
        Handler handler = baseGmsClient2.f28996l;
        handler.sendMessage(handler.obtainMessage(6, i10, 1));
    }
}
