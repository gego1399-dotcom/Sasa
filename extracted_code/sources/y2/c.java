package Y2;

import S0.C0;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;

/* loaded from: classes3.dex */
public final class c extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public boolean f18591a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f18592b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0 f18593c;

    public c(C0 c0) {
        this.f18593c = c0;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        ((Handler) this.f18593c.f14640e).post(new b(this, 0));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z5) {
        if (z5) {
            return;
        }
        ((Handler) this.f18593c.f14640e).post(new b(this, 1));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        boolean hasCapability = networkCapabilities.hasCapability(16);
        boolean z5 = this.f18591a;
        C0 c0 = this.f18593c;
        if (z5 && this.f18592b == hasCapability) {
            if (hasCapability) {
                ((Handler) c0.f14640e).post(new b(this, 1));
            }
        } else {
            this.f18591a = true;
            this.f18592b = hasCapability;
            ((Handler) c0.f14640e).post(new b(this, 0));
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        ((Handler) this.f18593c.f14640e).post(new b(this, 0));
    }
}
