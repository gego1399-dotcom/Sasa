package io.flutter.plugin.platform;

import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.view.TextureRegistry$ImageTextureEntry;

/* renamed from: io.flutter.plugin.platform.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3777c implements k {

    /* renamed from: a, reason: collision with root package name */
    public TextureRegistry$ImageTextureEntry f47415a;

    /* renamed from: b, reason: collision with root package name */
    public ImageReader f47416b;

    /* renamed from: c, reason: collision with root package name */
    public int f47417c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f47418d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f47419e = new Handler();

    /* renamed from: f, reason: collision with root package name */
    public final C3776b f47420f = new C3776b(this);

    public C3777c(TextureRegistry$ImageTextureEntry textureRegistry$ImageTextureEntry) {
        if (Build.VERSION.SDK_INT < 29) {
            throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
        }
        this.f47415a = textureRegistry$ImageTextureEntry;
    }

    @Override // io.flutter.plugin.platform.k
    public final void a(int i10, int i11) {
        ImageReader newInstance;
        ImageReader imageReader = this.f47416b;
        if (imageReader != null && this.f47417c == i10 && this.f47418d == i11) {
            return;
        }
        if (imageReader != null) {
            this.f47415a.pushImage(null);
            this.f47416b.close();
            this.f47416b = null;
        }
        this.f47417c = i10;
        this.f47418d = i11;
        int i12 = Build.VERSION.SDK_INT;
        Handler handler = this.f47419e;
        C3776b c3776b = this.f47420f;
        if (i12 >= 33) {
            ImageReader.Builder builder = new ImageReader.Builder(this.f47417c, this.f47418d);
            builder.setMaxImages(4);
            builder.setImageFormat(34);
            builder.setUsage(256L);
            newInstance = builder.build();
            newInstance.setOnImageAvailableListener(c3776b, handler);
        } else {
            if (i12 < 29) {
                throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
            }
            newInstance = ImageReader.newInstance(i10, i11, 34, 4, 256L);
            newInstance.setOnImageAvailableListener(c3776b, handler);
        }
        this.f47416b = newInstance;
    }

    @Override // io.flutter.plugin.platform.k
    public final int getHeight() {
        return this.f47418d;
    }

    @Override // io.flutter.plugin.platform.k
    public final long getId() {
        return this.f47415a.id();
    }

    @Override // io.flutter.plugin.platform.k
    public final Surface getSurface() {
        return this.f47416b.getSurface();
    }

    @Override // io.flutter.plugin.platform.k
    public final int getWidth() {
        return this.f47417c;
    }

    @Override // io.flutter.plugin.platform.k
    public final void release() {
        if (this.f47416b != null) {
            this.f47415a.pushImage(null);
            this.f47416b.close();
            this.f47416b = null;
        }
        this.f47415a = null;
    }
}
