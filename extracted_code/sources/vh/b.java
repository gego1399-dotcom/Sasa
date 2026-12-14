package vh;

import Sh.g;
import Sh.h;
import Sh.i;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import io.sentry.android.core.internal.util.n;
import nc.J0;

/* loaded from: classes.dex */
public final class b extends BroadcastReceiver implements i {

    /* renamed from: a, reason: collision with root package name */
    public final J0 f56843a;

    /* renamed from: b, reason: collision with root package name */
    public h f56844b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f56845c = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    public C5063a f56846d;

    public b(Context context, J0 j02) {
        this.f56843a = j02;
    }

    @Override // Sh.i
    public final void onCancel(Object obj) {
        C5063a c5063a = this.f56846d;
        if (c5063a != null) {
            try {
                ((ConnectivityManager) this.f56843a.f52359b).unregisterNetworkCallback(c5063a);
            } catch (Exception unused) {
            } finally {
                this.f56846d = null;
            }
        }
    }

    @Override // Sh.i
    public final void onListen(Object obj, g gVar) {
        this.f56844b = (h) gVar;
        C5063a c5063a = new C5063a(this);
        this.f56846d = c5063a;
        J0 j02 = this.f56843a;
        ((ConnectivityManager) j02.f52359b).registerDefaultNetworkCallback(c5063a);
        ConnectivityManager connectivityManager = (ConnectivityManager) j02.f52359b;
        this.f56845c.post(new n(5, this, J0.k(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()))));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        h hVar = this.f56844b;
        if (hVar != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f56843a.f52359b;
            hVar.success(J0.k(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
        }
    }
}
