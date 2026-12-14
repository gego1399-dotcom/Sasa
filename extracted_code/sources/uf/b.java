package uf;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final b f55494b = new b(0);

    /* renamed from: c, reason: collision with root package name */
    public static final b f55495c = new b(1);

    /* renamed from: d, reason: collision with root package name */
    public static final b f55496d = new b(2);

    /* renamed from: e, reason: collision with root package name */
    public static final b f55497e = new b(3);

    /* renamed from: f, reason: collision with root package name */
    public static final b f55498f = new b(4);

    /* renamed from: a, reason: collision with root package name */
    public final int f55499a;

    public b(int i10) {
        this.f55499a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && b.class == obj.getClass() && this.f55499a == ((b) obj).f55499a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f55499a)});
    }
}
