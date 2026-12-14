package dc;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;

/* renamed from: dc.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ServiceConnectionC2915j implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public volatile C2940w f42134a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f42135b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2913i f42136c;

    public ServiceConnectionC2915j(C2913i c2913i) {
        this.f42136c = c2913i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Preconditions.checkMainThread("AnalyticsServiceConnection.onServiceConnected");
        synchronized (this) {
            try {
                if (iBinder == null) {
                    this.f42136c.a3("Service connected with null binder");
                    return;
                }
                C2940w c2940w = null;
                try {
                    String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                    if ("com.google.android.gms.analytics.internal.IAnalyticsService".equals(interfaceDescriptor)) {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.analytics.internal.IAnalyticsService");
                        c2940w = queryLocalInterface instanceof C2940w ? (C2940w) queryLocalInterface : new C2940w(iBinder, "com.google.android.gms.analytics.internal.IAnalyticsService", 3);
                        this.f42136c.Y2("Bound to IAnalyticsService interface");
                    } else {
                        this.f42136c.X2(interfaceDescriptor, "Got binder with a wrong descriptor");
                    }
                } catch (RemoteException unused) {
                    this.f42136c.a3("Service connect failed to get IAnalyticsService");
                }
                if (c2940w == null) {
                    try {
                        ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
                        C2913i c2913i = this.f42136c;
                        connectionTracker.unbindService((Context) ((C2907f) c2913i.f1059a).f42076a, c2913i.f42125c);
                    } catch (IllegalArgumentException unused2) {
                    }
                } else if (this.f42135b) {
                    this.f42134a = c2940w;
                } else {
                    this.f42136c.Z2("onServiceConnected received after the timeout limit");
                    this.f42136c.T2().a(new md.K(26, this, c2940w, false));
                }
            } finally {
                notifyAll();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Preconditions.checkMainThread("AnalyticsServiceConnection.onServiceDisconnected");
        this.f42136c.T2().a(new md.K(27, this, componentName, false));
    }
}
