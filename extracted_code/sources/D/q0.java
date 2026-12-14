package D;

import D.q0;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.util.Log;
import android.util.Size;
import android.widget.Magnifier;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class q0 implements o0, Lh.a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2983a;

    public static void c(q0 q0Var, ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo) {
        imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
        imageDecoder.setAllocator(1);
        Ih.h hVar = (Ih.h) q0Var.f2983a;
        if (hVar != null) {
            Size size = imageInfo.getSize();
            FlutterJNI.nativeImageHeaderCallback(hVar.f8122a, size.getWidth(), size.getHeight());
        }
    }

    @Override // D.o0
    public void a(long j10, long j11) {
        ((Magnifier) this.f2983a).show(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    @Override // Lh.a
    public Bitmap b(ByteBuffer byteBuffer, Lh.d dVar) {
        try {
            return ImageDecoder.decodeBitmap(ImageDecoder.createSource(byteBuffer), new ImageDecoder$OnHeaderDecodedListener() { // from class: Lh.b
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    q0.c(q0.this, imageDecoder, imageInfo);
                }
            });
        } catch (IOException e10) {
            Log.e("FlutterImageDecoderImplDefault", "Failed to decode image", e10);
            return null;
        }
    }

    public void d() {
        ((Magnifier) this.f2983a).dismiss();
    }

    public long e() {
        return (((Magnifier) this.f2983a).getHeight() & 4294967295L) | (((Magnifier) this.f2983a).getWidth() << 32);
    }

    public void f() {
        ((Magnifier) this.f2983a).update();
    }
}
