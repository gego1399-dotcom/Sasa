package G9;

import W9.p;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class h implements j {

    /* renamed from: a, reason: collision with root package name */
    public final p f5709a;

    public h(p pVar) {
        this.f5709a = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.areEqual(this.f5709a, ((h) obj).f5709a);
    }

    public final int hashCode() {
        return this.f5709a.hashCode();
    }

    public final String toString() {
        return "Account(contactItem=" + this.f5709a + ")";
    }
}
