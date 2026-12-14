package L6;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* loaded from: classes3.dex */
public final class h extends AbstractC0578d {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f9751b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(C6.f.f2625a);

    @Override // C6.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f9751b);
    }

    @Override // L6.AbstractC0578d
    public final Bitmap c(F6.a aVar, Bitmap bitmap, int i10, int i11) {
        Paint paint = z.f9793a;
        if (bitmap.getWidth() > i10 || bitmap.getHeight() > i11) {
            Log.isLoggable("TransformationUtils", 2);
            return z.b(aVar, bitmap, i10, i11);
        }
        Log.isLoggable("TransformationUtils", 2);
        return bitmap;
    }

    @Override // C6.f
    public final boolean equals(Object obj) {
        return obj instanceof h;
    }

    @Override // C6.f
    public final int hashCode() {
        return -670243078;
    }
}
