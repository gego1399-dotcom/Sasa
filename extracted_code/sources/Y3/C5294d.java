package y3;

import java.util.Arrays;
import java.util.Objects;

/* renamed from: y3.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5294d extends AbstractC5300j {

    /* renamed from: b, reason: collision with root package name */
    public final String f58207b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f58208c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f58209d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f58210e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC5300j[] f58211f;

    public C5294d(String str, boolean z5, boolean z6, String[] strArr, AbstractC5300j[] abstractC5300jArr) {
        super("CTOC");
        this.f58207b = str;
        this.f58208c = z5;
        this.f58209d = z6;
        this.f58210e = strArr;
        this.f58211f = abstractC5300jArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5294d.class == obj.getClass()) {
            C5294d c5294d = (C5294d) obj;
            if (this.f58208c == c5294d.f58208c && this.f58209d == c5294d.f58209d && Objects.equals(this.f58207b, c5294d.f58207b) && Arrays.equals(this.f58210e, c5294d.f58210e) && Arrays.equals(this.f58211f, c5294d.f58211f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (((527 + (this.f58208c ? 1 : 0)) * 31) + (this.f58209d ? 1 : 0)) * 31;
        String str = this.f58207b;
        return i10 + (str != null ? str.hashCode() : 0);
    }
}
