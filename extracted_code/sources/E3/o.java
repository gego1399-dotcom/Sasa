package E3;

import h1.AbstractC3533l;
import k3.C;

/* loaded from: classes.dex */
public final class o implements C {

    /* renamed from: b, reason: collision with root package name */
    public static final o f3870b = new o(true);

    /* renamed from: c, reason: collision with root package name */
    public static final o f3871c = new o(false);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3872a;

    public o(boolean z5) {
        this.f3872a = z5;
    }

    public final String toString() {
        return AbstractC3533l.l(new StringBuilder("IncorrectFragmentation{expected="), !this.f3872a, "}");
    }
}
