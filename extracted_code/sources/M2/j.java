package M2;

import Rh.C;
import com.google.android.gms.internal.measurement.AbstractC2205j0;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final long f10103a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10104b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10105c;

    /* renamed from: d, reason: collision with root package name */
    public int f10106d;

    public j(String str, long j10, long j11) {
        this.f10105c = str == null ? "" : str;
        this.f10103a = j10;
        this.f10104b = j11;
    }

    public final j a(j jVar, String str) {
        j jVar2;
        String E10 = AbstractC2205j0.E(str, this.f10105c);
        if (jVar != null) {
            long j10 = jVar.f10104b;
            if (E10.equals(AbstractC2205j0.E(str, jVar.f10105c))) {
                long j11 = this.f10104b;
                if (j11 != -1) {
                    long j12 = this.f10103a;
                    jVar2 = null;
                    if (j12 + j11 == jVar.f10103a) {
                        return new j(E10, j12, j10 != -1 ? j11 + j10 : -1L);
                    }
                } else {
                    jVar2 = null;
                }
                if (j10 == -1) {
                    return jVar2;
                }
                long j13 = jVar.f10103a;
                if (j13 + j10 == this.f10103a) {
                    return new j(E10, j13, j11 != -1 ? j10 + j11 : -1L);
                }
                return jVar2;
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            j jVar = (j) obj;
            if (this.f10103a == jVar.f10103a && this.f10104b == jVar.f10104b && this.f10105c.equals(jVar.f10105c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f10106d == 0) {
            this.f10106d = this.f10105c.hashCode() + ((((527 + ((int) this.f10103a)) * 31) + ((int) this.f10104b)) * 31);
        }
        return this.f10106d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RangedUri(referenceUri=");
        sb2.append(this.f10105c);
        sb2.append(", start=");
        sb2.append(this.f10103a);
        sb2.append(", length=");
        return C.l(this.f10104b, ")", sb2);
    }
}
