package Gl;

import com.adjust.sdk.Constants;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Gl.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0404a {

    /* renamed from: a, reason: collision with root package name */
    public final C0405b f5883a;

    /* renamed from: b, reason: collision with root package name */
    public final SocketFactory f5884b;

    /* renamed from: c, reason: collision with root package name */
    public final SSLSocketFactory f5885c;

    /* renamed from: d, reason: collision with root package name */
    public final HostnameVerifier f5886d;

    /* renamed from: e, reason: collision with root package name */
    public final C0410g f5887e;

    /* renamed from: f, reason: collision with root package name */
    public final C0405b f5888f;

    /* renamed from: g, reason: collision with root package name */
    public final ProxySelector f5889g;

    /* renamed from: h, reason: collision with root package name */
    public final t f5890h;

    /* renamed from: i, reason: collision with root package name */
    public final List f5891i;

    /* renamed from: j, reason: collision with root package name */
    public final List f5892j;

    public C0404a(String uriHost, int i10, C0405b dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C0410g c0410g, C0405b proxyAuthenticator, List protocols, List connectionSpecs, ProxySelector proxySelector) {
        Intrinsics.d(uriHost, "uriHost");
        Intrinsics.d(dns, "dns");
        Intrinsics.d(socketFactory, "socketFactory");
        Intrinsics.d(proxyAuthenticator, "proxyAuthenticator");
        Intrinsics.d(protocols, "protocols");
        Intrinsics.d(connectionSpecs, "connectionSpecs");
        Intrinsics.d(proxySelector, "proxySelector");
        this.f5883a = dns;
        this.f5884b = socketFactory;
        this.f5885c = sSLSocketFactory;
        this.f5886d = hostnameVerifier;
        this.f5887e = c0410g;
        this.f5888f = proxyAuthenticator;
        this.f5889g = proxySelector;
        s sVar = new s();
        String str = sSLSocketFactory != null ? Constants.SCHEME : "http";
        if (str.equalsIgnoreCase("http")) {
            sVar.f5972a = "http";
        } else {
            if (!str.equalsIgnoreCase(Constants.SCHEME)) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str));
            }
            sVar.f5972a = Constants.SCHEME;
        }
        String U10 = Vb.c.U(C0405b.e(0, 0, 7, uriHost));
        if (U10 == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(uriHost));
        }
        sVar.f5975d = U10;
        if (1 > i10 || i10 >= 65536) {
            throw new IllegalArgumentException(j0.f.f(i10, "unexpected port: ").toString());
        }
        sVar.f5976e = i10;
        this.f5890h = sVar.a();
        this.f5891i = Hl.b.x(protocols);
        this.f5892j = Hl.b.x(connectionSpecs);
    }

    public final boolean a(C0404a that) {
        Intrinsics.d(that, "that");
        return Intrinsics.areEqual(this.f5883a, that.f5883a) && Intrinsics.areEqual(this.f5888f, that.f5888f) && Intrinsics.areEqual(this.f5891i, that.f5891i) && Intrinsics.areEqual(this.f5892j, that.f5892j) && Intrinsics.areEqual(this.f5889g, that.f5889g) && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f5885c, that.f5885c) && Intrinsics.areEqual(this.f5886d, that.f5886d) && Intrinsics.areEqual(this.f5887e, that.f5887e) && this.f5890h.f5985e == that.f5890h.f5985e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0404a)) {
            return false;
        }
        C0404a c0404a = (C0404a) obj;
        return Intrinsics.areEqual(this.f5890h, c0404a.f5890h) && a(c0404a);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f5887e) + ((Objects.hashCode(this.f5886d) + ((Objects.hashCode(this.f5885c) + ((this.f5889g.hashCode() + A.B.g(A.B.g((this.f5888f.hashCode() + ((this.f5883a.hashCode() + Rh.C.e(527, 31, this.f5890h.f5989i)) * 31)) * 31, 31, this.f5891i), 31, this.f5892j)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Address{");
        t tVar = this.f5890h;
        sb2.append(tVar.f5984d);
        sb2.append(':');
        sb2.append(tVar.f5985e);
        sb2.append(", ");
        sb2.append("proxySelector=" + this.f5889g);
        sb2.append('}');
        return sb2.toString();
    }
}
