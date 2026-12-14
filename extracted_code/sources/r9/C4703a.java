package r9;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;

/* renamed from: r9.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4703a {

    /* renamed from: a, reason: collision with root package name */
    public final C4479d f54533a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f54534b;

    public C4703a(C4479d c4479d, Uri url) {
        Intrinsics.d(url, "url");
        this.f54533a = c4479d;
        this.f54534b = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4703a)) {
            return false;
        }
        C4703a c4703a = (C4703a) obj;
        return Intrinsics.areEqual(this.f54533a, c4703a.f54533a) && Intrinsics.areEqual(this.f54534b, c4703a.f54534b) && Intrinsics.areEqual("cko-redirect", "cko-redirect");
    }

    public final int hashCode() {
        return ((this.f54534b.hashCode() + (this.f54533a.hashCode() * 31)) * 31) + 48640482;
    }

    public final String toString() {
        return "LaunchSpec(authTabIntent=" + this.f54533a + ", url=" + this.f54534b + ", redirectScheme=cko-redirect)";
    }
}
