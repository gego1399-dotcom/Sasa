package L6;

import android.content.Context;
import android.graphics.Bitmap;

/* renamed from: L6.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0578d implements C6.m {
    @Override // C6.m
    public final E6.E a(Context context, E6.E e10, int i10, int i11) {
        if (!Y6.m.k(i10, i11)) {
            throw new IllegalArgumentException(j0.f.e(i10, i11, "Cannot apply transformation on width: ", " or height: ", " less than or equal to zero and not Target.SIZE_ORIGINAL"));
        }
        F6.a aVar = com.bumptech.glide.b.a(context).f25478a;
        Bitmap bitmap = (Bitmap) e10.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap c2 = c(aVar, bitmap, i10, i11);
        return bitmap.equals(c2) ? e10 : C0577c.d(aVar, c2);
    }

    public abstract Bitmap c(F6.a aVar, Bitmap bitmap, int i10, int i11);
}
