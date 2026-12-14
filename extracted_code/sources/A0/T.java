package A0;

import android.graphics.Shader;

/* loaded from: classes3.dex */
public final class T extends AbstractC0073q {

    /* renamed from: a, reason: collision with root package name */
    public final long f279a;

    public T(long j10) {
        this.f279a = j10;
    }

    @Override // A0.AbstractC0073q
    public final void a(float f6, long j10, C0065i c0065i) {
        c0065i.g(1.0f);
        long j11 = this.f279a;
        if (f6 != 1.0f) {
            j11 = C0076u.b(C0076u.d(j11) * f6, j11);
        }
        c0065i.i(j11);
        if (((Shader) c0065i.f305c) != null) {
            c0065i.l(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof T) {
            return C0076u.c(this.f279a, ((T) obj).f279a);
        }
        return false;
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f279a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) C0076u.i(this.f279a)) + ')';
    }
}
