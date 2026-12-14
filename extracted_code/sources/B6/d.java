package B6;

import F6.f;
import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public int[] f1646a;

    /* renamed from: c, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f1648c;

    /* renamed from: d, reason: collision with root package name */
    public ByteBuffer f1649d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f1650e;

    /* renamed from: f, reason: collision with root package name */
    public short[] f1651f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f1652g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f1653h;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f1654i;

    /* renamed from: j, reason: collision with root package name */
    public final int[] f1655j;

    /* renamed from: k, reason: collision with root package name */
    public int f1656k;

    /* renamed from: l, reason: collision with root package name */
    public b f1657l;
    public Bitmap m;
    public final boolean n;

    /* renamed from: o, reason: collision with root package name */
    public int f1658o;

    /* renamed from: p, reason: collision with root package name */
    public final int f1659p;

    /* renamed from: q, reason: collision with root package name */
    public final int f1660q;

    /* renamed from: r, reason: collision with root package name */
    public final int f1661r;

    /* renamed from: s, reason: collision with root package name */
    public Boolean f1662s;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f1647b = new int[256];

    /* renamed from: t, reason: collision with root package name */
    public Bitmap.Config f1663t = Bitmap.Config.ARGB_8888;

    public d(io.sentry.internal.debugmeta.b bVar, b bVar2, ByteBuffer byteBuffer, int i10) {
        this.f1648c = bVar;
        this.f1657l = new b();
        synchronized (this) {
            try {
                if (i10 <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
                }
                int highestOneBit = Integer.highestOneBit(i10);
                this.f1658o = 0;
                this.f1657l = bVar2;
                this.f1656k = -1;
                ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f1649d = asReadOnlyBuffer;
                asReadOnlyBuffer.position(0);
                this.f1649d.order(ByteOrder.LITTLE_ENDIAN);
                this.n = false;
                Iterator it = bVar2.f1635e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((a) it.next()).f1626g == 3) {
                        this.n = true;
                        break;
                    }
                }
                this.f1659p = highestOneBit;
                int i11 = bVar2.f1636f;
                this.f1661r = i11 / highestOneBit;
                int i12 = bVar2.f1637g;
                this.f1660q = i12 / highestOneBit;
                int i13 = i11 * i12;
                f fVar = (f) this.f1648c.f49153c;
                this.f1654i = fVar == null ? new byte[i13] : (byte[]) fVar.o(i13, byte[].class);
                io.sentry.internal.debugmeta.b bVar3 = this.f1648c;
                int i14 = this.f1661r * this.f1660q;
                f fVar2 = (f) bVar3.f49153c;
                this.f1655j = fVar2 == null ? new int[i14] : (int[]) fVar2.o(i14, int[].class);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Bitmap a() {
        Boolean bool = this.f1662s;
        Bitmap c2 = ((F6.a) this.f1648c.f49152b).c(this.f1661r, this.f1660q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f1663t);
        c2.setHasAlpha(true);
        return c2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x001f, B:13:0x0029, B:15:0x0030, B:17:0x003a, B:18:0x0045, B:19:0x003d, B:20:0x0047, B:22:0x0058, B:23:0x0064, B:26:0x006d, B:28:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0090, B:38:0x0094, B:39:0x0098, B:42:0x0069, B:44:0x009e, B:47:0x0011, B:49:0x0019, B:50:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x001f, B:13:0x0029, B:15:0x0030, B:17:0x003a, B:18:0x0045, B:19:0x003d, B:20:0x0047, B:22:0x0058, B:23:0x0064, B:26:0x006d, B:28:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0090, B:38:0x0094, B:39:0x0098, B:42:0x0069, B:44:0x009e, B:47:0x0011, B:49:0x0019, B:50:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071 A[Catch: all -> 0x000e, TRY_LEAVE, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x001f, B:13:0x0029, B:15:0x0030, B:17:0x003a, B:18:0x0045, B:19:0x003d, B:20:0x0047, B:22:0x0058, B:23:0x0064, B:26:0x006d, B:28:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0090, B:38:0x0094, B:39:0x0098, B:42:0x0069, B:44:0x009e, B:47:0x0011, B:49:0x0019, B:50:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a A[Catch: all -> 0x000e, TRY_ENTER, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x001f, B:13:0x0029, B:15:0x0030, B:17:0x003a, B:18:0x0045, B:19:0x003d, B:20:0x0047, B:22:0x0058, B:23:0x0064, B:26:0x006d, B:28:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0090, B:38:0x0094, B:39:0x0098, B:42:0x0069, B:44:0x009e, B:47:0x0011, B:49:0x0019, B:50:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0069 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x001f, B:13:0x0029, B:15:0x0030, B:17:0x003a, B:18:0x0045, B:19:0x003d, B:20:0x0047, B:22:0x0058, B:23:0x0064, B:26:0x006d, B:28:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0090, B:38:0x0094, B:39:0x0098, B:42:0x0069, B:44:0x009e, B:47:0x0011, B:49:0x0019, B:50:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized android.graphics.Bitmap b() {
        /*
            r8 = this;
            monitor-enter(r8)
            B6.b r0 = r8.f1657l     // Catch: java.lang.Throwable -> Le
            int r0 = r0.f1633c     // Catch: java.lang.Throwable -> Le
            r1 = 3
            r2 = 1
            if (r0 <= 0) goto L11
            int r0 = r8.f1656k     // Catch: java.lang.Throwable -> Le
            if (r0 >= 0) goto L1f
            goto L11
        Le:
            r0 = move-exception
            goto La5
        L11:
            java.lang.String r0 = "d"
            boolean r0 = android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L1d
            B6.b r0 = r8.f1657l     // Catch: java.lang.Throwable -> Le
            int r0 = r0.f1633c     // Catch: java.lang.Throwable -> Le
        L1d:
            r8.f1658o = r2     // Catch: java.lang.Throwable -> Le
        L1f:
            int r0 = r8.f1658o     // Catch: java.lang.Throwable -> Le
            r3 = 0
            if (r0 == r2) goto L9e
            r4 = 2
            if (r0 != r4) goto L29
            goto L9e
        L29:
            r0 = 0
            r8.f1658o = r0     // Catch: java.lang.Throwable -> Le
            byte[] r5 = r8.f1650e     // Catch: java.lang.Throwable -> Le
            if (r5 != 0) goto L47
            io.sentry.internal.debugmeta.b r5 = r8.f1648c     // Catch: java.lang.Throwable -> Le
            java.lang.Object r5 = r5.f49153c     // Catch: java.lang.Throwable -> Le
            F6.f r5 = (F6.f) r5     // Catch: java.lang.Throwable -> Le
            r6 = 255(0xff, float:3.57E-43)
            if (r5 != 0) goto L3d
            byte[] r5 = new byte[r6]     // Catch: java.lang.Throwable -> Le
            goto L45
        L3d:
            java.lang.Class<byte[]> r7 = byte[].class
            java.lang.Object r5 = r5.o(r6, r7)     // Catch: java.lang.Throwable -> Le
            byte[] r5 = (byte[]) r5     // Catch: java.lang.Throwable -> Le
        L45:
            r8.f1650e = r5     // Catch: java.lang.Throwable -> Le
        L47:
            B6.b r5 = r8.f1657l     // Catch: java.lang.Throwable -> Le
            java.util.ArrayList r5 = r5.f1635e     // Catch: java.lang.Throwable -> Le
            int r6 = r8.f1656k     // Catch: java.lang.Throwable -> Le
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Throwable -> Le
            B6.a r5 = (B6.a) r5     // Catch: java.lang.Throwable -> Le
            int r6 = r8.f1656k     // Catch: java.lang.Throwable -> Le
            int r6 = r6 - r2
            if (r6 < 0) goto L63
            B6.b r7 = r8.f1657l     // Catch: java.lang.Throwable -> Le
            java.util.ArrayList r7 = r7.f1635e     // Catch: java.lang.Throwable -> Le
            java.lang.Object r6 = r7.get(r6)     // Catch: java.lang.Throwable -> Le
            B6.a r6 = (B6.a) r6     // Catch: java.lang.Throwable -> Le
            goto L64
        L63:
            r6 = r3
        L64:
            int[] r7 = r5.f1630k     // Catch: java.lang.Throwable -> Le
            if (r7 == 0) goto L69
            goto L6d
        L69:
            B6.b r7 = r8.f1657l     // Catch: java.lang.Throwable -> Le
            int[] r7 = r7.f1631a     // Catch: java.lang.Throwable -> Le
        L6d:
            r8.f1646a = r7     // Catch: java.lang.Throwable -> Le
            if (r7 != 0) goto L7a
            java.lang.String r0 = "d"
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> Le
            r8.f1658o = r2     // Catch: java.lang.Throwable -> Le
            monitor-exit(r8)
            return r3
        L7a:
            boolean r1 = r5.f1625f     // Catch: java.lang.Throwable -> Le
            if (r1 == 0) goto L98
            int[] r1 = r8.f1647b     // Catch: java.lang.Throwable -> Le
            int r2 = r7.length     // Catch: java.lang.Throwable -> Le
            java.lang.System.arraycopy(r7, r0, r1, r0, r2)     // Catch: java.lang.Throwable -> Le
            int[] r1 = r8.f1647b     // Catch: java.lang.Throwable -> Le
            r8.f1646a = r1     // Catch: java.lang.Throwable -> Le
            int r2 = r5.f1627h     // Catch: java.lang.Throwable -> Le
            r1[r2] = r0     // Catch: java.lang.Throwable -> Le
            int r0 = r5.f1626g     // Catch: java.lang.Throwable -> Le
            if (r0 != r4) goto L98
            int r0 = r8.f1656k     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L98
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Le
            r8.f1662s = r0     // Catch: java.lang.Throwable -> Le
        L98:
            android.graphics.Bitmap r0 = r8.d(r5, r6)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r8)
            return r0
        L9e:
            java.lang.String r0 = "d"
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r8)
            return r3
        La5:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Le
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B6.d.b():android.graphics.Bitmap");
    }

    public final void c(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f1663t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
    
        if (r5.f1640j == r36.f1627h) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap d(B6.a r36, B6.a r37) {
        /*
            Method dump skipped, instructions count: 1042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B6.d.d(B6.a, B6.a):android.graphics.Bitmap");
    }
}
