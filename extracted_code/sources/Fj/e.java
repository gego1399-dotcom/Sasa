package fj;

import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class e implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f44775a;

    public e(Throwable th2) {
        this.f44775a = th2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return Objects.equals(this.f44775a, ((e) obj).f44775a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f44775a.hashCode();
    }

    public final String toString() {
        return "NotificationLite.Error[" + this.f44775a + "]";
    }
}
