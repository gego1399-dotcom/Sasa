package I2;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: I2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0490h implements U {

    /* renamed from: s, reason: collision with root package name */
    public static final hd.l0 f7221s;

    /* renamed from: a, reason: collision with root package name */
    public final z2.P f7222a;

    /* renamed from: b, reason: collision with root package name */
    public final z2.O f7223b;

    /* renamed from: c, reason: collision with root package name */
    public final g3.e f7224c;

    /* renamed from: d, reason: collision with root package name */
    public final long f7225d;

    /* renamed from: e, reason: collision with root package name */
    public final long f7226e;

    /* renamed from: f, reason: collision with root package name */
    public final long f7227f;

    /* renamed from: g, reason: collision with root package name */
    public final long f7228g;

    /* renamed from: h, reason: collision with root package name */
    public final long f7229h;

    /* renamed from: i, reason: collision with root package name */
    public final long f7230i;

    /* renamed from: j, reason: collision with root package name */
    public final long f7231j;

    /* renamed from: k, reason: collision with root package name */
    public final long f7232k;

    /* renamed from: l, reason: collision with root package name */
    public final int f7233l;
    public final boolean m;
    public final long n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f7234o;

    /* renamed from: p, reason: collision with root package name */
    public final hd.N f7235p;

    /* renamed from: q, reason: collision with root package name */
    public final ConcurrentHashMap f7236q;

    /* renamed from: r, reason: collision with root package name */
    public long f7237r;

    static {
        hd.F f6 = hd.J.f46228b;
        Object[] objArr = {"file", RemoteMessageConst.Notification.CONTENT, "data", "android.resource", "rawresource", "asset"};
        P4.y.o(6, objArr);
        f7221s = hd.J.y(6, objArr);
    }

    public C0490h(g3.e eVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z5, int i18, boolean z6, Map map) {
        a(i14, "bufferForPlaybackMs", 0, "0");
        a(i15, "bufferForPlaybackForLocalPlaybackMs", 0, "0");
        a(i16, "bufferForPlaybackAfterRebufferMs", 0, "0");
        a(i17, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", 0, "0");
        a(i10, "minBufferMs", i14, "bufferForPlaybackMs");
        a(i11, "minBufferForLocalPlaybackMs", i15, "bufferForPlaybackForLocalPlaybackMs");
        a(i10, "minBufferMs", i16, "bufferForPlaybackAfterRebufferMs");
        a(i11, "minBufferForLocalPlaybackMs", i17, "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        a(i12, "maxBufferMs", i10, "minBufferMs");
        a(i13, "maxBufferForLocalPlaybackMs", i11, "minBufferForLocalPlaybackMs");
        a(i18, "backBufferDurationMs", 0, "0");
        this.f7222a = new z2.P();
        this.f7223b = new z2.O();
        this.f7224c = eVar;
        this.f7225d = C2.P.Q(i10);
        this.f7226e = C2.P.Q(i11);
        this.f7227f = C2.P.Q(i12);
        this.f7228g = C2.P.Q(i13);
        this.f7229h = C2.P.Q(i14);
        this.f7230i = C2.P.Q(i15);
        this.f7231j = C2.P.Q(i16);
        this.f7232k = C2.P.Q(i17);
        this.f7233l = -1;
        this.m = z5;
        this.n = C2.P.Q(i18);
        this.f7234o = z6;
        this.f7236q = new ConcurrentHashMap();
        this.f7235p = hd.N.b(map);
        this.f7237r = -1L;
    }

    public static void a(int i10, String str, int i11, String str2) {
        P4.y.m(i10 >= i11, "%s cannot be less than %s", str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(I2.T r15) {
        /*
            r14 = this;
            J2.i r0 = r15.f7100a
            long r1 = r15.f7103d
            java.util.concurrent.ConcurrentHashMap r3 = r14.f7236q
            java.lang.Object r3 = r3.get(r0)
            I2.g r3 = (I2.C0489g) r3
            r3.getClass()
            java.util.concurrent.ConcurrentHashMap r4 = r14.f7236q
            java.lang.Object r4 = r4.get(r0)
            I2.g r4 = (I2.C0489g) r4
            r4.getClass()
            monitor-enter(r4)
            int r5 = r4.f7215d     // Catch: java.lang.Throwable -> Lc6
            monitor-exit(r4)
            g3.e r4 = r14.f7224c
            int r4 = r4.f45140b
            int r5 = r5 * r4
            java.util.concurrent.ConcurrentHashMap r4 = r14.f7236q
            java.lang.Object r4 = r4.get(r0)
            I2.g r4 = (I2.C0489g) r4
            r4.getClass()
            int r4 = r4.f7214c
            r6 = 0
            r7 = 1
            if (r5 < r4) goto L36
            r4 = r7
            goto L37
        L36:
            r4 = r6
        L37:
            J2.i r5 = J2.i.f8196d
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L42
            r15 = r4 ^ 1
            return r15
        L42:
            z2.Q r0 = r15.f7101b
            c3.C r5 = r15.f7102c
            java.lang.Object r5 = r5.f23255a
            z2.O r8 = r14.f7223b
            z2.O r5 = r0.g(r5, r8)
            int r5 = r5.f58785c
            z2.P r8 = r14.f7222a
            r9 = 0
            z2.P r0 = r0.m(r5, r8, r9)
            z2.y r0 = r0.f58794c
            z2.v r0 = r0.f58972b
            if (r0 != 0) goto L5f
            goto L74
        L5f:
            android.net.Uri r0 = r0.f58964a
            java.lang.String r0 = r0.getScheme()
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            if (r5 != 0) goto L76
            hd.l0 r5 = I2.C0490h.f7221s
            boolean r0 = r5.contains(r0)
            if (r0 == 0) goto L74
            goto L76
        L74:
            r0 = r6
            goto L77
        L76:
            r0 = r7
        L77:
            if (r0 == 0) goto L7c
            long r8 = r14.f7226e
            goto L7e
        L7c:
            long r8 = r14.f7225d
        L7e:
            if (r0 == 0) goto L83
            long r10 = r14.f7228g
            goto L85
        L83:
            long r10 = r14.f7227f
        L85:
            float r15 = r15.f7104e
            r5 = 1065353216(0x3f800000, float:1.0)
            int r5 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1))
            if (r5 <= 0) goto L95
            long r8 = C2.P.C(r15, r8)
            long r8 = java.lang.Math.min(r8, r10)
        L95:
            r12 = 500000(0x7a120, double:2.47033E-318)
            long r8 = java.lang.Math.max(r8, r12)
            int r15 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r15 >= 0) goto Lbb
            if (r0 == 0) goto La5
            boolean r15 = r14.m
            goto La6
        La5:
            r15 = r6
        La6:
            if (r15 != 0) goto Laa
            if (r4 != 0) goto Lab
        Laa:
            r6 = r7
        Lab:
            r3.f7213b = r6
            if (r6 != 0) goto Lc3
            int r15 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r15 >= 0) goto Lc3
            java.lang.String r15 = "DefaultLoadControl"
            java.lang.String r0 = "Target buffer size reached with less than 500ms of buffered media data."
            C2.AbstractC0209b.g(r15, r0)
            goto Lc3
        Lbb:
            int r15 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r15 >= 0) goto Lc1
            if (r4 == 0) goto Lc3
        Lc1:
            r3.f7213b = r6
        Lc3:
            boolean r15 = r3.f7213b
            return r15
        Lc6:
            r15 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc6
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.C0490h.b(I2.T):boolean");
    }

    public final void c() {
        int i10 = 0;
        if (this.f7236q.isEmpty()) {
            g3.e eVar = this.f7224c;
            synchronized (eVar) {
                if (eVar.f45139a) {
                    eVar.a(0);
                }
            }
            return;
        }
        g3.e eVar2 = this.f7224c;
        Iterator it = this.f7236q.values().iterator();
        while (it.hasNext()) {
            i10 += ((C0489g) it.next()).f7214c;
        }
        eVar2.a(i10);
    }
}
