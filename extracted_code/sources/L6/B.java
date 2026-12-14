package L6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;

/* loaded from: classes3.dex */
public final class B implements C6.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9726a;

    public /* synthetic */ B(int i10) {
        this.f9726a = i10;
    }

    @Override // C6.k
    public final E6.E a(Object obj, int i10, int i11, C6.i iVar) {
        switch (this.f9726a) {
            case 0:
                return new A((Bitmap) obj);
            case 1:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new N6.d(drawable, 0);
                }
                return null;
            default:
                return new A((File) obj);
        }
    }

    @Override // C6.k
    public final /* bridge */ /* synthetic */ boolean b(Object obj, C6.i iVar) {
        switch (this.f9726a) {
            case 0:
                break;
            case 1:
                break;
            default:
                break;
        }
        return true;
    }
}
