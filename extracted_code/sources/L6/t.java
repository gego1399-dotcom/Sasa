package L6;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* loaded from: classes3.dex */
public final class t extends AbstractC0578d {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f9778b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(C6.f.f2625a);

    @Override // C6.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f9778b);
    }

    @Override // L6.AbstractC0578d
    public final Bitmap c(F6.a aVar, Bitmap bitmap, int i10, int i11) {
        return z.b(aVar, bitmap, i10, i11);
    }

    @Override // C6.f
    public final boolean equals(Object obj) {
        return obj instanceof t;
    }

    @Override // C6.f
    public final int hashCode() {
        return 1572326941;
    }
}
