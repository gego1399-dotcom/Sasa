package G2;

import C2.P;
import F2.A;
import F2.E;
import F2.F;
import F2.InterfaceC0375h;
import P4.y;
import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class f implements InterfaceC0375h {

    /* renamed from: a, reason: collision with root package name */
    public final b f5477a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0375h f5478b;

    /* renamed from: c, reason: collision with root package name */
    public final E f5479c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0375h f5480d;

    /* renamed from: e, reason: collision with root package name */
    public final i f5481e = i.f5499a;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5482f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f5483g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f5484h;

    /* renamed from: i, reason: collision with root package name */
    public Uri f5485i;

    /* renamed from: j, reason: collision with root package name */
    public F2.l f5486j;

    /* renamed from: k, reason: collision with root package name */
    public F2.l f5487k;

    /* renamed from: l, reason: collision with root package name */
    public InterfaceC0375h f5488l;
    public long m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public long f5489o;

    /* renamed from: p, reason: collision with root package name */
    public x f5490p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5491q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f5492r;

    /* renamed from: s, reason: collision with root package name */
    public long f5493s;

    public f(b bVar, InterfaceC0375h interfaceC0375h, InterfaceC0375h interfaceC0375h2, d dVar, int i10) {
        this.f5477a = bVar;
        this.f5478b = interfaceC0375h2;
        this.f5482f = (i10 & 1) != 0;
        this.f5483g = false;
        this.f5484h = false;
        if (interfaceC0375h != null) {
            this.f5480d = interfaceC0375h;
            this.f5479c = dVar != null ? new E(interfaceC0375h, dVar) : null;
        } else {
            this.f5480d = A.f4784a;
            this.f5479c = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        b bVar = this.f5477a;
        InterfaceC0375h interfaceC0375h = this.f5488l;
        if (interfaceC0375h == null) {
            return;
        }
        try {
            interfaceC0375h.close();
        } finally {
            this.f5487k = null;
            this.f5488l = null;
            x xVar = this.f5490p;
            if (xVar != null) {
                ((w) bVar).l(xVar);
                this.f5490p = null;
            }
        }
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
        this.f5486j = null;
        this.f5485i = null;
        this.n = 0L;
        try {
            a();
        } catch (Throwable th2) {
            if (this.f5488l == this.f5478b || (th2 instanceof a)) {
                this.f5491q = true;
            }
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067 A[Catch: all -> 0x006b, TryCatch #0 {all -> 0x006b, blocks: (B:3:0x0007, B:5:0x0033, B:10:0x0046, B:12:0x0051, B:16:0x0061, B:18:0x0067, B:21:0x0092, B:24:0x009e, B:25:0x009a, B:26:0x00a0, B:33:0x00b0, B:35:0x00aa, B:36:0x006d, B:38:0x007e, B:41:0x0086, B:42:0x008d, B:43:0x0056, B:48:0x003f), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0092 A[Catch: all -> 0x006b, TryCatch #0 {all -> 0x006b, blocks: (B:3:0x0007, B:5:0x0033, B:10:0x0046, B:12:0x0051, B:16:0x0061, B:18:0x0067, B:21:0x0092, B:24:0x009e, B:25:0x009a, B:26:0x00a0, B:33:0x00b0, B:35:0x00aa, B:36:0x006d, B:38:0x007e, B:41:0x0086, B:42:0x008d, B:43:0x0056, B:48:0x003f), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0 A[Catch: all -> 0x006b, TRY_LEAVE, TryCatch #0 {all -> 0x006b, blocks: (B:3:0x0007, B:5:0x0033, B:10:0x0046, B:12:0x0051, B:16:0x0061, B:18:0x0067, B:21:0x0092, B:24:0x009e, B:25:0x009a, B:26:0x00a0, B:33:0x00b0, B:35:0x00aa, B:36:0x006d, B:38:0x007e, B:41:0x0086, B:42:0x008d, B:43:0x0056, B:48:0x003f), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d A[Catch: all -> 0x006b, TryCatch #0 {all -> 0x006b, blocks: (B:3:0x0007, B:5:0x0033, B:10:0x0046, B:12:0x0051, B:16:0x0061, B:18:0x0067, B:21:0x0092, B:24:0x009e, B:25:0x009a, B:26:0x00a0, B:33:0x00b0, B:35:0x00aa, B:36:0x006d, B:38:0x007e, B:41:0x0086, B:42:0x008d, B:43:0x0056, B:48:0x003f), top: B:2:0x0007 }] */
    @Override // F2.InterfaceC0375h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long d(F2.l r18) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            G2.b r2 = r1.f5477a
            r3 = 1
            G2.i r4 = r1.f5481e     // Catch: java.lang.Throwable -> L6b
            java.lang.String r4 = r4.a(r0)     // Catch: java.lang.Throwable -> L6b
            long r5 = r0.f4847f     // Catch: java.lang.Throwable -> L6b
            long r7 = r0.f4848g     // Catch: java.lang.Throwable -> L6b
            F2.k r0 = r0.a()     // Catch: java.lang.Throwable -> L6b
            r0.f4839h = r4     // Catch: java.lang.Throwable -> L6b
            F2.l r0 = r0.a()     // Catch: java.lang.Throwable -> L6b
            r1.f5486j = r0     // Catch: java.lang.Throwable -> L6b
            android.net.Uri r9 = r0.f4842a     // Catch: java.lang.Throwable -> L6b
            r10 = r2
            G2.w r10 = (G2.w) r10     // Catch: java.lang.Throwable -> L6b
            G2.r r10 = r10.j(r4)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r11 = "exo_redir"
            java.util.Map r10 = r10.f5530b     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r10 = r10.get(r11)     // Catch: java.lang.Throwable -> L6b
            byte[] r10 = (byte[]) r10     // Catch: java.lang.Throwable -> L6b
            r11 = 0
            if (r10 == 0) goto L3b
            java.lang.String r12 = new java.lang.String     // Catch: java.lang.Throwable -> L6b
            java.nio.charset.Charset r13 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L6b
            r12.<init>(r10, r13)     // Catch: java.lang.Throwable -> L6b
            goto L3c
        L3b:
            r12 = r11
        L3c:
            if (r12 != 0) goto L3f
            goto L43
        L3f:
            android.net.Uri r11 = android.net.Uri.parse(r12)     // Catch: java.lang.Throwable -> L6b
        L43:
            if (r11 == 0) goto L46
            r9 = r11
        L46:
            r1.f5485i = r9     // Catch: java.lang.Throwable -> L6b
            r1.n = r5     // Catch: java.lang.Throwable -> L6b
            boolean r9 = r1.f5483g     // Catch: java.lang.Throwable -> L6b
            r10 = 0
            r11 = -1
            if (r9 == 0) goto L56
            boolean r9 = r1.f5491q     // Catch: java.lang.Throwable -> L6b
            if (r9 == 0) goto L56
            goto L5e
        L56:
            boolean r9 = r1.f5484h     // Catch: java.lang.Throwable -> L6b
            if (r9 == 0) goto L60
            int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r9 != 0) goto L60
        L5e:
            r9 = r3
            goto L61
        L60:
            r9 = r10
        L61:
            r1.f5492r = r9     // Catch: java.lang.Throwable -> L6b
            r13 = 0
            if (r9 == 0) goto L6d
            r1.f5489o = r11     // Catch: java.lang.Throwable -> L6b
            r15 = r11
            goto L8e
        L6b:
            r0 = move-exception
            goto Lb3
        L6d:
            G2.w r2 = (G2.w) r2     // Catch: java.lang.Throwable -> L6b
            G2.r r2 = r2.j(r4)     // Catch: java.lang.Throwable -> L6b
            r15 = r11
            long r11 = G2.q.a(r2)     // Catch: java.lang.Throwable -> L6b
            r1.f5489o = r11     // Catch: java.lang.Throwable -> L6b
            int r2 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r2 == 0) goto L8e
            long r11 = r11 - r5
            r1.f5489o = r11     // Catch: java.lang.Throwable -> L6b
            int r2 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r2 < 0) goto L86
            goto L8e
        L86:
            F2.i r0 = new F2.i     // Catch: java.lang.Throwable -> L6b
            r2 = 2008(0x7d8, float:2.814E-42)
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L6b
            throw r0     // Catch: java.lang.Throwable -> L6b
        L8e:
            int r2 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r2 == 0) goto La0
            long r4 = r1.f5489o     // Catch: java.lang.Throwable -> L6b
            int r6 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            if (r6 != 0) goto L9a
            r4 = r7
            goto L9e
        L9a:
            long r4 = java.lang.Math.min(r4, r7)     // Catch: java.lang.Throwable -> L6b
        L9e:
            r1.f5489o = r4     // Catch: java.lang.Throwable -> L6b
        La0:
            long r4 = r1.f5489o     // Catch: java.lang.Throwable -> L6b
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 > 0) goto Laa
            int r4 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            if (r4 != 0) goto Lad
        Laa:
            r1.e(r0, r10)     // Catch: java.lang.Throwable -> L6b
        Lad:
            if (r2 == 0) goto Lb0
            return r7
        Lb0:
            long r2 = r1.f5489o     // Catch: java.lang.Throwable -> L6b
            return r2
        Lb3:
            F2.h r2 = r1.f5488l
            F2.h r4 = r1.f5478b
            if (r2 == r4) goto Lbd
            boolean r2 = r0 instanceof G2.a
            if (r2 == 0) goto Lbf
        Lbd:
            r1.f5491q = r3
        Lbf:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: G2.f.d(F2.l):long");
    }

    public final void e(F2.l lVar, boolean z5) {
        x p10;
        F2.l a2;
        InterfaceC0375h interfaceC0375h;
        String str = lVar.f4849h;
        String str2 = P.f2293a;
        if (this.f5492r) {
            p10 = null;
        } else if (this.f5482f) {
            try {
                b bVar = this.f5477a;
                long j10 = this.n;
                long j11 = this.f5489o;
                w wVar = (w) bVar;
                synchronized (wVar) {
                    wVar.d();
                    while (true) {
                        p10 = wVar.p(str, j10, j11);
                        if (p10 != null) {
                            break;
                        } else {
                            wVar.wait();
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            p10 = ((w) this.f5477a).p(str, this.n, this.f5489o);
        }
        if (p10 == null) {
            interfaceC0375h = this.f5480d;
            F2.k a10 = lVar.a();
            a10.f4837f = this.n;
            a10.f4838g = this.f5489o;
            a2 = a10.a();
        } else if (p10.f5503d) {
            Uri fromFile = Uri.fromFile(p10.f5504e);
            long j12 = p10.f5501b;
            long j13 = this.n - j12;
            long j14 = p10.f5502c - j13;
            long j15 = this.f5489o;
            if (j15 != -1) {
                j14 = Math.min(j14, j15);
            }
            F2.k a11 = lVar.a();
            a11.f4832a = fromFile;
            a11.f4833b = j12;
            a11.f4837f = j13;
            a11.f4838g = j14;
            a2 = a11.a();
            interfaceC0375h = this.f5478b;
        } else {
            long j16 = p10.f5502c;
            if (j16 == -1) {
                j16 = this.f5489o;
            } else {
                long j17 = this.f5489o;
                if (j17 != -1) {
                    j16 = Math.min(j16, j17);
                }
            }
            F2.k a12 = lVar.a();
            a12.f4837f = this.n;
            a12.f4838g = j16;
            a2 = a12.a();
            interfaceC0375h = this.f5479c;
            if (interfaceC0375h == null) {
                interfaceC0375h = this.f5480d;
                ((w) this.f5477a).l(p10);
                p10 = null;
            }
        }
        this.f5493s = (this.f5492r || interfaceC0375h != this.f5480d) ? Long.MAX_VALUE : this.n + 102400;
        if (z5) {
            y.x(this.f5488l == this.f5480d);
            if (interfaceC0375h == this.f5480d) {
                return;
            }
            try {
                a();
            } catch (Throwable th2) {
                if (!p10.f5503d) {
                    ((w) this.f5477a).l(p10);
                }
                throw th2;
            }
        }
        if (p10 != null && !p10.f5503d) {
            this.f5490p = p10;
        }
        this.f5488l = interfaceC0375h;
        this.f5487k = a2;
        this.m = 0L;
        long d7 = interfaceC0375h.d(a2);
        h hVar = new h();
        if (a2.f4848g == -1 && d7 != -1) {
            this.f5489o = d7;
            hVar.a(Long.valueOf(this.n + d7), "exo_len");
        }
        if (!(this.f5488l == this.f5478b)) {
            Uri uri = interfaceC0375h.getUri();
            this.f5485i = uri;
            Uri uri2 = lVar.f4842a.equals(uri) ? null : this.f5485i;
            if (uri2 == null) {
                ((ArrayList) hVar.f5498b).add("exo_redir");
                ((HashMap) hVar.f5497a).remove("exo_redir");
            } else {
                hVar.a(uri2.toString(), "exo_redir");
            }
        }
        if (this.f5488l == this.f5479c) {
            ((w) this.f5477a).c(str, hVar);
        }
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        return this.f5485i;
    }

    @Override // F2.InterfaceC0375h
    public final Map n() {
        return !(this.f5488l == this.f5478b) ? this.f5480d.n() : Collections.EMPTY_MAP;
    }

    @Override // F2.InterfaceC0375h
    public final void o(F f6) {
        f6.getClass();
        this.f5478b.o(f6);
        this.f5480d.o(f6);
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        int i12;
        long j10;
        InterfaceC0375h interfaceC0375h = this.f5478b;
        if (i11 == 0) {
            return 0;
        }
        if (this.f5489o == 0) {
            return -1;
        }
        F2.l lVar = this.f5486j;
        lVar.getClass();
        F2.l lVar2 = this.f5487k;
        lVar2.getClass();
        try {
            if (this.n >= this.f5493s) {
                e(lVar, true);
            }
            InterfaceC0375h interfaceC0375h2 = this.f5488l;
            interfaceC0375h2.getClass();
            int read = interfaceC0375h2.read(bArr, i10, i11);
            if (read != -1) {
                long j11 = read;
                this.n += j11;
                this.m += j11;
                long j12 = this.f5489o;
                if (j12 == -1) {
                    return read;
                }
                this.f5489o = j12 - j11;
                return read;
            }
            InterfaceC0375h interfaceC0375h3 = this.f5488l;
            if (!(interfaceC0375h3 == interfaceC0375h)) {
                j10 = -1;
                long j13 = lVar2.f4848g;
                if (j13 != -1) {
                    i12 = read;
                    if (this.m < j13) {
                    }
                } else {
                    i12 = read;
                }
                String str = lVar.f4849h;
                String str2 = P.f2293a;
                this.f5489o = 0L;
                if (!(interfaceC0375h3 == this.f5479c)) {
                    return i12;
                }
                h hVar = new h();
                hVar.a(Long.valueOf(this.n), "exo_len");
                ((w) this.f5477a).c(str, hVar);
                return i12;
            }
            i12 = read;
            j10 = -1;
            long j14 = this.f5489o;
            if (j14 <= 0 && j14 != j10) {
                return i12;
            }
            a();
            e(lVar, false);
            return read(bArr, i10, i11);
        } catch (Throwable th2) {
            if (this.f5488l == interfaceC0375h || (th2 instanceof a)) {
                this.f5491q = true;
            }
            throw th2;
        }
    }
}
