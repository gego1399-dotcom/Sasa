package R6;

import O4.y;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.google.firebase.messaging.C2637g;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class o extends ConnectivityManager.NetworkCallback {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f13775c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13776a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13777b;

    public /* synthetic */ o(int i10, Object obj) {
        this.f13776a = i10;
        this.f13777b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.f13776a) {
            case 0:
                Y6.m.f().post(new n(true, 0, this));
                break;
            case 3:
                C2637g.d((C2637g) this.f13777b, network, true);
                break;
            default:
                super.onAvailable(network);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onBlockedStatusChanged(Network network, boolean z5) {
        switch (this.f13776a) {
            case 2:
                Intrinsics.d(network, "network");
                if (Intrinsics.areEqual(network, ((U4.h) this.f13777b).f16092f.getActiveNetwork())) {
                    y c2 = y.c();
                    String str = U4.g.f16091a;
                    c2.getClass();
                    U4.h hVar = (U4.h) this.f13777b;
                    Object obj = hVar.f16089e;
                    if (obj == null) {
                        obj = hVar.a();
                    }
                    S4.e eVar = (S4.e) obj;
                    U4.h hVar2 = (U4.h) this.f13777b;
                    synchronized (hVar2.f16093g) {
                        if (hVar2.f16094h == z5) {
                            return;
                        }
                        hVar2.f16094h = z5;
                        Unit unit = Unit.INSTANCE;
                        ((U4.h) this.f13777b).b(new S4.e(eVar.f15001a, eVar.f15002b, eVar.f15003c, eVar.f15004d, z5));
                        return;
                    }
                }
                return;
            default:
                super.onBlockedStatusChanged(network, z5);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.f13776a) {
            case 1:
                Intrinsics.d(network, "network");
                Intrinsics.d(networkCapabilities, "networkCapabilities");
                y c2 = y.c();
                int i10 = S4.l.f15021a;
                c2.getClass();
                ((C5.q) this.f13777b).invoke(S4.a.f14998a);
                break;
            case 2:
                Intrinsics.d(network, "network");
                Intrinsics.d(networkCapabilities, "capabilities");
                y c4 = y.c();
                String str = U4.g.f16091a;
                networkCapabilities.toString();
                c4.getClass();
                U4.h hVar = (U4.h) this.f13777b;
                hVar.b(U4.g.b(hVar.f16092f, hVar.f16094h));
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        int i10 = this.f13776a;
        Object obj = this.f13777b;
        switch (i10) {
            case 0:
                Y6.m.f().post(new n(false, 0, this));
                break;
            case 1:
                Intrinsics.d(network, "network");
                y c2 = y.c();
                int i11 = S4.l.f15021a;
                c2.getClass();
                ((C5.q) obj).invoke(new S4.b(7));
                break;
            case 2:
                Intrinsics.d(network, "network");
                y c4 = y.c();
                String str = U4.g.f16091a;
                c4.getClass();
                ((U4.h) obj).b(new S4.e(false, false, false, false, false));
                break;
            default:
                C2637g.d((C2637g) obj, network, false);
                break;
        }
    }

    public o(C5.q qVar) {
        this.f13776a = 1;
        this.f13777b = qVar;
    }
}
