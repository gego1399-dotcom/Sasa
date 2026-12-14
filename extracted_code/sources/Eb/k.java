package Eb;

import ac.HandlerC1144e;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class k implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public int f4187a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Messenger f4188b;

    /* renamed from: c, reason: collision with root package name */
    public Ae.d f4189c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f4190d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f4191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f4192f;

    public k(n nVar) {
        this.f4192f = nVar;
        HandlerC1144e handlerC1144e = new HandlerC1144e(Looper.getMainLooper(), new j(0, this));
        Looper.getMainLooper();
        this.f4188b = new Messenger(handlerC1144e);
        this.f4190d = new ArrayDeque();
        this.f4191e = new SparseArray();
    }

    public final synchronized void a(String str) {
        b(str, null);
    }

    public final synchronized void b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Disconnected: ".concat(String.valueOf(str));
            }
            int i10 = this.f4187a;
            if (i10 == 0) {
                throw new IllegalStateException();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f4187a = 4;
                return;
            }
            Log.isLoggable("MessengerIpcClient", 2);
            this.f4187a = 4;
            ConnectionTracker.getInstance().unbindService((Context) this.f4192f.f4200b, this);
            m mVar = new m(str, securityException);
            Iterator it = this.f4190d.iterator();
            while (it.hasNext()) {
                ((l) it.next()).b(mVar);
            }
            this.f4190d.clear();
            for (int i11 = 0; i11 < this.f4191e.size(); i11++) {
                ((l) this.f4191e.valueAt(i11)).b(mVar);
            }
            this.f4191e.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c() {
        if (this.f4187a == 2 && this.f4190d.isEmpty() && this.f4191e.size() == 0) {
            Log.isLoggable("MessengerIpcClient", 2);
            this.f4187a = 3;
            ConnectionTracker.getInstance().unbindService((Context) this.f4192f.f4200b, this);
        }
    }

    public final synchronized boolean d(l lVar) {
        int i10 = this.f4187a;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f4190d.add(lVar);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            this.f4190d.add(lVar);
            ((ScheduledExecutorService) this.f4192f.f4201c).execute(new i(this, 0));
            return true;
        }
        this.f4190d.add(lVar);
        Preconditions.checkState(this.f4187a == 0);
        Log.isLoggable("MessengerIpcClient", 2);
        this.f4187a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (ConnectionTracker.getInstance().bindService((Context) this.f4192f.f4200b, intent, this, 1)) {
                ((ScheduledExecutorService) this.f4192f.f4201c).schedule(new i(this, 1), 30L, TimeUnit.SECONDS);
            } else {
                a("Unable to bind to service");
            }
        } catch (SecurityException e10) {
            b("Unable to bind to service", e10);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.isLoggable("MessengerIpcClient", 2);
        ((ScheduledExecutorService) this.f4192f.f4201c).execute(new h(0, this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.isLoggable("MessengerIpcClient", 2);
        ((ScheduledExecutorService) this.f4192f.f4201c).execute(new Dc.f(3, this));
    }
}
