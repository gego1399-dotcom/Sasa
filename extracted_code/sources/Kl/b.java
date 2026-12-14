package Kl;

import Gl.C0411h;
import Gl.C0412i;
import Gl.C0413j;
import Gl.C0414k;
import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import nc.S;
import zj.C5428a;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f9276a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9277b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9278c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f9279d;

    public b(S s6, int i10, boolean z5, boolean z6) {
        this.f9279d = s6;
        this.f9276a = i10;
        this.f9277b = z5;
        this.f9278c = z6;
    }

    public C0414k a(SSLSocket sSLSocket) {
        C0414k c0414k;
        int i10;
        boolean z5;
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        int i11 = this.f9276a;
        List list = (List) this.f9279d;
        int size = list.size();
        while (true) {
            if (i11 >= size) {
                c0414k = null;
                break;
            }
            c0414k = (C0414k) list.get(i11);
            if (c0414k.b(sSLSocket)) {
                this.f9276a = i11 + 1;
                break;
            }
            i11++;
        }
        if (c0414k == null) {
            StringBuilder sb2 = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb2.append(this.f9278c);
            sb2.append(", modes=");
            sb2.append(list);
            sb2.append(", supported protocols=");
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            Intrinsics.checkNotNull(enabledProtocols);
            String arrays = Arrays.toString(enabledProtocols);
            Intrinsics.c(arrays, "toString(this)");
            sb2.append(arrays);
            throw new UnknownServiceException(sb2.toString());
        }
        int i12 = this.f9276a;
        int size2 = list.size();
        while (true) {
            i10 = 0;
            if (i12 >= size2) {
                z5 = false;
                break;
            }
            if (((C0414k) list.get(i12)).b(sSLSocket)) {
                z5 = true;
                break;
            }
            i12++;
        }
        this.f9277b = z5;
        boolean z6 = this.f9278c;
        String[] strArr = c0414k.f5944d;
        String[] strArr2 = c0414k.f5943c;
        if (strArr2 != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            Intrinsics.c(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = Hl.b.p(enabledCipherSuites, strArr2, C0412i.f5917c);
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        if (strArr != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            Intrinsics.c(enabledProtocols2, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = Hl.b.p(enabledProtocols2, strArr, C5428a.f59198a);
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        Intrinsics.c(supportedCipherSuites, "supportedCipherSuites");
        C0411h c0411h = C0412i.f5917c;
        byte[] bArr = Hl.b.f6703a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            if (c0411h.compare(supportedCipherSuites[i10], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i10++;
        }
        if (z6 && i10 != -1) {
            Intrinsics.c(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i10];
            Intrinsics.c(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] copyOf = Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length + 1);
            Intrinsics.c(copyOf, "copyOf(this, newSize)");
            cipherSuitesIntersection = (String[]) copyOf;
            cipherSuitesIntersection[cipherSuitesIntersection.length - 1] = str;
        }
        C0413j c0413j = new C0413j();
        c0413j.f5934a = c0414k.f5941a;
        c0413j.f5936c = strArr2;
        c0413j.f5937d = strArr;
        c0413j.f5935b = c0414k.f5942b;
        Intrinsics.c(cipherSuitesIntersection, "cipherSuitesIntersection");
        c0413j.c((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        Intrinsics.c(tlsVersionsIntersection, "tlsVersionsIntersection");
        c0413j.f((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length));
        C0414k a2 = c0413j.a();
        if (a2.c() != null) {
            sSLSocket.setEnabledProtocols(a2.f5944d);
        }
        if (a2.a() != null) {
            sSLSocket.setEnabledCipherSuites(a2.f5943c);
        }
        return c0414k;
    }

    public void b(String str) {
        ((S) this.f9279d).K(this.f9276a, this.f9277b, this.f9278c, str, null, null, null);
    }

    public void c(Object obj, String str) {
        ((S) this.f9279d).K(this.f9276a, this.f9277b, this.f9278c, str, obj, null, null);
    }

    public void d(Object obj, Object obj2, String str) {
        ((S) this.f9279d).K(this.f9276a, this.f9277b, this.f9278c, str, obj, obj2, null);
    }

    public void e(String str, Object obj, Object obj2, Object obj3) {
        ((S) this.f9279d).K(this.f9276a, this.f9277b, this.f9278c, str, obj, obj2, obj3);
    }

    public b(List connectionSpecs) {
        Intrinsics.d(connectionSpecs, "connectionSpecs");
        this.f9279d = connectionSpecs;
    }
}
