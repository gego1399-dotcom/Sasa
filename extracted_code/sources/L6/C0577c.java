package L6;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* renamed from: L6.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0577c implements E6.E, E6.A {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9743a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9744b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9745c;

    public C0577c(F6.a aVar, Bitmap bitmap) {
        Y6.g.c(bitmap, "Bitmap must not be null");
        this.f9744b = bitmap;
        Y6.g.c(aVar, "BitmapPool must not be null");
        this.f9745c = aVar;
    }

    public static C0577c d(F6.a aVar, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new C0577c(aVar, bitmap);
    }

    @Override // E6.A
    public final void a() {
        switch (this.f9743a) {
            case 0:
                ((Bitmap) this.f9744b).prepareToDraw();
                break;
            default:
                E6.E e10 = (E6.E) this.f9745c;
                if (e10 instanceof E6.A) {
                    ((E6.A) e10).a();
                    break;
                }
                break;
        }
    }

    @Override // E6.E
    public final void b() {
        switch (this.f9743a) {
            case 0:
                ((F6.a) this.f9745c).d((Bitmap) this.f9744b);
                break;
            default:
                ((E6.E) this.f9745c).b();
                break;
        }
    }

    @Override // E6.E
    public final Class c() {
        switch (this.f9743a) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // E6.E
    public final Object get() {
        switch (this.f9743a) {
            case 0:
                return (Bitmap) this.f9744b;
            default:
                return new BitmapDrawable((Resources) this.f9744b, (Bitmap) ((E6.E) this.f9745c).get());
        }
    }

    @Override // E6.E
    public final int getSize() {
        switch (this.f9743a) {
            case 0:
                return Y6.m.c((Bitmap) this.f9744b);
            default:
                return ((E6.E) this.f9745c).getSize();
        }
    }

    public C0577c(Resources resources, E6.E e10) {
        Y6.g.c(resources, "Argument must not be null");
        this.f9744b = resources;
        Y6.g.c(e10, "Argument must not be null");
        this.f9745c = e10;
    }
}
