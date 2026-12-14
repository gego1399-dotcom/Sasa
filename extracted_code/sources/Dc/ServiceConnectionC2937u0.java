package dc;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.stats.ConnectionTracker;

/* renamed from: dc.u0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ServiceConnectionC2937u0 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f42268a;

    /* renamed from: b, reason: collision with root package name */
    public final ConnectionTracker f42269b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f42270c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f42271d;

    /* renamed from: e, reason: collision with root package name */
    public W f42272e;

    public ServiceConnectionC2937u0(Context context) {
        ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
        this.f42270c = false;
        this.f42271d = false;
        this.f42268a = context;
        this.f42269b = connectionTracker;
    }

    public final boolean a() {
        if (this.f42270c) {
            return true;
        }
        synchronized (this) {
            try {
                if (this.f42270c) {
                    return true;
                }
                if (!this.f42271d) {
                    Intent intent = new Intent("ignored");
                    intent.setAction(null);
                    intent.setClassName(this.f42268a.getPackageName(), "com.google.android.gms.tagmanager.TagManagerService");
                    if (!this.f42269b.bindService(this.f42268a, intent, this, 1)) {
                        return false;
                    }
                    this.f42271d = true;
                }
                while (this.f42271d) {
                    try {
                        wait();
                        this.f42271d = false;
                    } catch (InterruptedException e10) {
                        AbstractC2931r0.w("Error connecting to TagManagerService", e10);
                        this.f42271d = false;
                    }
                }
                return this.f42270c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        W y6;
        synchronized (this) {
            if (iBinder == null) {
                y6 = null;
            } else {
                try {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.tagmanager.internal.ITagManagerService");
                    y6 = queryLocalInterface instanceof W ? (W) queryLocalInterface : new Y(iBinder);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f42272e = y6;
            this.f42270c = true;
            this.f42271d = false;
            notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this) {
            this.f42272e = null;
            this.f42270c = false;
            this.f42271d = false;
        }
    }
}
