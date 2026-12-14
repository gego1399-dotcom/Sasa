package y3;

import java.util.Arrays;
import java.util.Objects;

/* renamed from: y3.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5293c extends AbstractC5300j {

    /* renamed from: b, reason: collision with root package name */
    public final String f58201b;

    /* renamed from: c, reason: collision with root package name */
    public final int f58202c;

    /* renamed from: d, reason: collision with root package name */
    public final int f58203d;

    /* renamed from: e, reason: collision with root package name */
    public final long f58204e;

    /* renamed from: f, reason: collision with root package name */
    public final long f58205f;

    /* renamed from: g, reason: collision with root package name */
    public final AbstractC5300j[] f58206g;

    public C5293c(String str, int i10, int i11, long j10, long j11, AbstractC5300j[] abstractC5300jArr) {
        super("CHAP");
        this.f58201b = str;
        this.f58202c = i10;
        this.f58203d = i11;
        this.f58204e = j10;
        this.f58205f = j11;
        this.f58206g = abstractC5300jArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5293c.class == obj.getClass()) {
            C5293c c5293c = (C5293c) obj;
            if (this.f58202c == c5293c.f58202c && this.f58203d == c5293c.f58203d && this.f58204e == c5293c.f58204e && this.f58205f == c5293c.f58205f && Objects.equals(this.f58201b, c5293c.f58201b) && Arrays.equals(this.f58206g, c5293c.f58206g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (((((((527 + this.f58202c) * 31) + this.f58203d) * 31) + ((int) this.f58204e)) * 31) + ((int) this.f58205f)) * 31;
        String str = this.f58201b;
        return i10 + (str != null ? str.hashCode() : 0);
    }
}
