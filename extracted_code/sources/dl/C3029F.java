package dl;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: dl.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3029F extends Aj.a {

    /* renamed from: b, reason: collision with root package name */
    public static final C3059o0 f42930b = new C3059o0();

    /* renamed from: a, reason: collision with root package name */
    public final String f42931a;

    public C3029F(String str) {
        super(f42930b);
        this.f42931a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3029F) && Intrinsics.areEqual(this.f42931a, ((C3029F) obj).f42931a);
    }

    public final int hashCode() {
        return this.f42931a.hashCode();
    }

    public final String toString() {
        return Rh.C.s(new StringBuilder("CoroutineName("), this.f42931a, ')');
    }
}
