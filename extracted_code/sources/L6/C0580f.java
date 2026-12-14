package L6;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: L6.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0580f implements C6.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9748a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9749b;

    public C0580f(int i10) {
        this.f9748a = i10;
        switch (i10) {
            case 1:
                this.f9749b = new C0580f(2);
                break;
            case 2:
                this.f9749b = new E6.v(5);
                break;
            default:
                this.f9749b = new C0580f(2);
                break;
        }
    }

    @Override // C6.k
    public final E6.E a(Object obj, int i10, int i11, C6.i iVar) {
        switch (this.f9748a) {
            case 0:
                return ((C0580f) this.f9749b).c(ImageDecoder.createSource((ByteBuffer) obj), i10, i11, iVar);
            case 1:
                return ((C0580f) this.f9749b).c(ImageDecoder.createSource(Y6.c.b((InputStream) obj)), i10, i11, iVar);
            default:
                return c(K2.D.a(obj), i10, i11, iVar);
        }
    }

    @Override // C6.k
    public final /* bridge */ /* synthetic */ boolean b(Object obj, C6.i iVar) {
        switch (this.f9748a) {
            case 0:
                break;
            case 1:
                break;
            default:
                K2.D.a(obj);
                break;
        }
        return true;
    }

    public C0577c c(ImageDecoder.Source source, int i10, int i11, C6.i iVar) {
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(source, new K6.b(i10, i11, iVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            decodeBitmap.getWidth();
            decodeBitmap.getHeight();
        }
        return new C0577c((E6.v) this.f9749b, decodeBitmap);
    }
}
