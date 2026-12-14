package Qd;

import Rh.C;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: c, reason: collision with root package name */
    public static final j f12855c = new j(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f12856a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12857b;

    public j(int i10, int i11) {
        this.f12856a = i10;
        this.f12857b = i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(j.class.getSimpleName());
        sb2.append("[position = ");
        sb2.append(this.f12856a);
        sb2.append(", length = ");
        return C.k(this.f12857b, "]", sb2);
    }
}
