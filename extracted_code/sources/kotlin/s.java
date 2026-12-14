package kotlin;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class s implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final short f50915a;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.e(this.f50915a & 65535, ((s) obj).f50915a & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            return this.f50915a == ((s) obj).f50915a;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f50915a);
    }

    public final String toString() {
        return String.valueOf(this.f50915a & 65535);
    }
}
