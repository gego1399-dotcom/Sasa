package com.shakebugs.shake.network;

import Gl.D;
import Gl.G;
import Gl.I;
import Gl.r;
import Gl.u;
import Gl.v;
import Gl.w;
import Ll.f;
import Vl.C1019j;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import com.shakebugs.shake.internal.AbstractC2754j1;
import com.shakebugs.shake.internal.AbstractC2792t0;
import com.shakebugs.shake.internal.C2762l1;
import com.shakebugs.shake.internal.InterfaceC2803w1;
import com.shakebugs.shake.internal.d4;
import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import com.shakebugs.shake.internal.o4;
import com.shakebugs.shake.internal.r4;
import com.shakebugs.shake.internal.t7;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* loaded from: classes4.dex */
public class ShakeNetworkInterceptor implements v {
    private boolean bodyHasUnknownEncoding(r rVar) {
        String f6 = rVar.f("Content-Encoding");
        return (f6 == null || f6.equalsIgnoreCase("identity") || f6.equalsIgnoreCase("gzip")) ? false : true;
    }

    private NetworkRequest generateNetworkRequest(D d7, I i10, String str, long j10, String str2, String str3) {
        String str4 = d7.f5830b;
        if (i10 != null) {
            str2 = String.valueOf(i10.f5855d);
        } else if ("".equals(str2)) {
            str2 = "";
        }
        String str5 = d7.f5829a.f5989i;
        String stringifyRequestBody = stringifyRequestBody(d7);
        Map<String, String> a2 = r4.a(d7.f5831c.s());
        if (i10 != null) {
            str3 = stringifyResponseBody(i10);
        } else if ("".equals(str3)) {
            str3 = "";
        }
        Map<String, String> hashMap = new HashMap<>();
        if (i10 != null) {
            hashMap = r4.a(i10.f5857f.s());
        }
        long currentTimeMillis = System.currentTimeMillis() - j10;
        NetworkRequest networkRequest = new NetworkRequest();
        networkRequest.setMethod(str4);
        networkRequest.setStatusCode(str2);
        networkRequest.setUrl(str5);
        networkRequest.setRequestBody(stringifyRequestBody);
        networkRequest.setRequestHeaders(a2);
        networkRequest.setResponseBody(str3);
        networkRequest.setResponseHeaders(hashMap);
        networkRequest.setTimestamp(str);
        networkRequest.setDuration(currentTimeMillis);
        return networkRequest;
    }

    private void insertNetworkRequest(NetworkRequest networkRequest) {
        o4 r5 = t7.r();
        if (r5 != null) {
            r5.a(networkRequest, true);
        }
    }

    private Boolean isConnectionOn() {
        if (AbstractC2792t0.b() == null) {
            return Boolean.FALSE;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) AbstractC2792t0.b().getSystemService("connectivity");
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        boolean z5 = false;
        if (networkCapabilities != null && (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0))) {
            z5 = true;
        }
        return Boolean.valueOf(z5);
    }

    private Boolean isInternetAvailable() {
        try {
            Socket socket = new Socket();
            socket.connect(new InetSocketAddress("8.8.8.8", 53), 1500);
            socket.close();
            return Boolean.TRUE;
        } catch (IOException unused) {
            return Boolean.FALSE;
        }
    }

    private boolean isShakeInitialized() {
        InterfaceC2803w1 j10 = t7.j();
        if (j10 != null) {
            return j10.h();
        }
        return false;
    }

    private String stringifyRequestBody(D d7) {
        G g8 = d7.f5832d;
        Charset charset = StandardCharsets.UTF_8;
        if (g8 == null) {
            return "";
        }
        if (bodyHasUnknownEncoding(d7.f5831c)) {
            return "UNKNOWN ENCODING";
        }
        C1019j c1019j = new C1019j();
        try {
            g8.c(c1019j);
        } catch (Exception e10) {
            d4.a("Failed to write request body buffer", e10);
        }
        w b7 = g8.b();
        if (b7 != null) {
            charset = b7.a(charset);
        }
        return (!AbstractC2754j1.a(c1019j) || charset == null) ? "BINARY DATA" : c1019j.l(c1019j.f17162b, charset);
    }

    private String stringifyResponseBody(I i10) {
        if (i10.f5858g != null) {
            try {
                return i10.d().d();
            } catch (IOException e10) {
                d4.a("Failed retrieving response body", e10);
            }
        }
        return "";
    }

    @Override // Gl.v
    public I intercept(u uVar) {
        if (!isShakeInitialized()) {
            f fVar = (f) uVar;
            return fVar.b(fVar.f9903e);
        }
        f fVar2 = (f) uVar;
        D d7 = fVar2.f9903e;
        String a2 = C2762l1.a();
        long currentTimeMillis = System.currentTimeMillis();
        try {
            I b7 = ((f) uVar).b(d7);
            insertNetworkRequest(generateNetworkRequest(d7, b7, a2, currentTimeMillis, "", ""));
            return b7;
        } catch (SocketTimeoutException e10) {
            d4.a("Network request error", e10);
            insertNetworkRequest(generateNetworkRequest(d7, null, a2, currentTimeMillis, "t/o", "The request timed out."));
            throw e10;
        } catch (InterruptedIOException e11) {
            d4.a("Network request error", e11);
            insertNetworkRequest(generateNetworkRequest(d7, null, a2, currentTimeMillis, "t/o", "The request was interrupted."));
            throw e11;
        } catch (IOException e12) {
            d4.a("Network request error", e12);
            insertNetworkRequest(!fVar2.f9899a.f9321o ? isConnectionOn().booleanValue() ? !isInternetAvailable().booleanValue() ? generateNetworkRequest(d7, null, a2, currentTimeMillis, "n/r", "No internet available.") : generateNetworkRequest(d7, null, a2, currentTimeMillis, "n/r", String.valueOf(e12.getLocalizedMessage())) : generateNetworkRequest(d7, null, a2, currentTimeMillis, "n/r", "No network connection.") : generateNetworkRequest(d7, null, a2, currentTimeMillis, "n/r", "The request was canceled."));
            throw e12;
        } catch (NoSuchElementException e13) {
            d4.a("Network request error", e13);
            insertNetworkRequest(generateNetworkRequest(d7, null, a2, currentTimeMillis, "t/o", "No route available."));
            throw e13;
        } catch (Exception e14) {
            d4.a("Network request error", e14);
            insertNetworkRequest(generateNetworkRequest(d7, null, a2, currentTimeMillis, "t/o", String.valueOf(e14.getLocalizedMessage())));
            throw e14;
        }
    }
}
