package Ll;

import Gl.A;
import Gl.C;
import Gl.C0405b;
import Gl.D;
import Gl.G;
import Gl.I;
import Gl.M;
import Gl.q;
import Gl.s;
import Gl.t;
import Gl.v;
import Kl.n;
import Rd.A0;
import java.net.ProtocolException;
import java.net.Proxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes.dex */
public final class a implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9893a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9894b;

    public a(C0405b cookieJar) {
        Intrinsics.d(cookieJar, "cookieJar");
        this.f9894b = cookieJar;
    }

    public static int c(I i10, int i11) {
        String a2 = I.a(i10, "Retry-After");
        if (a2 == null) {
            return i11;
        }
        if (!new Regex("\\d+").c(a2)) {
            return Integer.MAX_VALUE;
        }
        Integer valueOf = Integer.valueOf(a2);
        Intrinsics.c(valueOf, "valueOf(header)");
        return valueOf.intValue();
    }

    public D a(I i10, Kl.e eVar) {
        G g8;
        I i11;
        n nVar;
        M m = (eVar == null || (nVar = (n) eVar.f9295e) == null) ? null : nVar.f9332b;
        int i12 = i10.f5855d;
        D d7 = i10.f5852a;
        String str = d7.f5830b;
        if (i12 != 307 && i12 != 308) {
            if (i12 == 401) {
                ((A) this.f9894b).f5798g.getClass();
                return null;
            }
            if (i12 == 421) {
                G g9 = d7.f5832d;
                if ((g9 == null || !(g9 instanceof si.g)) && eVar != null && !Intrinsics.areEqual(((Kl.f) eVar.f9293c).f9297b.f5890h.f5984d, ((n) eVar.f9295e).f9332b.f5873a.f5890h.f5984d)) {
                    n nVar2 = (n) eVar.f9295e;
                    synchronized (nVar2) {
                        nVar2.f9341k = true;
                    }
                    return i10.f5852a;
                }
            } else if (i12 == 503) {
                I i13 = i10.f5861j;
                if ((i13 == null || i13.f5855d != 503) && c(i10, Integer.MAX_VALUE) == 0) {
                    return i10.f5852a;
                }
            } else {
                if (i12 == 407) {
                    Intrinsics.checkNotNull(m);
                    if (m.f5874b.type() != Proxy.Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    ((A) this.f9894b).m.getClass();
                    return null;
                }
                if (i12 != 408) {
                    switch (i12) {
                    }
                } else if (((A) this.f9894b).f5797f && (((g8 = d7.f5832d) == null || !(g8 instanceof si.g)) && (((i11 = i10.f5861j) == null || i11.f5855d != 408) && c(i10, 0) <= 0))) {
                    return i10.f5852a;
                }
            }
            return null;
        }
        A a2 = (A) this.f9894b;
        if (a2.f5799h) {
            String a10 = I.a(i10, "Location");
            D d8 = i10.f5852a;
            if (a10 != null) {
                t tVar = d8.f5829a;
                tVar.getClass();
                s g10 = tVar.g(a10);
                t a11 = g10 != null ? g10.a() : null;
                if (a11 != null && (Intrinsics.areEqual(a11.f5981a, d8.f5829a.f5981a) || a2.f5800i)) {
                    C b7 = d8.b();
                    if (A0.K(str)) {
                        int i14 = i10.f5855d;
                        boolean z5 = Intrinsics.areEqual(str, "PROPFIND") || i14 == 308 || i14 == 307;
                        if (Intrinsics.areEqual(str, "PROPFIND") || i14 == 308 || i14 == 307) {
                            b7.j(str, z5 ? d8.f5832d : null);
                        } else {
                            b7.j("GET", null);
                        }
                        if (!z5) {
                            ((q) b7.f5826d).i("Transfer-Encoding");
                            ((q) b7.f5826d).i("Content-Length");
                            ((q) b7.f5826d).i("Content-Type");
                        }
                    }
                    if (!Hl.b.a(d8.f5829a, a11)) {
                        ((q) b7.f5826d).i("Authorization");
                    }
                    b7.f5824b = a11;
                    return b7.b();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0027, code lost:
    
        if (r7 == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b(java.io.IOException r4, Kl.j r5, Gl.D r6, boolean r7) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f9894b
            Gl.A r0 = (Gl.A) r0
            boolean r0 = r0.f5797f
            r1 = 0
            if (r0 != 0) goto Lb
            goto La5
        Lb:
            if (r7 == 0) goto L1a
            Gl.G r6 = r6.f5832d
            if (r6 == 0) goto L15
            boolean r6 = r6 instanceof si.g
            if (r6 != 0) goto La5
        L15:
            boolean r6 = r4 instanceof java.io.FileNotFoundException
            if (r6 == 0) goto L1a
            return r1
        L1a:
            boolean r6 = r4 instanceof java.net.ProtocolException
            if (r6 == 0) goto L1f
            return r1
        L1f:
            boolean r6 = r4 instanceof java.io.InterruptedIOException
            if (r6 == 0) goto L2a
            boolean r4 = r4 instanceof java.net.SocketTimeoutException
            if (r4 == 0) goto La5
            if (r7 != 0) goto La5
            goto L3d
        L2a:
            boolean r6 = r4 instanceof javax.net.ssl.SSLHandshakeException
            if (r6 == 0) goto L38
            java.lang.Throwable r6 = r4.getCause()
            boolean r6 = r6 instanceof java.security.cert.CertificateException
            if (r6 == 0) goto L38
            goto La5
        L38:
            boolean r4 = r4 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r4 == 0) goto L3d
            return r1
        L3d:
            Kl.f r4 = r5.f9316h
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r5 = r4.f9301f
            r6 = 1
            if (r5 != 0) goto L51
            int r7 = r4.f9302g
            if (r7 != 0) goto L51
            int r7 = r4.f9303h
            if (r7 != 0) goto L51
            r4 = r1
            goto La3
        L51:
            Gl.M r7 = r4.f9304i
            if (r7 == 0) goto L56
            goto L9e
        L56:
            r7 = 0
            if (r5 > r6) goto L89
            int r5 = r4.f9302g
            if (r5 > r6) goto L89
            int r5 = r4.f9303h
            if (r5 <= 0) goto L62
            goto L89
        L62:
            Kl.j r5 = r4.f9298c
            Kl.n r5 = r5.f9317i
            if (r5 != 0) goto L69
            goto L89
        L69:
            monitor-enter(r5)
            int r0 = r5.f9342l     // Catch: java.lang.Throwable -> L86
            if (r0 == 0) goto L70
            monitor-exit(r5)
            goto L89
        L70:
            Gl.M r0 = r5.f9332b     // Catch: java.lang.Throwable -> L86
            Gl.a r0 = r0.f5873a     // Catch: java.lang.Throwable -> L86
            Gl.t r0 = r0.f5890h     // Catch: java.lang.Throwable -> L86
            Gl.a r2 = r4.f9297b     // Catch: java.lang.Throwable -> L86
            Gl.t r2 = r2.f5890h     // Catch: java.lang.Throwable -> L86
            boolean r0 = Hl.b.a(r0, r2)     // Catch: java.lang.Throwable -> L86
            if (r0 != 0) goto L82
            monitor-exit(r5)
            goto L89
        L82:
            Gl.M r7 = r5.f9332b     // Catch: java.lang.Throwable -> L86
            monitor-exit(r5)
            goto L89
        L86:
            r4 = move-exception
            monitor-exit(r5)
            throw r4
        L89:
            if (r7 == 0) goto L8f
            r4.f9304i = r7
        L8d:
            r4 = r6
            goto La3
        L8f:
            Kl.q r5 = r4.f9299d
            if (r5 == 0) goto L9a
            boolean r5 = r5.a()
            if (r5 != r6) goto L9a
            goto L9e
        L9a:
            C2.c r4 = r4.f9300e
            if (r4 != 0) goto L9f
        L9e:
            goto L8d
        L9f:
            boolean r4 = r4.c()
        La3:
            if (r4 != 0) goto La6
        La5:
            return r1
        La6:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Ll.a.b(java.io.IOException, Kl.j, Gl.D, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c0, code lost:
    
        r5.f(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ce, code lost:
    
        return r9;
     */
    @Override // Gl.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Gl.I intercept(Gl.u r30) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ll.a.intercept(Gl.u):Gl.I");
    }

    public a(A a2) {
        this.f9894b = a2;
    }
}
