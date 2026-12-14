package nc;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import dc.RunnableC2926o0;

/* renamed from: nc.i1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC4391i1 implements ServiceConnection, BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f52690a;

    /* renamed from: b, reason: collision with root package name */
    public volatile M f52691b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4394j1 f52692c;

    public ServiceConnectionC4391i1(C4394j1 c4394j1) {
        this.f52692c = c4394j1;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        C4384g0 c4384g0 = ((C4390i0) this.f52692c.f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.G();
        synchronized (this) {
            try {
                Preconditions.checkNotNull(this.f52691b);
                InterfaceC4355C interfaceC4355C = (InterfaceC4355C) this.f52691b.getService();
                C4384g0 c4384g02 = ((C4390i0) this.f52692c.f50144b).f52674h;
                C4390i0.m(c4384g02);
                c4384g02.K(new Eb.h(12, this, interfaceC4355C, false));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f52691b = null;
                this.f52690a = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        C4394j1 c4394j1 = this.f52692c;
        C4384g0 c4384g0 = ((C4390i0) c4394j1.f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.G();
        S s6 = ((C4390i0) c4394j1.f50144b).f52673g;
        if (s6 == null || !s6.f52767c) {
            s6 = null;
        }
        if (s6 != null) {
            s6.f52434o.c(connectionResult, "Service connection failed");
        }
        synchronized (this) {
            this.f52690a = false;
            this.f52691b = null;
        }
        C4384g0 c4384g02 = ((C4390i0) this.f52692c.f50144b).f52674h;
        C4390i0.m(c4384g02);
        c4384g02.K(new RunnableC2926o0(20, this, connectionResult));
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i10) {
        C4390i0 c4390i0 = (C4390i0) this.f52692c.f50144b;
        C4384g0 c4384g0 = c4390i0.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.G();
        S s6 = c4390i0.f52673g;
        C4390i0.m(s6);
        s6.n.b("Service connection suspended");
        C4384g0 c4384g02 = c4390i0.f52674h;
        C4390i0.m(c4384g02);
        c4384g02.K(new g3.n(21, this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C4384g0 c4384g0 = ((C4390i0) this.f52692c.f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.G();
        synchronized (this) {
            if (iBinder == null) {
                this.f52690a = false;
                S s6 = ((C4390i0) this.f52692c.f50144b).f52673g;
                C4390i0.m(s6);
                s6.f52428g.b("Service connected with null binder");
                return;
            }
            Object obj = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    obj = queryLocalInterface instanceof InterfaceC4355C ? (InterfaceC4355C) queryLocalInterface : new C4353A(iBinder);
                    S s10 = ((C4390i0) this.f52692c.f50144b).f52673g;
                    C4390i0.m(s10);
                    s10.f52434o.b("Bound to IMeasurementService interface");
                } else {
                    S s11 = ((C4390i0) this.f52692c.f50144b).f52673g;
                    C4390i0.m(s11);
                    s11.f52428g.c(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                S s12 = ((C4390i0) this.f52692c.f50144b).f52673g;
                C4390i0.m(s12);
                s12.f52428g.b("Service connect failed to get IMeasurementService");
            }
            if (obj == null) {
                this.f52690a = false;
                try {
                    ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
                    C4394j1 c4394j1 = this.f52692c;
                    connectionTracker.unbindService(((C4390i0) c4394j1.f50144b).f52668b, c4394j1.f52697d);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                C4384g0 c4384g02 = ((C4390i0) this.f52692c.f50144b).f52674h;
                C4390i0.m(c4384g02);
                c4384g02.K(new RunnableC2926o0(18, this, obj));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C4390i0 c4390i0 = (C4390i0) this.f52692c.f50144b;
        C4384g0 c4384g0 = c4390i0.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.G();
        S s6 = c4390i0.f52673g;
        C4390i0.m(s6);
        s6.n.b("Service disconnected");
        C4384g0 c4384g02 = c4390i0.f52674h;
        C4390i0.m(c4384g02);
        c4384g02.K(new RunnableC2926o0(19, this, componentName));
    }
}
