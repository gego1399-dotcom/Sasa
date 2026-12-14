package n5;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import g0.AbstractC3328c;
import j5.C3922b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import l5.C4142a;

/* loaded from: classes3.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final C3922b f52151a = new C3922b();

    public static final boolean a(j5.j jVar) {
        ImageView imageView;
        int i10 = jVar.f49872C;
        C4142a c4142a = jVar.f49879c;
        k5.g gVar = jVar.f49893s;
        int d7 = AbstractC3328c.d(i10);
        if (d7 == 0) {
            return false;
        }
        if (d7 != 1) {
            if (d7 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (!(gVar instanceof k5.c) && (!(c4142a instanceof C4142a) || !(gVar instanceof k5.e) || (imageView = c4142a.f51282b) == null || imageView != ((k5.e) gVar).f50530a)) {
                return false;
            }
        }
        return true;
    }

    public static final Drawable b(j5.j jVar, Drawable drawable, Integer num) {
        if (drawable != null) {
            return drawable;
        }
        if (num == null || num.intValue() == 0) {
            return null;
        }
        Drawable D10 = Hf.c.D(jVar.f49877a, num.intValue());
        if (D10 != null) {
            return D10;
        }
        throw new IllegalStateException(Intrinsics.j(num, "Invalid resource ID: ").toString());
    }
}
