package k1;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: k1.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4000a {

    /* renamed from: a, reason: collision with root package name */
    public final Locale f50306a;

    public C4000a(Locale locale) {
        this.f50306a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C4000a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return Intrinsics.areEqual(this.f50306a.toLanguageTag(), ((C4000a) obj).f50306a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f50306a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f50306a.toLanguageTag();
    }
}
