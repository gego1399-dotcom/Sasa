package Kl;

import Gl.A;
import Gl.B;
import Gl.C0404a;
import Gl.C0410g;
import Gl.C0414k;
import Gl.C0418o;
import Gl.C0419p;
import Gl.H;
import Gl.I;
import Gl.M;
import Gl.t;
import Nl.D;
import Nl.EnumC0630b;
import Nl.r;
import Nl.s;
import Nl.z;
import P4.y;
import Rd.A0;
import Vl.AbstractC1011b;
import Vl.C;
import Vl.E;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class n extends Nl.i {

    /* renamed from: b, reason: collision with root package name */
    public final M f9332b;

    /* renamed from: c, reason: collision with root package name */
    public Socket f9333c;

    /* renamed from: d, reason: collision with root package name */
    public Socket f9334d;

    /* renamed from: e, reason: collision with root package name */
    public C0419p f9335e;

    /* renamed from: f, reason: collision with root package name */
    public B f9336f;

    /* renamed from: g, reason: collision with root package name */
    public r f9337g;

    /* renamed from: h, reason: collision with root package name */
    public E f9338h;

    /* renamed from: i, reason: collision with root package name */
    public C f9339i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f9340j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f9341k;

    /* renamed from: l, reason: collision with root package name */
    public int f9342l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f9343o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f9344p;

    /* renamed from: q, reason: collision with root package name */
    public long f9345q;

    public n(o connectionPool, M route) {
        Intrinsics.d(connectionPool, "connectionPool");
        Intrinsics.d(route, "route");
        this.f9332b = route;
        this.f9343o = 1;
        this.f9344p = new ArrayList();
        this.f9345q = Long.MAX_VALUE;
    }

    public static void d(A a2, M failedRoute, IOException failure) {
        Intrinsics.d(failedRoute, "failedRoute");
        Intrinsics.d(failure, "failure");
        if (failedRoute.f5874b.type() != Proxy.Type.DIRECT) {
            C0404a c0404a = failedRoute.f5873a;
            c0404a.f5889g.connectFailed(c0404a.f5890h.i(), failedRoute.f5874b.address(), failure);
        }
        C3.c cVar = a2.f5791A;
        synchronized (cVar) {
            ((LinkedHashSet) cVar.f2418a).add(failedRoute);
        }
    }

    @Override // Nl.i
    public final synchronized void a(r rVar, D settings) {
        Intrinsics.d(settings, "settings");
        this.f9343o = (settings.f10866a & 16) != 0 ? settings.f10867b[4] : Integer.MAX_VALUE;
    }

    @Override // Nl.i
    public final void b(z zVar) {
        zVar.c(EnumC0630b.REFUSED_STREAM, null);
    }

    public final void c(int i10, int i11, int i12, boolean z5, j jVar) {
        M m;
        if (this.f9336f != null) {
            throw new IllegalStateException("already connected");
        }
        List list = this.f9332b.f5873a.f5892j;
        b bVar = new b(list);
        C0404a c0404a = this.f9332b.f5873a;
        if (c0404a.f5885c == null) {
            if (!list.contains(C0414k.f5940g)) {
                throw new p(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f9332b.f5873a.f5890h.f5984d;
            Ol.n nVar = Ol.n.f11589a;
            if (!Ol.n.f11589a.h(str)) {
                throw new p(new UnknownServiceException(A.B.m("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (c0404a.f5891i.contains(B.H2_PRIOR_KNOWLEDGE)) {
            throw new p(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        p pVar = null;
        do {
            try {
                M m6 = this.f9332b;
                if (m6.f5873a.f5885c != null && m6.f5874b.type() == Proxy.Type.HTTP) {
                    f(i10, i11, i12, jVar);
                    if (this.f9333c == null) {
                        m = this.f9332b;
                        if (m.f5873a.f5885c == null && m.f5874b.type() == Proxy.Type.HTTP && this.f9333c == null) {
                            throw new p(new ProtocolException("Too many tunnel connections attempted: 21"));
                        }
                        this.f9345q = System.nanoTime();
                        return;
                    }
                } else {
                    e(i10, i11, jVar);
                }
                g(bVar, jVar);
                InetSocketAddress inetSocketAddress = this.f9332b.f5875c;
                Intrinsics.d(inetSocketAddress, "inetSocketAddress");
                m = this.f9332b;
                if (m.f5873a.f5885c == null) {
                }
                this.f9345q = System.nanoTime();
                return;
            } catch (IOException e10) {
                Socket socket = this.f9334d;
                if (socket != null) {
                    Hl.b.e(socket);
                }
                Socket socket2 = this.f9333c;
                if (socket2 != null) {
                    Hl.b.e(socket2);
                }
                this.f9334d = null;
                this.f9333c = null;
                this.f9338h = null;
                this.f9339i = null;
                this.f9335e = null;
                this.f9336f = null;
                this.f9337g = null;
                this.f9343o = 1;
                InetSocketAddress inetSocketAddress2 = this.f9332b.f5875c;
                Intrinsics.d(inetSocketAddress2, "inetSocketAddress");
                if (pVar == null) {
                    pVar = new p(e10);
                } else {
                    kotlin.jvm.internal.k.i(pVar.f9350a, e10);
                    pVar.f9351b = e10;
                }
                if (!z5) {
                    throw pVar;
                }
                bVar.f9278c = true;
                if (!bVar.f9277b) {
                    throw pVar;
                }
                if (e10 instanceof ProtocolException) {
                    throw pVar;
                }
                if (e10 instanceof InterruptedIOException) {
                    throw pVar;
                }
                if ((e10 instanceof SSLHandshakeException) && (e10.getCause() instanceof CertificateException)) {
                    throw pVar;
                }
                if (e10 instanceof SSLPeerUnverifiedException) {
                    throw pVar;
                }
            }
        } while (e10 instanceof SSLException);
        throw pVar;
    }

    public final void e(int i10, int i11, j jVar) {
        Socket createSocket;
        M m = this.f9332b;
        Proxy proxy = m.f5874b;
        C0404a c0404a = m.f5873a;
        Proxy.Type type = proxy.type();
        int i12 = type == null ? -1 : k.f9324a[type.ordinal()];
        if (i12 == 1 || i12 == 2) {
            createSocket = c0404a.f5884b.createSocket();
            Intrinsics.checkNotNull(createSocket);
        } else {
            createSocket = new Socket(proxy);
        }
        this.f9333c = createSocket;
        InetSocketAddress inetSocketAddress = this.f9332b.f5875c;
        Intrinsics.d(inetSocketAddress, "inetSocketAddress");
        createSocket.setSoTimeout(i11);
        try {
            Ol.n nVar = Ol.n.f11589a;
            Ol.n.f11589a.e(createSocket, this.f9332b.f5875c, i10);
            try {
                this.f9338h = AbstractC1011b.c(AbstractC1011b.j(createSocket));
                this.f9339i = AbstractC1011b.b(AbstractC1011b.h(createSocket));
            } catch (NullPointerException e10) {
                if (Intrinsics.areEqual(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f9332b.f5875c);
            connectException.initCause(e11);
            throw connectException;
        }
    }

    public final void f(int i10, int i11, int i12, j jVar) {
        Gl.C c2 = new Gl.C(0);
        M m = this.f9332b;
        t url = m.f5873a.f5890h;
        Intrinsics.d(url, "url");
        c2.f5824b = url;
        c2.j("CONNECT", null);
        C0404a c0404a = m.f5873a;
        c2.h("Host", Hl.b.w(c0404a.f5890h, true));
        c2.h("Proxy-Connection", "Keep-Alive");
        c2.h("User-Agent", "okhttp/4.12.0");
        Gl.D b7 = c2.b();
        Gl.q qVar = new Gl.q(0);
        Vb.c.h("Proxy-Authenticate");
        Vb.c.j("OkHttp-Preemptive", "Proxy-Authenticate");
        qVar.i("Proxy-Authenticate");
        qVar.b("Proxy-Authenticate", "OkHttp-Preemptive");
        qVar.d();
        c0404a.f5888f.getClass();
        t tVar = b7.f5829a;
        e(i10, i11, jVar);
        String str = "CONNECT " + Hl.b.w(tVar, true) + " HTTP/1.1";
        E e10 = this.f9338h;
        Intrinsics.checkNotNull(e10);
        C c4 = this.f9339i;
        Intrinsics.checkNotNull(c4);
        Ml.g gVar = new Ml.g(null, this, e10, c4);
        Vl.M B10 = e10.f17113a.B();
        long j10 = i11;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        B10.g(j10, timeUnit);
        c4.f17109a.B().g(i12, timeUnit);
        gVar.m(b7.f5831c, str);
        gVar.a();
        H f6 = gVar.f(false);
        Intrinsics.checkNotNull(f6);
        f6.getClass();
        f6.f5840a = b7;
        I a2 = f6.a();
        gVar.k(a2);
        int i13 = a2.f5855d;
        if (i13 != 200) {
            if (i13 != 407) {
                throw new IOException(j0.f.f(i13, "Unexpected response code for CONNECT: "));
            }
            c0404a.f5888f.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!e10.f17114b.n1() || !c4.f17110b.n1()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    public final void g(b bVar, j jVar) {
        SSLSocket sSLSocket;
        B b7 = B.HTTP_1_1;
        C0404a c0404a = this.f9332b.f5873a;
        SSLSocketFactory sSLSocketFactory = c0404a.f5885c;
        if (sSLSocketFactory == null) {
            List list = c0404a.f5891i;
            B b8 = B.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(b8)) {
                this.f9334d = this.f9333c;
                this.f9336f = b7;
                return;
            } else {
                this.f9334d = this.f9333c;
                this.f9336f = b8;
                l();
                return;
            }
        }
        SSLSocket sSLSocket2 = null;
        String str = null;
        try {
            Intrinsics.checkNotNull(sSLSocketFactory);
            Socket socket = this.f9333c;
            t tVar = c0404a.f5890h;
            Socket createSocket = sSLSocketFactory.createSocket(socket, tVar.f5984d, tVar.f5985e, true);
            Intrinsics.b(createSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            sSLSocket = (SSLSocket) createSocket;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            C0414k a2 = bVar.a(sSLSocket);
            if (a2.f5942b) {
                Ol.n nVar = Ol.n.f11589a;
                Ol.n.f11589a.d(sSLSocket, c0404a.f5890h.f5984d, c0404a.f5891i);
            }
            sSLSocket.startHandshake();
            SSLSession sslSocketSession = sSLSocket.getSession();
            Intrinsics.c(sslSocketSession, "sslSocketSession");
            C0419p v10 = A0.v(sslSocketSession);
            HostnameVerifier hostnameVerifier = c0404a.f5886d;
            Intrinsics.checkNotNull(hostnameVerifier);
            boolean verify = hostnameVerifier.verify(c0404a.f5890h.f5984d, sslSocketSession);
            int i10 = 2;
            if (verify) {
                C0410g c0410g = c0404a.f5887e;
                Intrinsics.checkNotNull(c0410g);
                this.f9335e = new C0419p(v10.f5966a, v10.f5967b, v10.f5968c, new l(c0410g, v10, c0404a));
                c0410g.a(c0404a.f5890h.f5984d, new C0418o(i10, this));
                if (a2.f5942b) {
                    Ol.n nVar2 = Ol.n.f11589a;
                    str = Ol.n.f11589a.f(sSLSocket);
                }
                this.f9334d = sSLSocket;
                this.f9338h = AbstractC1011b.c(AbstractC1011b.j(sSLSocket));
                this.f9339i = AbstractC1011b.b(AbstractC1011b.h(sSLSocket));
                if (str != null) {
                    b7 = za.f.U(str);
                }
                this.f9336f = b7;
                Ol.n nVar3 = Ol.n.f11589a;
                Ol.n.f11589a.a(sSLSocket);
                if (this.f9336f == B.HTTP_2) {
                    l();
                    return;
                }
                return;
            }
            List a10 = v10.a();
            if (a10.isEmpty()) {
                throw new SSLPeerUnverifiedException("Hostname " + c0404a.f5890h.f5984d + " not verified (no certificates)");
            }
            Object obj = a10.get(0);
            Intrinsics.b(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) obj;
            StringBuilder sb2 = new StringBuilder("\n              |Hostname ");
            sb2.append(c0404a.f5890h.f5984d);
            sb2.append(" not verified:\n              |    certificate: ");
            C0410g c0410g2 = C0410g.f5913c;
            sb2.append(y.x0(x509Certificate));
            sb2.append("\n              |    DN: ");
            sb2.append(x509Certificate.getSubjectDN().getName());
            sb2.append("\n              |    subjectAltNames: ");
            sb2.append(CollectionsKt.h0(Sl.c.a(x509Certificate, 7), Sl.c.a(x509Certificate, 2)));
            sb2.append("\n              ");
            throw new SSLPeerUnverifiedException(kotlin.text.l.Z0(sb2.toString()));
        } catch (Throwable th3) {
            th = th3;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                Ol.n nVar4 = Ol.n.f11589a;
                Ol.n.f11589a.a(sSLSocket2);
            }
            if (sSLSocket2 != null) {
                Hl.b.e(sSLSocket2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ba, code lost:
    
        if (Sl.c.c((java.security.cert.X509Certificate) r11, r5) != false) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(Gl.C0404a r10, java.util.List r11) {
        /*
            r9 = this;
            Gl.t r0 = r10.f5890h
            byte[] r1 = Hl.b.f6703a
            java.util.ArrayList r1 = r9.f9344p
            int r1 = r1.size()
            int r2 = r9.f9343o
            r3 = 0
            if (r1 >= r2) goto Le0
            boolean r1 = r9.f9340j
            if (r1 == 0) goto L15
            goto Le0
        L15:
            Gl.M r1 = r9.f9332b
            Gl.a r2 = r1.f5873a
            Gl.a r4 = r1.f5873a
            boolean r2 = r2.a(r10)
            if (r2 != 0) goto L23
            goto Le0
        L23:
            java.lang.String r2 = r0.f5984d
            java.lang.String r5 = r0.f5984d
            Gl.t r6 = r4.f5890h
            java.lang.String r6 = r6.f5984d
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
            r6 = 1
            if (r2 == 0) goto L33
            return r6
        L33:
            Nl.r r2 = r9.f9337g
            if (r2 != 0) goto L39
            goto Le0
        L39:
            if (r11 == 0) goto Le0
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            boolean r2 = r11 instanceof java.util.Collection
            if (r2 == 0) goto L4c
            r2 = r11
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L4c
            goto Le0
        L4c:
            java.util.Iterator r11 = r11.iterator()
        L50:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto Le0
            java.lang.Object r2 = r11.next()
            Gl.M r2 = (Gl.M) r2
            java.net.Proxy r7 = r2.f5874b
            java.net.Proxy$Type r7 = r7.type()
            java.net.Proxy$Type r8 = java.net.Proxy.Type.DIRECT
            if (r7 != r8) goto L50
            java.net.Proxy r7 = r1.f5874b
            java.net.Proxy$Type r7 = r7.type()
            if (r7 != r8) goto L50
            java.net.InetSocketAddress r7 = r1.f5875c
            java.net.InetSocketAddress r2 = r2.f5875c
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r2 == 0) goto L50
            javax.net.ssl.HostnameVerifier r11 = r10.f5886d
            Sl.c r1 = Sl.c.f15161a
            if (r11 == r1) goto L7f
            goto Le0
        L7f:
            byte[] r11 = Hl.b.f6703a
            Gl.t r11 = r4.f5890h
            int r0 = r0.f5985e
            int r1 = r11.f5985e
            if (r0 == r1) goto L8a
            goto Le0
        L8a:
            java.lang.String r11 = r11.f5984d
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r11)
            if (r11 == 0) goto L93
            goto Lbc
        L93:
            boolean r11 = r9.f9341k
            if (r11 != 0) goto Le0
            Gl.p r11 = r9.f9335e
            if (r11 == 0) goto Le0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            java.util.List r11 = r11.a()
            r0 = r11
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Le0
            java.lang.Object r11 = r11.get(r3)
            java.lang.String r0 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            kotlin.jvm.internal.Intrinsics.b(r11, r0)
            java.security.cert.X509Certificate r11 = (java.security.cert.X509Certificate) r11
            boolean r11 = Sl.c.c(r11, r5)
            if (r11 == 0) goto Le0
        Lbc:
            Gl.g r10 = r10.f5887e     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le0
            Gl.p r11 = r9.f9335e     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le0
            java.util.List r11 = r11.a()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le0
            r10.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le0
            java.lang.String r0 = "hostname"
            kotlin.jvm.internal.Intrinsics.d(r5, r0)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le0
            java.lang.String r0 = "peerCertificates"
            kotlin.jvm.internal.Intrinsics.d(r11, r0)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le0
            Gl.f r0 = new Gl.f     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le0
            r0.<init>(r10, r11, r5, r3)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le0
            r10.a(r5, r0)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Le0
            return r6
        Le0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Kl.n.h(Gl.a, java.util.List):boolean");
    }

    public final boolean i(boolean z5) {
        long j10;
        byte[] bArr = Hl.b.f6703a;
        long nanoTime = System.nanoTime();
        Socket socket = this.f9333c;
        Intrinsics.checkNotNull(socket);
        Socket socket2 = this.f9334d;
        Intrinsics.checkNotNull(socket2);
        E source = this.f9338h;
        Intrinsics.checkNotNull(source);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        r rVar = this.f9337g;
        if (rVar != null) {
            synchronized (rVar) {
                if (rVar.f10937f) {
                    return false;
                }
                if (rVar.n < rVar.m) {
                    if (nanoTime >= rVar.f10944o) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j10 = nanoTime - this.f9345q;
        }
        if (j10 < 10000000000L || !z5) {
            return true;
        }
        Intrinsics.d(source, "source");
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !source.n1();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final Ll.d j(A a2, Ll.f fVar) {
        int i10 = fVar.f9905g;
        Socket socket = this.f9334d;
        Intrinsics.checkNotNull(socket);
        E e10 = this.f9338h;
        Intrinsics.checkNotNull(e10);
        C c2 = this.f9339i;
        Intrinsics.checkNotNull(c2);
        r rVar = this.f9337g;
        if (rVar != null) {
            return new s(a2, this, fVar, rVar);
        }
        socket.setSoTimeout(i10);
        Vl.M B10 = e10.f17113a.B();
        long j10 = i10;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        B10.g(j10, timeUnit);
        c2.f17109a.B().g(fVar.f9906h, timeUnit);
        return new Ml.g(a2, this, e10, c2);
    }

    public final synchronized void k() {
        this.f9340j = true;
    }

    public final void l() {
        Socket socket = this.f9334d;
        Intrinsics.checkNotNull(socket);
        E source = this.f9338h;
        Intrinsics.checkNotNull(source);
        C sink = this.f9339i;
        Intrinsics.checkNotNull(sink);
        socket.setSoTimeout(0);
        Jl.e taskRunner = Jl.e.f8617h;
        Intrinsics.d(taskRunner, "taskRunner");
        vd.l lVar = new vd.l();
        lVar.f56807b = taskRunner;
        lVar.f56811f = Nl.i.f10907a;
        String peerName = this.f9332b.f5873a.f5890h.f5984d;
        Intrinsics.d(peerName, "peerName");
        Intrinsics.d(source, "source");
        Intrinsics.d(sink, "sink");
        lVar.f56808c = socket;
        String str = Hl.b.f6709g + ' ' + peerName;
        Intrinsics.d(str, "<set-?>");
        lVar.f56806a = str;
        lVar.f56809d = source;
        lVar.f56810e = sink;
        lVar.f56811f = this;
        r rVar = new r(lVar);
        this.f9337g = rVar;
        D d7 = r.f10931z;
        this.f9343o = (d7.f10866a & 16) != 0 ? d7.f10867b[4] : Integer.MAX_VALUE;
        Nl.A a2 = rVar.f10951w;
        synchronized (a2) {
            try {
                if (a2.f10860d) {
                    throw new IOException("closed");
                }
                Logger logger = Nl.A.f10856f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(Hl.b.i(">> CONNECTION " + Nl.g.f10903a.d(), new Object[0]));
                }
                a2.f10857a.Z1(Nl.g.f10903a);
                a2.f10857a.flush();
            } finally {
            }
        }
        Nl.A a10 = rVar.f10951w;
        D settings = rVar.f10945p;
        synchronized (a10) {
            try {
                Intrinsics.d(settings, "settings");
                if (a10.f10860d) {
                    throw new IOException("closed");
                }
                a10.c(0, Integer.bitCount(settings.f10866a) * 6, 4, 0);
                int i10 = 0;
                while (i10 < 10) {
                    boolean z5 = true;
                    if (((1 << i10) & settings.f10866a) == 0) {
                        z5 = false;
                    }
                    if (z5) {
                        a10.f10857a.writeShort(i10 != 4 ? i10 != 7 ? i10 : 4 : 3);
                        a10.f10857a.writeInt(settings.f10867b[i10]);
                    }
                    i10++;
                }
                a10.f10857a.flush();
            } finally {
            }
        }
        if (rVar.f10945p.a() != 65535) {
            rVar.f10951w.h(0, r1 - 65535);
        }
        taskRunner.e().c(new Jl.b(rVar.f10934c, rVar.f10952x), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder("Connection{");
        M m = this.f9332b;
        sb2.append(m.f5873a.f5890h.f5984d);
        sb2.append(':');
        sb2.append(m.f5873a.f5890h.f5985e);
        sb2.append(", proxy=");
        sb2.append(m.f5874b);
        sb2.append(" hostAddress=");
        sb2.append(m.f5875c);
        sb2.append(" cipherSuite=");
        C0419p c0419p = this.f9335e;
        if (c0419p == null || (obj = c0419p.f5967b) == null) {
            obj = "none";
        }
        sb2.append(obj);
        sb2.append(" protocol=");
        sb2.append(this.f9336f);
        sb2.append('}');
        return sb2.toString();
    }
}
