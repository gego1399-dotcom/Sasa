package gi;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: gi.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3391g {

    /* renamed from: a, reason: collision with root package name */
    public final String f45398a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f45399b;

    public C3391g(String str, boolean z5) {
        this.f45398a = str;
        this.f45399b = z5;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f45398a, Boolean.valueOf(this.f45399b));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3391g)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return android.support.v4.media.session.a.o(a(), ((C3391g) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return "SharedPreferencesPigeonOptions(fileName=" + this.f45398a + ", useDataStore=" + this.f45399b + ")";
    }
}
