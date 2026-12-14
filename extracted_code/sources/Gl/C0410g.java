package Gl;

import Rd.A0;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Gl.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0410g {

    /* renamed from: c, reason: collision with root package name */
    public static final C0410g f5913c = new C0410g(CollectionsKt.K0(new ArrayList()), null);

    /* renamed from: a, reason: collision with root package name */
    public final Set f5914a;

    /* renamed from: b, reason: collision with root package name */
    public final A0 f5915b;

    public C0410g(Set set, A0 a02) {
        this.f5914a = set;
        this.f5915b = a02;
    }

    public final void a(String hostname, Function0 function0) {
        Intrinsics.d(hostname, "hostname");
        Set set = this.f5914a;
        List emptyList = CollectionsKt.emptyList();
        Iterator it = set.iterator();
        if (it.hasNext()) {
            throw Rh.C.h(it);
        }
        if (emptyList.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) function0.invoke();
        for (X509Certificate x509Certificate : list) {
            Iterator it2 = emptyList.iterator();
            if (it2.hasNext()) {
                throw Rh.C.h(it2);
            }
        }
        StringBuilder sb2 = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb2.append("\n    ");
            sb2.append(P4.y.x0(x509Certificate2));
            sb2.append(": ");
            sb2.append(x509Certificate2.getSubjectDN().getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(hostname);
        sb2.append(":");
        Iterator it3 = emptyList.iterator();
        while (it3.hasNext()) {
            if (it3.next() != null) {
                throw new ClassCastException();
            }
            sb2.append("\n    null");
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(sb3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0410g)) {
            return false;
        }
        C0410g c0410g = (C0410g) obj;
        return Intrinsics.areEqual(c0410g.f5914a, this.f5914a) && Intrinsics.areEqual(c0410g.f5915b, this.f5915b);
    }

    public final int hashCode() {
        int hashCode = (this.f5914a.hashCode() + 1517) * 41;
        A0 a02 = this.f5915b;
        return hashCode + (a02 != null ? a02.hashCode() : 0);
    }
}
