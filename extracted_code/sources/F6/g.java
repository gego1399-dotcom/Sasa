package F6;

import E6.v;
import Y6.m;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes3.dex */
public final class g implements a {

    /* renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config f4980f = Bitmap.Config.ARGB_8888;

    /* renamed from: a, reason: collision with root package name */
    public final k f4981a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f4982b;

    /* renamed from: c, reason: collision with root package name */
    public final v f4983c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4984d;

    /* renamed from: e, reason: collision with root package name */
    public long f4985e;

    public g(long j10) {
        k kVar = new k();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f4984d = j10;
        this.f4981a = kVar;
        this.f4982b = unmodifiableSet;
        this.f4983c = new v(6);
    }

    public final synchronized Bitmap a(int i10, int i11, Bitmap.Config config) {
        Bitmap b7;
        try {
            if (config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            b7 = this.f4981a.b(i10, i11, config != null ? config : f4980f);
            if (b7 != null) {
                long j10 = this.f4985e;
                this.f4981a.getClass();
                this.f4985e = j10 - m.c(b7);
                this.f4983c.getClass();
                b7.setHasAlpha(true);
                b7.setPremultiplied(true);
            } else if (Log.isLoggable("LruBitmapPool", 3)) {
                this.f4981a.getClass();
                k.c(m.d(config) * i10 * i11, config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f4981a.getClass();
                k.c(m.d(config) * i10 * i11, config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.f4981a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return b7;
    }

    @Override // F6.a
    public final void b(int i10) {
        Log.isLoggable("LruBitmapPool", 3);
        if (i10 >= 40 || i10 >= 20) {
            i();
        } else if (i10 >= 20 || i10 == 15) {
            e(this.f4984d / 2);
        }
    }

    @Override // F6.a
    public final Bitmap c(int i10, int i11, Bitmap.Config config) {
        Bitmap a2 = a(i10, i11, config);
        if (a2 != null) {
            return a2;
        }
        if (config == null) {
            config = f4980f;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // F6.a
    public final synchronized void d(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                this.f4981a.getClass();
                if (m.c(bitmap) <= this.f4984d && this.f4982b.contains(bitmap.getConfig())) {
                    this.f4981a.getClass();
                    int c2 = m.c(bitmap);
                    this.f4981a.e(bitmap);
                    this.f4983c.getClass();
                    this.f4985e += c2;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        this.f4981a.getClass();
                        k.c(m.c(bitmap), bitmap.getConfig());
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Objects.toString(this.f4981a);
                    }
                    e(this.f4984d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f4981a.getClass();
                k.c(m.c(bitmap), bitmap.getConfig());
                bitmap.isMutable();
                this.f4982b.contains(bitmap.getConfig());
            }
            bitmap.recycle();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void e(long j10) {
        while (this.f4985e > j10) {
            try {
                k kVar = this.f4981a;
                Bitmap bitmap = (Bitmap) kVar.f4996b.L();
                if (bitmap != null) {
                    kVar.a(Integer.valueOf(m.c(bitmap)), bitmap);
                }
                if (bitmap == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        Objects.toString(this.f4981a);
                    }
                    this.f4985e = 0L;
                    return;
                }
                this.f4983c.getClass();
                long j11 = this.f4985e;
                this.f4981a.getClass();
                this.f4985e = j11 - m.c(bitmap);
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.f4981a.getClass();
                    k.c(m.c(bitmap), bitmap.getConfig());
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Objects.toString(this.f4981a);
                }
                bitmap.recycle();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // F6.a
    public final void i() {
        Log.isLoggable("LruBitmapPool", 3);
        e(0L);
    }

    @Override // F6.a
    public final Bitmap n(int i10, int i11, Bitmap.Config config) {
        Bitmap a2 = a(i10, i11, config);
        if (a2 != null) {
            a2.eraseColor(0);
            return a2;
        }
        if (config == null) {
            config = f4980f;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }
}
