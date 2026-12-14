package t2;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: t2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4845c {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f55089a = new LinkedHashMap();

    public abstract Object a(InterfaceC4844b interfaceC4844b);

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC4845c) {
            return Intrinsics.areEqual(this.f55089a, ((AbstractC4845c) obj).f55089a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f55089a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f55089a + ')';
    }
}
