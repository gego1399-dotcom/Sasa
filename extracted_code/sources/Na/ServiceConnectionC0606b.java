package Na;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.measurement.S2;
import com.google.android.gms.internal.measurement.T2;
import com.google.android.gms.internal.measurement.U2;
import dc.RunnableC2926o0;
import java.io.Serializable;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import nc.C4366a0;
import nc.C4384g0;
import nc.C4390i0;

/* renamed from: Na.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ServiceConnectionC0606b implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10648a;

    /* renamed from: b, reason: collision with root package name */
    public final Serializable f10649b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f10650c;

    public ServiceConnectionC0606b(C4366a0 c4366a0, String str) {
        this.f10648a = 1;
        this.f10650c = c4366a0;
        this.f10649b = str;
    }

    private final void b(ComponentName componentName) {
    }

    public IBinder a() {
        if (((AtomicBoolean) this.f10649b).compareAndSet(true, true)) {
            throw new IllegalStateException("Binder already consumed");
        }
        Object take = ((LinkedBlockingDeque) this.f10650c).take();
        Intrinsics.c(take, "queue.take()");
        return (IBinder) take;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i10 = this.f10648a;
        Object obj = this.f10650c;
        switch (i10) {
            case 0:
                if (iBinder != null) {
                    try {
                        ((LinkedBlockingDeque) obj).put(iBinder);
                        break;
                    } catch (InterruptedException unused) {
                        return;
                    }
                }
                break;
            default:
                C4366a0 c4366a0 = (C4366a0) obj;
                if (iBinder == null) {
                    nc.S s6 = c4366a0.f52567a.f52673g;
                    C4390i0.m(s6);
                    s6.f52431j.b("Install Referrer connection returned with null binder");
                    break;
                } else {
                    try {
                        int i11 = T2.f29976a;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                        U2 s22 = queryLocalInterface instanceof U2 ? (U2) queryLocalInterface : new S2(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService", 2);
                        C4390i0 c4390i0 = c4366a0.f52567a;
                        nc.S s10 = c4390i0.f52673g;
                        C4390i0.m(s10);
                        s10.f52434o.b("Install Referrer Service connected");
                        C4384g0 c4384g0 = c4390i0.f52674h;
                        C4390i0.m(c4384g0);
                        c4384g0.K(new RunnableC2926o0(this, s22, this));
                        break;
                    } catch (RuntimeException e10) {
                        nc.S s11 = c4366a0.f52567a.f52673g;
                        C4390i0.m(s11);
                        s11.f52431j.c(e10, "Exception occurred while calling Install Referrer API");
                        return;
                    }
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f10648a) {
            case 0:
                break;
            default:
                nc.S s6 = ((C4366a0) this.f10650c).f52567a.f52673g;
                C4390i0.m(s6);
                s6.f52434o.b("Install Referrer Service disconnected");
                break;
        }
    }

    public ServiceConnectionC0606b() {
        this.f10648a = 0;
        this.f10649b = new AtomicBoolean(false);
        this.f10650c = new LinkedBlockingDeque();
    }
}
