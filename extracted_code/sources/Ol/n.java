package Ol;

import Rd.A0;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public static volatile n f11589a;

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f11590b;

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        if (r0 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a1, code lost:
    
        if (r0 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bc, code lost:
    
        if (r0 != null) goto L45;
     */
    static {
        /*
            boolean r0 = xe.C5200d.k()
            r1 = 0
            if (r0 == 0) goto L6e
            java.util.Map r0 = Pl.c.f12511b
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L11:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L57
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            java.util.logging.Logger r3 = java.util.logging.Logger.getLogger(r3)
            java.util.concurrent.CopyOnWriteArraySet r4 = Pl.c.f12510a
            boolean r4 = r4.add(r3)
            if (r4 == 0) goto L11
            r3.setUseParentHandlers(r1)
            r4 = 3
            boolean r4 = android.util.Log.isLoggable(r2, r4)
            if (r4 == 0) goto L42
            java.util.logging.Level r2 = java.util.logging.Level.FINE
            goto L4e
        L42:
            r4 = 4
            boolean r2 = android.util.Log.isLoggable(r2, r4)
            if (r2 == 0) goto L4c
            java.util.logging.Level r2 = java.util.logging.Level.INFO
            goto L4e
        L4c:
            java.util.logging.Level r2 = java.util.logging.Level.WARNING
        L4e:
            r3.setLevel(r2)
            Pl.d r2 = Pl.d.f12512a
            r3.addHandler(r2)
            goto L11
        L57:
            boolean r0 = Ol.a.f11565d
            if (r0 == 0) goto L61
            Ol.a r0 = new Ol.a
            r0.<init>()
            goto L62
        L61:
            r0 = 0
        L62:
            if (r0 != 0) goto Ld4
            boolean r0 = Ol.c.f11569e
            Ol.c r0 = Zl.b.k()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto Ld4
        L6e:
            java.security.Provider[] r0 = java.security.Security.getProviders()
            r0 = r0[r1]
            java.lang.String r0 = r0.getName()
            java.lang.String r2 = "Conscrypt"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L89
            boolean r0 = Ol.h.f11576d
            Ol.h r0 = Ol.f.b()
            if (r0 == 0) goto L89
            goto Ld4
        L89:
            java.security.Provider[] r0 = java.security.Security.getProviders()
            r0 = r0[r1]
            java.lang.String r0 = r0.getName()
            java.lang.String r2 = "BC"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto La4
            boolean r0 = Ol.e.f11573d
            Ol.e r0 = Ol.d.m()
            if (r0 == 0) goto La4
            goto Ld4
        La4:
            java.security.Provider[] r0 = java.security.Security.getProviders()
            r0 = r0[r1]
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = "OpenJSSE"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lbf
            boolean r0 = Ol.m.f11587d
            Ol.m r0 = Ol.l.n()
            if (r0 == 0) goto Lbf
            goto Ld4
        Lbf:
            boolean r0 = Ol.k.f11586c
            Ol.k r0 = android.support.v4.media.session.a.i()
            if (r0 == 0) goto Lc8
            goto Ld4
        Lc8:
            Ol.j r0 = a.AbstractC1046a.m()
            if (r0 == 0) goto Lcf
            goto Ld4
        Lcf:
            Ol.n r0 = new Ol.n
            r0.<init>()
        Ld4:
            Ol.n.f11589a = r0
            java.lang.Class<Gl.A> r0 = Gl.A.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            Ol.n.f11590b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ol.n.<clinit>():void");
    }

    public static void i(String message, Throwable th2, int i10) {
        Intrinsics.d(message, "message");
        f11590b.log(i10 == 5 ? Level.WARNING : Level.INFO, message, th2);
    }

    public static /* synthetic */ void j(n nVar, String str, int i10) {
        int i11 = (i10 & 2) != 0 ? 4 : 5;
        nVar.getClass();
        i(str, null, i11);
    }

    public void a(SSLSocket sSLSocket) {
    }

    public A0 b(X509TrustManager x509TrustManager) {
        return new Sl.a(c(x509TrustManager));
    }

    public Sl.d c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        Intrinsics.c(acceptedIssuers, "trustManager.acceptedIssuers");
        return new Sl.b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(SSLSocket sSLSocket, String str, List protocols) {
        Intrinsics.d(protocols, "protocols");
    }

    public void e(Socket socket, InetSocketAddress address, int i10) {
        Intrinsics.d(address, "address");
        socket.connect(address, i10);
    }

    public String f(SSLSocket sSLSocket) {
        return null;
    }

    public Object g() {
        if (f11590b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean h(String hostname) {
        Intrinsics.d(hostname, "hostname");
        return true;
    }

    public void k(Object obj, String message) {
        Intrinsics.d(message, "message");
        if (obj == null) {
            message = message.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        i(message, (Throwable) obj, 5);
    }

    public SSLContext l() {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        Intrinsics.c(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory m(X509TrustManager trustManager) {
        Intrinsics.d(trustManager, "trustManager");
        try {
            SSLContext l10 = l();
            l10.init(null, new TrustManager[]{trustManager}, null);
            SSLSocketFactory socketFactory = l10.getSocketFactory();
            Intrinsics.c(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e10) {
            throw new AssertionError("No System TLS: " + e10, e10);
        }
    }

    public X509TrustManager n() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        Intrinsics.checkNotNull(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                Intrinsics.b(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        String arrays = Arrays.toString(trustManagers);
        Intrinsics.c(arrays, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(arrays).toString());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
