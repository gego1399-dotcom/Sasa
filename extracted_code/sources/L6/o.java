package L6;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.DisplayMetrics;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: f, reason: collision with root package name */
    public static final C6.h f9764f = C6.h.b(C6.a.f2622c, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");

    /* renamed from: g, reason: collision with root package name */
    public static final C6.h f9765g = new C6.h("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, C6.h.f2626e);

    /* renamed from: h, reason: collision with root package name */
    public static final C6.h f9766h;

    /* renamed from: i, reason: collision with root package name */
    public static final C6.h f9767i;

    /* renamed from: j, reason: collision with root package name */
    public static final E6.v f9768j;

    /* renamed from: k, reason: collision with root package name */
    public static final ArrayDeque f9769k;

    /* renamed from: a, reason: collision with root package name */
    public final F6.a f9770a;

    /* renamed from: b, reason: collision with root package name */
    public final DisplayMetrics f9771b;

    /* renamed from: c, reason: collision with root package name */
    public final F6.f f9772c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f9773d;

    /* renamed from: e, reason: collision with root package name */
    public final u f9774e = u.a();

    static {
        m mVar = m.f9756b;
        Boolean bool = Boolean.FALSE;
        f9766h = C6.h.b(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f9767i = C6.h.b(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f9768j = new E6.v(27);
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        char[] cArr = Y6.m.f18683a;
        f9769k = new ArrayDeque(0);
    }

    public o(ArrayList arrayList, DisplayMetrics displayMetrics, F6.a aVar, F6.f fVar) {
        this.f9773d = arrayList;
        Y6.g.c(displayMetrics, "Argument must not be null");
        this.f9771b = displayMetrics;
        Y6.g.c(aVar, "Argument must not be null");
        this.f9770a = aVar;
        Y6.g.c(fVar, "Argument must not be null");
        this.f9772c = fVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        throw r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap c(L6.v r8, android.graphics.BitmapFactory.Options r9, L6.n r10, F6.a r11) {
        /*
            boolean r0 = r9.inJustDecodeBounds
            if (r0 != 0) goto La
            r10.m0()
            r8.j()
        La:
            int r0 = r9.outWidth
            int r1 = r9.outHeight
            java.lang.String r2 = r9.outMimeType
            java.util.concurrent.locks.Lock r3 = L6.z.f9794b
            r3.lock()
            android.graphics.Bitmap r8 = r8.g(r9)     // Catch: java.lang.IllegalArgumentException -> L1d java.lang.Throwable -> L5e
            r3.unlock()
            return r8
        L1d:
            r3 = move-exception
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L5e
            java.lang.String r5 = "Exception decoding bitmap, outWidth: "
            java.lang.String r6 = ", outHeight: "
            java.lang.String r7 = ", outMimeType: "
            java.lang.StringBuilder r0 = j0.f.k(r0, r1, r5, r6, r7)     // Catch: java.lang.Throwable -> L5e
            r0.append(r2)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r1 = ", inBitmap: "
            r0.append(r1)     // Catch: java.lang.Throwable -> L5e
            android.graphics.Bitmap r1 = r9.inBitmap     // Catch: java.lang.Throwable -> L5e
            java.lang.String r1 = d(r1)     // Catch: java.lang.Throwable -> L5e
            r0.append(r1)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L5e
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r0 = "Downsampler"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L5e
            android.graphics.Bitmap r0 = r9.inBitmap     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L5d
            r11.d(r0)     // Catch: java.io.IOException -> L5c java.lang.Throwable -> L5e
            r0 = 0
            r9.inBitmap = r0     // Catch: java.io.IOException -> L5c java.lang.Throwable -> L5e
            android.graphics.Bitmap r8 = c(r8, r9, r10, r11)     // Catch: java.io.IOException -> L5c java.lang.Throwable -> L5e
            java.util.concurrent.locks.Lock r9 = L6.z.f9794b
            r9.unlock()
            return r8
        L5c:
            throw r4     // Catch: java.lang.Throwable -> L5e
        L5d:
            throw r4     // Catch: java.lang.Throwable -> L5e
        L5e:
            r8 = move-exception
            java.util.concurrent.locks.Lock r9 = L6.z.f9794b
            r9.unlock()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: L6.o.c(L6.v, android.graphics.BitmapFactory$Options, L6.n, F6.a):android.graphics.Bitmap");
    }

    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + Param.f34045X + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static void e(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final C0577c a(v vVar, int i10, int i11, C6.i iVar, n nVar) {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.f9772c.o(65536, byte[].class);
        synchronized (o.class) {
            arrayDeque = f9769k;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                e(options);
            }
        }
        options.inTempStorage = bArr;
        C6.a aVar = (C6.a) iVar.c(f9764f);
        C6.j jVar = (C6.j) iVar.c(f9765g);
        m mVar = (m) iVar.c(m.f9761g);
        boolean booleanValue = ((Boolean) iVar.c(f9766h)).booleanValue();
        C6.h hVar = f9767i;
        try {
            C0577c d7 = C0577c.d(this.f9770a, b(vVar, options, mVar, aVar, jVar, iVar.c(hVar) != null && ((Boolean) iVar.c(hVar)).booleanValue(), i10, i11, booleanValue, nVar));
            e(options);
            synchronized (arrayDeque) {
                arrayDeque.offer(options);
            }
            this.f9772c.s(bArr);
            return d7;
        } catch (Throwable th2) {
            e(options);
            ArrayDeque arrayDeque2 = f9769k;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options);
                this.f9772c.s(bArr);
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x038c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap b(L6.v r29, android.graphics.BitmapFactory.Options r30, L6.m r31, C6.a r32, C6.j r33, boolean r34, int r35, int r36, boolean r37, L6.n r38) {
        /*
            Method dump skipped, instructions count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L6.o.b(L6.v, android.graphics.BitmapFactory$Options, L6.m, C6.a, C6.j, boolean, int, int, boolean, L6.n):android.graphics.Bitmap");
    }
}
