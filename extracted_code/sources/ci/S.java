package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class S {

    /* renamed from: a, reason: collision with root package name */
    public final C1631j0 f23853a;

    /* renamed from: b, reason: collision with root package name */
    public final C1631j0 f23854b;

    /* renamed from: c, reason: collision with root package name */
    public final C1631j0 f23855c;

    /* renamed from: d, reason: collision with root package name */
    public final K f23856d;

    /* renamed from: e, reason: collision with root package name */
    public final String f23857e;

    /* renamed from: f, reason: collision with root package name */
    public final C1631j0 f23858f;

    public S(C1631j0 c1631j0, C1631j0 c1631j02, C1631j0 c1631j03, K k10, String str, C1631j0 c1631j04) {
        this.f23853a = c1631j0;
        this.f23854b = c1631j02;
        this.f23855c = c1631j03;
        this.f23856d = k10;
        this.f23857e = str;
        this.f23858f = c1631j04;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23853a, this.f23854b, this.f23855c, this.f23856d, this.f23857e, this.f23858f);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), S.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        S s6 = (S) obj;
        return android.support.v4.media.session.a.n(this.f23853a, s6.f23853a) && android.support.v4.media.session.a.n(this.f23854b, s6.f23854b) && android.support.v4.media.session.a.n(this.f23855c, s6.f23855c) && android.support.v4.media.session.a.n(this.f23856d, s6.f23856d) && android.support.v4.media.session.a.n(this.f23857e, s6.f23857e) && android.support.v4.media.session.a.n(this.f23858f, s6.f23858f);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23858f) + ((android.support.v4.media.session.a.p(this.f23857e) + ((android.support.v4.media.session.a.p(this.f23856d) + ((android.support.v4.media.session.a.p(this.f23855c) + ((android.support.v4.media.session.a.p(this.f23854b) + ((android.support.v4.media.session.a.p(this.f23853a) + (S.class.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PlatformBitmapPinConfig(backgroundColor=" + this.f23853a + ", borderColor=" + this.f23854b + ", glyphColor=" + this.f23855c + ", glyphBitmap=" + this.f23856d + ", glyphText=" + this.f23857e + ", glyphTextColor=" + this.f23858f + ")";
    }
}
