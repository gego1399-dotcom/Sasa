package vh;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import io.sentry.android.core.D0;
import io.sentry.android.core.internal.util.n;
import nc.J0;

/* renamed from: vh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5063a extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f56842a;

    public C5063a(b bVar) {
        this.f56842a = bVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        b bVar = this.f56842a;
        bVar.f56845c.post(new n(5, bVar, J0.k(((ConnectivityManager) bVar.f56843a.f52359b).getNetworkCapabilities(network))));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        b bVar = this.f56842a;
        bVar.f56843a.getClass();
        bVar.f56845c.post(new n(5, bVar, J0.k(networkCapabilities)));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        b bVar = this.f56842a;
        bVar.f56845c.postDelayed(new D0(13, bVar), 500L);
    }
}
