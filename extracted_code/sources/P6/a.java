package P6;

import C6.k;
import L6.E;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a implements k {

    /* renamed from: f, reason: collision with root package name */
    public static final E f12352f = new E(12);

    /* renamed from: g, reason: collision with root package name */
    public static final G6.c f12353g = new G6.c(1);

    /* renamed from: a, reason: collision with root package name */
    public final Context f12354a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f12355b;

    /* renamed from: e, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f12358e;

    /* renamed from: d, reason: collision with root package name */
    public final E f12357d = f12352f;

    /* renamed from: c, reason: collision with root package name */
    public final G6.c f12356c = f12353g;

    public a(Context context, ArrayList arrayList, F6.a aVar, F6.f fVar) {
        this.f12354a = context.getApplicationContext();
        this.f12355b = arrayList;
        this.f12358e = new io.sentry.internal.debugmeta.b(17, aVar, fVar);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:30:0x0059
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // C6.k
    public final E6.E a(java.lang.Object r8, int r9, int r10, C6.i r11) {
        /*
            r7 = this;
            r2 = r8
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            G6.c r8 = r7.f12356c
            monitor-enter(r8)
            java.util.ArrayDeque r0 = r8.f5559a     // Catch: java.lang.Throwable -> L54
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L54
            B6.c r0 = (B6.c) r0     // Catch: java.lang.Throwable -> L54
            if (r0 != 0) goto L15
            B6.c r0 = new B6.c     // Catch: java.lang.Throwable -> L17
            r0.<init>()     // Catch: java.lang.Throwable -> L17
        L15:
            r5 = r0
            goto L1b
        L17:
            r0 = move-exception
            r9 = r0
            r1 = r7
            goto L57
        L1b:
            r0 = 0
            r5.f1643b = r0     // Catch: java.lang.Throwable -> L54
            byte[] r0 = r5.f1642a     // Catch: java.lang.Throwable -> L54
            r1 = 0
            java.util.Arrays.fill(r0, r1)     // Catch: java.lang.Throwable -> L54
            B6.b r0 = new B6.b     // Catch: java.lang.Throwable -> L54
            r0.<init>()     // Catch: java.lang.Throwable -> L54
            r5.f1644c = r0     // Catch: java.lang.Throwable -> L54
            r5.f1645d = r1     // Catch: java.lang.Throwable -> L54
            java.nio.ByteBuffer r0 = r2.asReadOnlyBuffer()     // Catch: java.lang.Throwable -> L54
            r5.f1643b = r0     // Catch: java.lang.Throwable -> L54
            r0.position(r1)     // Catch: java.lang.Throwable -> L54
            java.nio.ByteBuffer r0 = r5.f1643b     // Catch: java.lang.Throwable -> L54
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.lang.Throwable -> L54
            r0.order(r1)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r8)
            r1 = r7
            r3 = r9
            r4 = r10
            r6 = r11
            N6.d r8 = r1.c(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4c
            G6.c r9 = r1.f12356c
            r9.b(r5)
            return r8
        L4c:
            r0 = move-exception
            r8 = r0
            G6.c r9 = r1.f12356c
            r9.b(r5)
            throw r8
        L54:
            r0 = move-exception
            r1 = r7
        L56:
            r9 = r0
        L57:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L59
            throw r9
        L59:
            r0 = move-exception
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: P6.a.a(java.lang.Object, int, int, C6.i):E6.E");
    }

    @Override // C6.k
    public final boolean b(Object obj, C6.i iVar) {
        return !((Boolean) iVar.c(i.f12396b)).booleanValue() && io.sentry.config.a.L(this.f12355b, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }

    public final N6.d c(ByteBuffer byteBuffer, int i10, int i11, B6.c cVar, C6.i iVar) {
        int i12 = Y6.i.f18676a;
        SystemClock.elapsedRealtimeNanos();
        try {
            B6.b b7 = cVar.b();
            if (b7.f1633c > 0 && b7.f1632b == 0) {
                Bitmap.Config config = iVar.c(i.f12395a) == C6.a.f2621b ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int min = Math.min(b7.f1637g / i11, b7.f1636f / i10);
                int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
                Log.isLoggable("BufferGifDecoder", 2);
                E e10 = this.f12357d;
                io.sentry.internal.debugmeta.b bVar = this.f12358e;
                e10.getClass();
                B6.d dVar = new B6.d(bVar, b7, byteBuffer, max);
                dVar.c(config);
                dVar.f1656k = (dVar.f1656k + 1) % dVar.f1657l.f1633c;
                Bitmap b8 = dVar.b();
                if (b8 == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        SystemClock.elapsedRealtimeNanos();
                        return null;
                    }
                    return null;
                }
                N6.d dVar2 = new N6.d(new c(new b(0, new h(com.bumptech.glide.b.a(this.f12354a), dVar, i10, i11, b8))), 1);
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    SystemClock.elapsedRealtimeNanos();
                }
                return dVar2;
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
        }
    }
}
