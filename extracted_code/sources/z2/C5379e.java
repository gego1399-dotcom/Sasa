package z2;

import D4.AbstractC0257e;
import android.media.AudioAttributes;
import android.os.Build;

/* renamed from: z2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5379e {

    /* renamed from: c, reason: collision with root package name */
    public static final C5379e f58880c = new C5379e(0);

    /* renamed from: a, reason: collision with root package name */
    public final int f58881a;

    /* renamed from: b, reason: collision with root package name */
    public AudioAttributes f58882b;

    static {
        j0.f.q(0, 1, 2, 3, 4);
        C2.P.L(5);
        C2.P.L(6);
    }

    public C5379e(int i10) {
        this.f58881a = i10;
    }

    public final AudioAttributes a() {
        if (this.f58882b == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f58881a).setFlags(0).setUsage(1);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 29) {
                AbstractC0257e.k(usage);
                AbstractC0257e.a(usage);
            }
            if (i10 >= 32) {
                AbstractC5378d.b(usage);
                AbstractC5378d.a(usage);
            }
            this.f58882b = usage.build();
        }
        return this.f58882b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C5379e.class == obj.getClass() && this.f58881a == ((C5379e) obj).f58881a;
    }

    public final int hashCode() {
        return ((((((527 + this.f58881a) * 961) + 1) * 31) + 1) * 29791) + 1;
    }
}
