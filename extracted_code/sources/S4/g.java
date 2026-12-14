package S4;

import O4.y;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class g extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final g f15006a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f15007b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f15008c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static NetworkCapabilities f15009d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f15010e;

    /* renamed from: f, reason: collision with root package name */
    public static Boolean f15011f;

    public static boolean a(NetworkRequest networkRequest, NetworkCapabilities networkCapabilities) {
        Boolean bool = f15011f;
        Intrinsics.checkNotNull(bool);
        return !bool.booleanValue() && networkRequest.canBeSatisfiedBy(networkCapabilities);
    }

    public static void b() {
        ArrayList arrayList = new ArrayList();
        synchronized (f15007b) {
            try {
                if (f15010e && f15011f != null) {
                    for (Map.Entry entry : f15008c.entrySet()) {
                        Function1 function1 = (Function1) entry.getKey();
                        NetworkRequest networkRequest = (NetworkRequest) entry.getValue();
                        g gVar = f15006a;
                        NetworkCapabilities networkCapabilities = f15009d;
                        gVar.getClass();
                        arrayList.add(new Pair(function1, a(networkRequest, networkCapabilities) ? a.f14998a : new b(7)));
                    }
                    Unit unit = Unit.INSTANCE;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        ((Function1) pair.f50799a).invoke((c) pair.f50800b);
                    }
                    return;
                }
                y c2 = y.c();
                int i10 = l.f15021a;
                c2.getClass();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z5) {
        Intrinsics.d(network, "network");
        y c2 = y.c();
        int i10 = l.f15021a;
        c2.getClass();
        synchronized (f15007b) {
            if (Intrinsics.areEqual(f15011f, Boolean.valueOf(z5))) {
                return;
            }
            f15011f = Boolean.valueOf(z5);
            Unit unit = Unit.INSTANCE;
            b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.d(network, "network");
        Intrinsics.d(networkCapabilities, "networkCapabilities");
        y c2 = y.c();
        int i10 = l.f15021a;
        c2.getClass();
        synchronized (f15007b) {
            f15009d = networkCapabilities;
            f15010e = true;
            Unit unit = Unit.INSTANCE;
        }
        b();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        Intrinsics.d(network, "network");
        y c2 = y.c();
        int i10 = l.f15021a;
        c2.getClass();
        synchronized (f15007b) {
            try {
                f15009d = null;
                Iterator it = f15008c.keySet().iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(new b(7));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
