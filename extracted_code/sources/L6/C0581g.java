package L6;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.security.MessageDigest;

/* renamed from: L6.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0581g extends AbstractC0578d {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f9750b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(C6.f.f2625a);

    @Override // C6.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f9750b);
    }

    @Override // L6.AbstractC0578d
    public final Bitmap c(F6.a aVar, Bitmap bitmap, int i10, int i11) {
        float width;
        float height;
        Paint paint = z.f9793a;
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        int width2 = bitmap.getWidth() * i11;
        int height2 = bitmap.getHeight() * i10;
        float f6 = BitmapDescriptorFactory.HUE_RED;
        if (width2 > height2) {
            width = i11 / bitmap.getHeight();
            f6 = (i10 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i10 / bitmap.getWidth();
            height = (i11 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (f6 + 0.5f), (int) (height + 0.5f));
        Bitmap n = aVar.n(i10, i11, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        n.setHasAlpha(bitmap.hasAlpha());
        z.a(bitmap, n, matrix);
        return n;
    }

    @Override // C6.f
    public final boolean equals(Object obj) {
        return obj instanceof C0581g;
    }

    @Override // C6.f
    public final int hashCode() {
        return -599754482;
    }
}
