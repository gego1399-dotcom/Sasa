package Gl;

import A.AbstractC0032a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.collections.CollectionsKt;
import zj.C5428a;

/* renamed from: Gl.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0414k {

    /* renamed from: e, reason: collision with root package name */
    public static final C0414k f5938e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0414k f5939f;

    /* renamed from: g, reason: collision with root package name */
    public static final C0414k f5940g;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5941a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5942b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f5943c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f5944d;

    static {
        C0412i c0412i = C0412i.f5930r;
        C0412i c0412i2 = C0412i.f5931s;
        C0412i c0412i3 = C0412i.f5932t;
        C0412i c0412i4 = C0412i.f5926l;
        C0412i c0412i5 = C0412i.n;
        C0412i c0412i6 = C0412i.m;
        C0412i c0412i7 = C0412i.f5927o;
        C0412i c0412i8 = C0412i.f5929q;
        C0412i c0412i9 = C0412i.f5928p;
        C0412i[] c0412iArr = {c0412i, c0412i2, c0412i3, c0412i4, c0412i5, c0412i6, c0412i7, c0412i8, c0412i9};
        C0412i[] c0412iArr2 = {c0412i, c0412i2, c0412i3, c0412i4, c0412i5, c0412i6, c0412i7, c0412i8, c0412i9, C0412i.f5924j, C0412i.f5925k, C0412i.f5922h, C0412i.f5923i, C0412i.f5920f, C0412i.f5921g, C0412i.f5919e};
        C0413j c0413j = new C0413j();
        c0413j.b((C0412i[]) Arrays.copyOf(c0412iArr, 9));
        N n = N.TLS_1_3;
        N n3 = N.TLS_1_2;
        c0413j.d(n, n3);
        c0413j.f5935b = true;
        f5938e = c0413j.a();
        C0413j c0413j2 = new C0413j();
        c0413j2.b((C0412i[]) Arrays.copyOf(c0412iArr2, 16));
        c0413j2.d(n, n3);
        c0413j2.f5935b = true;
        f5939f = c0413j2.a();
        C0413j c0413j3 = new C0413j();
        c0413j3.b((C0412i[]) Arrays.copyOf(c0412iArr2, 16));
        c0413j3.d(n, n3, N.TLS_1_1, N.TLS_1_0);
        c0413j3.f5935b = true;
        c0413j3.a();
        f5940g = new C0414k(false, false, null, null);
    }

    public C0414k(boolean z5, boolean z6, String[] strArr, String[] strArr2) {
        this.f5941a = z5;
        this.f5942b = z6;
        this.f5943c = strArr;
        this.f5944d = strArr2;
    }

    public final List a() {
        String[] strArr = this.f5943c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C0412i.f5916b.c(str));
        }
        return CollectionsKt.G0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.f5941a) {
            return false;
        }
        String[] strArr = this.f5944d;
        if (strArr != null && !Hl.b.j(strArr, sSLSocket.getEnabledProtocols(), C5428a.f59198a)) {
            return false;
        }
        String[] strArr2 = this.f5943c;
        return strArr2 == null || Hl.b.j(strArr2, sSLSocket.getEnabledCipherSuites(), C0412i.f5917c);
    }

    public final List c() {
        String[] strArr = this.f5944d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(P4.y.T(str));
        }
        return CollectionsKt.G0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0414k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C0414k c0414k = (C0414k) obj;
        boolean z5 = c0414k.f5941a;
        boolean z6 = this.f5941a;
        if (z6 != z5) {
            return false;
        }
        if (z6) {
            return Arrays.equals(this.f5943c, c0414k.f5943c) && Arrays.equals(this.f5944d, c0414k.f5944d) && this.f5942b == c0414k.f5942b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.f5941a) {
            return 17;
        }
        String[] strArr = this.f5943c;
        int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f5944d;
        return ((hashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f5942b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f5941a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb2 = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb2.append(Objects.toString(a(), "[all enabled]"));
        sb2.append(", tlsVersions=");
        sb2.append(Objects.toString(c(), "[all enabled]"));
        sb2.append(", supportsTlsExtensions=");
        return AbstractC0032a.h(sb2, this.f5942b, ')');
    }
}
