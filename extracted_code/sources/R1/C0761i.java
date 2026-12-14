package R1;

import android.os.Build;
import android.view.DisplayCutout;
import java.util.Objects;

/* renamed from: R1.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0761i {

    /* renamed from: a, reason: collision with root package name */
    public final DisplayCutout f13169a;

    public C0761i(DisplayCutout displayCutout) {
        this.f13169a = displayCutout;
    }

    public static C0761i f(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new C0761i(displayCutout);
    }

    public final int a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return D0.o.i(this.f13169a);
        }
        return 0;
    }

    public final int b() {
        if (Build.VERSION.SDK_INT >= 28) {
            return D0.o.j(this.f13169a);
        }
        return 0;
    }

    public final int c() {
        if (Build.VERSION.SDK_INT >= 28) {
            return D0.o.k(this.f13169a);
        }
        return 0;
    }

    public final int d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return D0.o.l(this.f13169a);
        }
        return 0;
    }

    public final I1.b e() {
        return Build.VERSION.SDK_INT >= 30 ? I1.b.d(D0.j.f(this.f13169a)) : I1.b.f6916e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0761i.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f13169a, ((C0761i) obj).f13169a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f13169a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f13169a + "}";
    }
}
