package Ib;

import ac.HandlerC1144e;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Looper;
import android.os.UserHandle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class x extends GmsClientSupervisor {

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f7797g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final Context f7798h;

    /* renamed from: i, reason: collision with root package name */
    public volatile HandlerC1144e f7799i;

    /* renamed from: j, reason: collision with root package name */
    public final Eb.j f7800j;

    /* renamed from: k, reason: collision with root package name */
    public final ConnectionTracker f7801k;

    /* renamed from: l, reason: collision with root package name */
    public final long f7802l;
    public final long m;
    public volatile Executor n;

    public x(Context context, Looper looper, Executor executor) {
        Eb.j jVar = new Eb.j(1, this);
        this.f7800j = jVar;
        this.f7798h = context.getApplicationContext();
        this.f7799i = new HandlerC1144e(looper, jVar);
        this.f7801k = ConnectionTracker.getInstance();
        this.f7802l = 5000L;
        this.m = 300000L;
        this.n = executor;
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    public final ConnectionResult a(v vVar, ServiceConnection serviceConnection, String str, Executor executor) {
        ConnectionResult connectionResult;
        Preconditions.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.f7797g;
        synchronized (hashMap) {
            try {
                w wVar = (w) hashMap.get(vVar);
                if (executor == null) {
                    executor = this.n;
                }
                if (wVar == null) {
                    wVar = new w(this, vVar);
                    wVar.f7790a.put(serviceConnection, serviceConnection);
                    UserHandle userHandle = vVar.f7789e;
                    connectionResult = (userHandle == null || Build.VERSION.SDK_INT < 33) ? wVar.a(str, executor) : wVar.b(str, userHandle);
                    hashMap.put(vVar, wVar);
                } else {
                    this.f7799i.removeMessages(0, vVar);
                    if (wVar.f7790a.containsKey(serviceConnection)) {
                        String vVar2 = vVar.toString();
                        StringBuilder sb2 = new StringBuilder(vVar2.length() + 81);
                        sb2.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb2.append(vVar2);
                        throw new IllegalStateException(sb2.toString());
                    }
                    wVar.f7790a.put(serviceConnection, serviceConnection);
                    int i10 = wVar.f7791b;
                    if (i10 == 1) {
                        serviceConnection.onServiceConnected(wVar.f7795f, wVar.f7793d);
                    } else if (i10 == 2) {
                        UserHandle userHandle2 = vVar.f7789e;
                        connectionResult = (userHandle2 == null || Build.VERSION.SDK_INT < 33) ? wVar.a(str, executor) : wVar.b(str, userHandle2);
                    }
                    connectionResult = null;
                }
                if (wVar.f7792c) {
                    return ConnectionResult.RESULT_SUCCESS;
                }
                if (connectionResult == null) {
                    connectionResult = new ConnectionResult(-1, null, null);
                }
                return connectionResult;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    public final void b(v vVar, ServiceConnection serviceConnection) {
        Preconditions.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.f7797g;
        synchronized (hashMap) {
            try {
                w wVar = (w) hashMap.get(vVar);
                if (wVar == null) {
                    String vVar2 = vVar.toString();
                    StringBuilder sb2 = new StringBuilder(vVar2.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(vVar2);
                    throw new IllegalStateException(sb2.toString());
                }
                if (!wVar.f7790a.containsKey(serviceConnection)) {
                    String vVar3 = vVar.toString();
                    StringBuilder sb3 = new StringBuilder(vVar3.length() + 76);
                    sb3.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb3.append(vVar3);
                    throw new IllegalStateException(sb3.toString());
                }
                wVar.f7790a.remove(serviceConnection);
                if (wVar.f7790a.isEmpty()) {
                    this.f7799i.sendMessageDelayed(this.f7799i.obtainMessage(0, vVar), this.f7802l);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
