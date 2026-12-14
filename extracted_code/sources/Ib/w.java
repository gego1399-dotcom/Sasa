package Ib;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import android.os.UserHandle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class w implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f7790a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public int f7791b = 2;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7792c;

    /* renamed from: d, reason: collision with root package name */
    public IBinder f7793d;

    /* renamed from: e, reason: collision with root package name */
    public final v f7794e;

    /* renamed from: f, reason: collision with root package name */
    public ComponentName f7795f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f7796g;

    public w(x xVar, v vVar) {
        this.f7796g = xVar;
        this.f7794e = vVar;
    }

    public final ConnectionResult a(String str, Executor executor) {
        try {
            Intent a2 = s.a(this.f7796g.f7798h, this.f7794e);
            this.f7791b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (PlatformVersion.isAtLeastS()) {
                StrictMode.setVmPolicy(Sb.a.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                x xVar = this.f7796g;
                ConnectionTracker connectionTracker = xVar.f7801k;
                Context context = xVar.f7798h;
                v vVar = this.f7794e;
                try {
                    boolean b7 = connectionTracker.b(context, str, a2, this, 4225, executor);
                    this.f7792c = b7;
                    if (b7) {
                        xVar.f7799i.sendMessageDelayed(xVar.f7799i.obtainMessage(1, vVar), xVar.m);
                        ConnectionResult connectionResult = ConnectionResult.RESULT_SUCCESS;
                        StrictMode.setVmPolicy(vmPolicy);
                        return connectionResult;
                    }
                    this.f7791b = 2;
                    try {
                        xVar.f7801k.unbindService(xVar.f7798h, this);
                    } catch (IllegalArgumentException unused) {
                    }
                    ConnectionResult connectionResult2 = new ConnectionResult(16, null, null);
                    StrictMode.setVmPolicy(vmPolicy);
                    return connectionResult2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    StrictMode.setVmPolicy(vmPolicy);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (r e10) {
            return e10.f7780a;
        }
    }

    public final ConnectionResult b(String str, UserHandle userHandle) {
        x xVar;
        ConnectionTracker connectionTracker;
        Context context;
        v vVar;
        try {
            Intent a2 = s.a(this.f7796g.f7798h, this.f7794e);
            this.f7791b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (PlatformVersion.isAtLeastS()) {
                StrictMode.setVmPolicy(Sb.a.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                xVar = this.f7796g;
                connectionTracker = xVar.f7801k;
                context = xVar.f7798h;
                vVar = this.f7794e;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                boolean a10 = connectionTracker.a(context, str, a2, this, userHandle);
                this.f7792c = a10;
                if (!a10) {
                    this.f7791b = 2;
                    ConnectionResult connectionResult = new ConnectionResult(16, null, null);
                    StrictMode.setVmPolicy(vmPolicy);
                    return connectionResult;
                }
                xVar.f7799i.sendMessageDelayed(xVar.f7799i.obtainMessage(1, vVar), xVar.m);
                ConnectionResult connectionResult2 = ConnectionResult.RESULT_SUCCESS;
                StrictMode.setVmPolicy(vmPolicy);
                return connectionResult2;
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                StrictMode.setVmPolicy(vmPolicy);
                throw th4;
            }
        } catch (r e10) {
            return e10.f7780a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        x xVar = this.f7796g;
        synchronized (xVar.f7797g) {
            try {
                xVar.f7799i.removeMessages(1, this.f7794e);
                this.f7793d = iBinder;
                this.f7795f = componentName;
                Iterator it = this.f7790a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f7791b = 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        x xVar = this.f7796g;
        synchronized (xVar.f7797g) {
            try {
                xVar.f7799i.removeMessages(1, this.f7794e);
                this.f7793d = null;
                this.f7795f = componentName;
                Iterator it = this.f7790a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f7791b = 2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
