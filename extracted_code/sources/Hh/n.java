package Hh;

import Rd.A0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import g0.AbstractC3328c;
import java.nio.ByteBuffer;
import java.util.Locale;

/* loaded from: classes4.dex */
public class n extends View implements io.flutter.embedding.engine.renderer.l {

    /* renamed from: a, reason: collision with root package name */
    public ImageReader f6586a;

    /* renamed from: b, reason: collision with root package name */
    public Image f6587b;

    /* renamed from: c, reason: collision with root package name */
    public Bitmap f6588c;

    /* renamed from: d, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.i f6589d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f6590e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6591f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6592g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, int i10, int i11, int i12) {
        super(context, null);
        ImageReader e10 = e(i10, i11);
        this.f6590e = false;
        this.f6592g = false;
        this.f6586a = e10;
        this.f6591f = i12;
        setAlpha(BitmapDescriptorFactory.HUE_RED);
        this.f6590e = A0.A(getContext());
    }

    public static ImageReader e(int i10, int i11) {
        int i12;
        int i13;
        if (i10 <= 0) {
            Locale locale = Locale.US;
            Log.w("FlutterImageView", "ImageReader width must be greater than 0, but given width=" + i10 + ", set width=1");
            i12 = 1;
        } else {
            i12 = i10;
        }
        if (i11 <= 0) {
            Locale locale2 = Locale.US;
            Log.w("FlutterImageView", "ImageReader height must be greater than 0, but given height=" + i11 + ", set height=1");
            i13 = 1;
        } else {
            i13 = i11;
        }
        return Build.VERSION.SDK_INT >= 29 ? ImageReader.newInstance(i12, i13, 1, 3, 768L) : ImageReader.newInstance(i12, i13, 1, 3);
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void a(io.flutter.embedding.engine.renderer.i iVar) {
        if (AbstractC3328c.d(this.f6591f) == 0) {
            Surface surface = this.f6586a.getSurface();
            iVar.f47323c = surface;
            iVar.f47321a.onSurfaceWindowChanged(surface);
        }
        setAlpha(1.0f);
        this.f6589d = iVar;
        this.f6592g = true;
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void b() {
        if (this.f6592g) {
            setAlpha(BitmapDescriptorFactory.HUE_RED);
            c();
            this.f6588c = null;
            Image image = this.f6587b;
            if (image != null) {
                image.close();
                this.f6587b = null;
            }
            invalidate();
            this.f6592g = false;
        }
    }

    public final boolean c() {
        if (!this.f6592g) {
            return false;
        }
        Image acquireLatestImage = this.f6586a.acquireLatestImage();
        if (acquireLatestImage != null) {
            Image image = this.f6587b;
            if (image != null) {
                image.close();
                this.f6587b = null;
            }
            this.f6587b = acquireLatestImage;
            invalidate();
        }
        return acquireLatestImage != null;
    }

    public final void d() {
        this.f6586a.close();
    }

    public final void f(int i10, int i11) {
        if (this.f6589d == null) {
            return;
        }
        if (i10 == this.f6586a.getWidth() && i11 == this.f6586a.getHeight()) {
            return;
        }
        Image image = this.f6587b;
        if (image != null) {
            image.close();
            this.f6587b = null;
        }
        d();
        this.f6586a = e(i10, i11);
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public io.flutter.embedding.engine.renderer.i getAttachedRenderer() {
        return this.f6589d;
    }

    public ImageReader getImageReader() {
        return this.f6586a;
    }

    public Surface getSurface() {
        return this.f6586a.getSurface();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Image image = this.f6587b;
        if (image != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                HardwareBuffer hardwareBuffer = image.getHardwareBuffer();
                this.f6588c = Bitmap.wrapHardwareBuffer(hardwareBuffer, ColorSpace.get(ColorSpace.Named.SRGB));
                hardwareBuffer.close();
            } else {
                Image.Plane[] planes = image.getPlanes();
                if (planes.length == 1) {
                    Image.Plane plane = planes[0];
                    int rowStride = plane.getRowStride() / plane.getPixelStride();
                    int height = this.f6587b.getHeight();
                    Bitmap bitmap = this.f6588c;
                    if (bitmap == null || bitmap.getWidth() != rowStride || this.f6588c.getHeight() != height) {
                        this.f6588c = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
                    }
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.rewind();
                    this.f6588c.copyPixelsFromBuffer(buffer);
                }
            }
        }
        Bitmap bitmap2 = this.f6588c;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        if (!this.f6590e) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        setMeasuredDimension(Math.max(View.MeasureSpec.getSize(i10), mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i11), View.MeasureSpec.getMode(i11) == 0 ? 1 : 0));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        if (!(i10 == this.f6586a.getWidth() && i11 == this.f6586a.getHeight()) && this.f6591f == 1 && this.f6592g) {
            f(i10, i11);
            io.flutter.embedding.engine.renderer.i iVar = this.f6589d;
            Surface surface = this.f6586a.getSurface();
            iVar.f47323c = surface;
            iVar.f47321a.onSurfaceWindowChanged(surface);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void pause() {
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void resume() {
    }
}
