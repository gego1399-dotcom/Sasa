package me;

import Rh.C;
import V2.r;
import android.net.SSLCertificateSocketFactory;
import android.net.SSLSessionCache;
import android.util.Base64;
import be.C1519a;
import be.w;
import be.x;
import com.adjust.sdk.Constants;
import com.google.firebase.messaging.C2637g;
import dc.C2914i0;
import g0.AbstractC3328c;
import g3.n;
import ie.i;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;

/* renamed from: me.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4252c {

    /* renamed from: l, reason: collision with root package name */
    public static final AtomicInteger f51870l = new AtomicInteger(0);
    public static final Charset m = Charset.forName(Constants.ENCODING);
    public static final ThreadFactory n = Executors.defaultThreadFactory();

    /* renamed from: o, reason: collision with root package name */
    public static final i f51871o = new i(20);

    /* renamed from: a, reason: collision with root package name */
    public volatile int f51872a = 1;

    /* renamed from: b, reason: collision with root package name */
    public volatile Socket f51873b = null;

    /* renamed from: c, reason: collision with root package name */
    public r f51874c = null;

    /* renamed from: d, reason: collision with root package name */
    public final URI f51875d;

    /* renamed from: e, reason: collision with root package name */
    public final String f51876e;

    /* renamed from: f, reason: collision with root package name */
    public final e f51877f;

    /* renamed from: g, reason: collision with root package name */
    public final f f51878g;

    /* renamed from: h, reason: collision with root package name */
    public final C2637g f51879h;

    /* renamed from: i, reason: collision with root package name */
    public final C2914i0 f51880i;

    /* renamed from: j, reason: collision with root package name */
    public final int f51881j;

    /* renamed from: k, reason: collision with root package name */
    public final Thread f51882k;

    public C4252c(C1519a c1519a, URI uri, HashMap hashMap) {
        int incrementAndGet = f51870l.incrementAndGet();
        this.f51881j = incrementAndGet;
        this.f51882k = n.newThread(new n(16, this));
        this.f51875d = uri;
        this.f51876e = c1519a.f22997h;
        this.f51880i = new C2914i0(10, c1519a.f22993d, j0.f.f(incrementAndGet, "sk_"), "WebSocket");
        C2637g c2637g = new C2637g(14, false);
        c2637g.f33119c = null;
        c2637g.f33118b = uri;
        c2637g.f33120d = hashMap;
        byte[] bArr = new byte[16];
        for (int i10 = 0; i10 < 16; i10++) {
            bArr[i10] = (byte) ((Math.random() * 255) + 0);
        }
        c2637g.f33119c = Base64.encodeToString(bArr, 2);
        this.f51879h = c2637g;
        e eVar = new e();
        eVar.f51883a = null;
        eVar.f51884b = null;
        eVar.f51885c = null;
        eVar.f51886d = new byte[112];
        eVar.f51888f = false;
        eVar.f51884b = this;
        this.f51877f = eVar;
        this.f51878g = new f(this, this.f51881j);
    }

    public final synchronized void a() {
        int d7 = AbstractC3328c.d(this.f51872a);
        if (d7 == 0) {
            this.f51872a = 5;
            return;
        }
        if (d7 == 1) {
            b();
            return;
        }
        if (d7 != 2) {
            if (d7 != 3) {
                if (d7 != 4) {
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        try {
            this.f51872a = 4;
            this.f51878g.f51891c = true;
            this.f51878g.b((byte) 8, new byte[0]);
        } catch (IOException e10) {
            this.f51874c.p(new C4253d("Failed to send close frame", e10));
        }
    }

    public final synchronized void b() {
        if (this.f51872a == 5) {
            return;
        }
        this.f51877f.f51888f = true;
        this.f51878g.f51891c = true;
        if (this.f51873b != null) {
            try {
                this.f51873b.close();
            } catch (Exception e10) {
                this.f51874c.p(new C4253d("Failed to close", e10));
            }
        }
        this.f51872a = 5;
        r rVar = this.f51874c;
        ((x) rVar.f16521c).f23092i.execute(new w(rVar, 1));
    }

    public final synchronized void c() {
        if (this.f51872a != 1) {
            this.f51874c.p(new C4253d("connect() already called"));
            a();
            return;
        }
        i iVar = f51871o;
        Thread thread = this.f51882k;
        String str = "TubeSockReader-" + this.f51881j;
        iVar.getClass();
        thread.setName(str);
        this.f51872a = 2;
        this.f51882k.start();
    }

    public final Socket d() {
        URI uri = this.f51875d;
        String scheme = uri.getScheme();
        String host = uri.getHost();
        int port = uri.getPort();
        if (scheme != null && scheme.equals("ws")) {
            if (port == -1) {
                port = 80;
            }
            try {
                return new Socket(host, port);
            } catch (UnknownHostException e10) {
                throw new C4253d(C.p("unknown host: ", host), e10);
            } catch (IOException e11) {
                throw new C4253d("error while creating socket to " + uri, e11);
            }
        }
        if (scheme == null || !scheme.equals("wss")) {
            throw new C4253d(C.p("unsupported protocol: ", scheme));
        }
        if (port == -1) {
            port = 443;
        }
        String str = this.f51876e;
        SSLSessionCache sSLSessionCache = null;
        if (str != null) {
            try {
                sSLSessionCache = new SSLSessionCache(new File(str));
            } catch (IOException e12) {
                this.f51880i.i("Failed to initialize SSL session cache", e12, new Object[0]);
            }
        }
        try {
            SSLSocket sSLSocket = (SSLSocket) SSLCertificateSocketFactory.getDefault(60000, sSLSessionCache).createSocket(host, port);
            if (HttpsURLConnection.getDefaultHostnameVerifier().verify(host, sSLSocket.getSession())) {
                return sSLSocket;
            }
            throw new C4253d("Error while verifying secure socket to " + uri);
        } catch (UnknownHostException e13) {
            throw new C4253d(C.p("unknown host: ", host), e13);
        } catch (IOException e14) {
            throw new C4253d("error while creating secure socket to " + uri, e14);
        }
    }

    public final synchronized void e(byte b7, byte[] bArr) {
        if (this.f51872a != 3) {
            this.f51874c.p(new C4253d("error while sending data: not connected"));
        } else {
            try {
                this.f51878g.b(b7, bArr);
            } catch (IOException e10) {
                this.f51874c.p(new C4253d("Failed to send frame", e10));
                a();
            }
        }
    }
}
