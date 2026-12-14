package Gl;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Gl.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0419p {

    /* renamed from: a, reason: collision with root package name */
    public final N f5966a;

    /* renamed from: b, reason: collision with root package name */
    public final C0412i f5967b;

    /* renamed from: c, reason: collision with root package name */
    public final List f5968c;

    /* renamed from: d, reason: collision with root package name */
    public final Lazy f5969d;

    public C0419p(N n, C0412i c0412i, List localCertificates, Function0 function0) {
        Intrinsics.d(localCertificates, "localCertificates");
        this.f5966a = n;
        this.f5967b = c0412i;
        this.f5968c = localCertificates;
        this.f5969d = LazyKt.lazy(new C0418o(function0));
    }

    public final List a() {
        return (List) this.f5969d.getValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0419p)) {
            return false;
        }
        C0419p c0419p = (C0419p) obj;
        return c0419p.f5966a == this.f5966a && Intrinsics.areEqual(c0419p.f5967b, this.f5967b) && Intrinsics.areEqual(c0419p.a(), a()) && Intrinsics.areEqual(c0419p.f5968c, this.f5968c);
    }

    public final int hashCode() {
        return this.f5968c.hashCode() + ((a().hashCode() + ((this.f5967b.hashCode() + ((this.f5966a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        String type;
        String type2;
        List<Certificate> a2 = a();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(a2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (Certificate certificate : a2) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                Intrinsics.c(type2, "type");
            }
            arrayList.add(type2);
        }
        String obj = arrayList.toString();
        StringBuilder sb2 = new StringBuilder("Handshake{tlsVersion=");
        sb2.append(this.f5966a);
        sb2.append(" cipherSuite=");
        sb2.append(this.f5967b);
        sb2.append(" peerCertificates=");
        sb2.append(obj);
        sb2.append(" localCertificates=");
        List<Certificate> list = this.f5968c;
        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                Intrinsics.c(type, "type");
            }
            arrayList2.add(type);
        }
        sb2.append(arrayList2);
        sb2.append('}');
        return sb2.toString();
    }
}
