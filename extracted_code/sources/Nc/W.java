package nc;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.internal.measurement.L4;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class W extends y1 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f52469e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W(E1 e12, int i10) {
        super(e12);
        this.f52469e = i10;
    }

    private final void G() {
    }

    private final void H() {
    }

    @Override // nc.y1
    public final void E() {
        int i10 = this.f52469e;
    }

    public boolean F() {
        C();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((C4390i0) this.f50144b).f52668b.getSystemService("connectivity");
        NetworkInfo networkInfo = null;
        if (connectivityManager != null) {
            try {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return networkInfo != null && networkInfo.isConnected();
    }

    public void I(String str, z1 z1Var, L4 l42, U u) {
        String str2;
        URL url;
        byte[] a2;
        C4384g0 c4384g0;
        Map map;
        String str3 = z1Var.f53009a;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        B();
        C();
        try {
            url = new URI(str3).toURL();
            this.f52883c.k0();
            a2 = l42.a();
            c4384g0 = c4390i0.f52674h;
            C4390i0.m(c4384g0);
            map = z1Var.f53010b;
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            str2 = str;
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            str2 = str;
        }
        try {
            c4384g0.N(new V(this, str2, url, a2, map, u));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.d(S.J(str2), str3, "Failed to parse URL. Not uploading MeasurementBatch. appId");
        }
    }
}
