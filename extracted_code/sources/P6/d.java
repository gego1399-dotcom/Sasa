package P6;

import C6.m;
import E6.E;
import L6.C0577c;
import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;

/* loaded from: classes3.dex */
public final class d implements m {

    /* renamed from: b, reason: collision with root package name */
    public final m f12371b;

    public d(m mVar) {
        Y6.g.c(mVar, "Argument must not be null");
        this.f12371b = mVar;
    }

    @Override // C6.m
    public final E a(Context context, E e10, int i10, int i11) {
        c cVar = (c) e10.get();
        E c0577c = new C0577c(com.bumptech.glide.b.a(context).f25478a, ((h) cVar.f12361a.f12360b).f12392l);
        m mVar = this.f12371b;
        E a2 = mVar.a(context, c0577c, i10, i11);
        if (!c0577c.equals(a2)) {
            c0577c.b();
        }
        ((h) cVar.f12361a.f12360b).c(mVar, (Bitmap) a2.get());
        return e10;
    }

    @Override // C6.f
    public final void b(MessageDigest messageDigest) {
        this.f12371b.b(messageDigest);
    }

    @Override // C6.f
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f12371b.equals(((d) obj).f12371b);
        }
        return false;
    }

    @Override // C6.f
    public final int hashCode() {
        return this.f12371b.hashCode();
    }
}
