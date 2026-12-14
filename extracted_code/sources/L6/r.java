package L6;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* loaded from: classes3.dex */
public final class r implements C6.m {

    /* renamed from: b, reason: collision with root package name */
    public final C6.m f9776b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9777c;

    public r(C6.m mVar, boolean z5) {
        this.f9776b = mVar;
        this.f9777c = z5;
    }

    @Override // C6.m
    public final E6.E a(Context context, E6.E e10, int i10, int i11) {
        F6.a aVar = com.bumptech.glide.b.a(context).f25478a;
        Drawable drawable = (Drawable) e10.get();
        C0577c a2 = q.a(aVar, drawable, i10, i11);
        if (a2 != null) {
            E6.E a10 = this.f9776b.a(context, a2, i10, i11);
            if (!a10.equals(a2)) {
                return new C0577c(context.getResources(), a10);
            }
            a10.b();
            return e10;
        }
        if (!this.f9777c) {
            return e10;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // C6.f
    public final void b(MessageDigest messageDigest) {
        this.f9776b.b(messageDigest);
    }

    @Override // C6.f
    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f9776b.equals(((r) obj).f9776b);
        }
        return false;
    }

    @Override // C6.f
    public final int hashCode() {
        return this.f9776b.hashCode();
    }
}
