package Nl;

import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class r implements Closeable {

    /* renamed from: z, reason: collision with root package name */
    public static final D f10931z;

    /* renamed from: a, reason: collision with root package name */
    public final i f10932a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f10933b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final String f10934c;

    /* renamed from: d, reason: collision with root package name */
    public int f10935d;

    /* renamed from: e, reason: collision with root package name */
    public int f10936e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f10937f;

    /* renamed from: g, reason: collision with root package name */
    public final Jl.e f10938g;

    /* renamed from: h, reason: collision with root package name */
    public final Jl.c f10939h;

    /* renamed from: i, reason: collision with root package name */
    public final Jl.c f10940i;

    /* renamed from: j, reason: collision with root package name */
    public final Jl.c f10941j;

    /* renamed from: k, reason: collision with root package name */
    public final C f10942k;

    /* renamed from: l, reason: collision with root package name */
    public long f10943l;
    public long m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public long f10944o;

    /* renamed from: p, reason: collision with root package name */
    public final D f10945p;

    /* renamed from: q, reason: collision with root package name */
    public D f10946q;

    /* renamed from: r, reason: collision with root package name */
    public long f10947r;

    /* renamed from: s, reason: collision with root package name */
    public long f10948s;

    /* renamed from: t, reason: collision with root package name */
    public long f10949t;
    public long u;

    /* renamed from: v, reason: collision with root package name */
    public final Socket f10950v;

    /* renamed from: w, reason: collision with root package name */
    public final A f10951w;

    /* renamed from: x, reason: collision with root package name */
    public final m f10952x;

    /* renamed from: y, reason: collision with root package name */
    public final LinkedHashSet f10953y;

    static {
        D d7 = new D();
        d7.c(7, 65535);
        d7.c(5, 16384);
        f10931z = d7;
    }

    public r(vd.l lVar) {
        this.f10932a = (i) lVar.f56811f;
        String str = (String) lVar.f56806a;
        if (str == null) {
            Intrinsics.k("connectionName");
            throw null;
        }
        this.f10934c = str;
        this.f10936e = 3;
        Jl.e eVar = (Jl.e) lVar.f56807b;
        this.f10938g = eVar;
        this.f10939h = eVar.e();
        this.f10940i = eVar.e();
        this.f10941j = eVar.e();
        this.f10942k = C.f10865a;
        D d7 = new D();
        d7.c(7, 16777216);
        this.f10945p = d7;
        this.f10946q = f10931z;
        this.u = r0.a();
        Socket socket = (Socket) lVar.f56808c;
        if (socket == null) {
            Intrinsics.k("socket");
            throw null;
        }
        this.f10950v = socket;
        Vl.C c2 = (Vl.C) lVar.f56810e;
        if (c2 == null) {
            Intrinsics.k("sink");
            throw null;
        }
        this.f10951w = new A(c2);
        Vl.E e10 = (Vl.E) lVar.f56809d;
        if (e10 == null) {
            Intrinsics.k("source");
            throw null;
        }
        this.f10952x = new m(this, new v(e10));
        this.f10953y = new LinkedHashSet();
    }

    public final void a(EnumC0630b enumC0630b, EnumC0630b enumC0630b2, IOException iOException) {
        int i10;
        Object[] objArr;
        byte[] bArr = Hl.b.f6703a;
        try {
            e(enumC0630b);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f10933b.isEmpty()) {
                    objArr = null;
                } else {
                    objArr = this.f10933b.values().toArray(new z[0]);
                    this.f10933b.clear();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        z[] zVarArr = (z[]) objArr;
        if (zVarArr != null) {
            for (z zVar : zVarArr) {
                try {
                    zVar.c(enumC0630b2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f10951w.close();
        } catch (IOException unused3) {
        }
        try {
            this.f10950v.close();
        } catch (IOException unused4) {
        }
        this.f10939h.e();
        this.f10940i.e();
        this.f10941j.e();
    }

    public final void b(IOException iOException) {
        EnumC0630b enumC0630b = EnumC0630b.PROTOCOL_ERROR;
        a(enumC0630b, enumC0630b, iOException);
    }

    public final synchronized z c(int i10) {
        return (z) this.f10933b.get(Integer.valueOf(i10));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(EnumC0630b.NO_ERROR, EnumC0630b.CANCEL, null);
    }

    public final synchronized z d(int i10) {
        z zVar;
        zVar = (z) this.f10933b.remove(Integer.valueOf(i10));
        notifyAll();
        return zVar;
    }

    public final void e(EnumC0630b enumC0630b) {
        synchronized (this.f10951w) {
            synchronized (this) {
                if (this.f10937f) {
                    return;
                }
                this.f10937f = true;
                int i10 = this.f10935d;
                Unit unit = Unit.INSTANCE;
                this.f10951w.d(i10, enumC0630b, Hl.b.f6703a);
            }
        }
    }

    public final synchronized void f(long j10) {
        long j11 = this.f10947r + j10;
        this.f10947r = j11;
        long j12 = j11 - this.f10948s;
        if (j12 >= this.f10945p.a() / 2) {
            i(0, j12);
            this.f10948s += j12;
        }
    }

    public final void flush() {
        this.f10951w.flush();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.f10951w.f10859c);
        r6 = r2;
        r8.f10949t += r6;
        r4 = kotlin.Unit.INSTANCE;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(int r9, boolean r10, Vl.C1019j r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            Nl.A r12 = r8.f10951w
            r12.b(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L6a
            monitor-enter(r8)
        L12:
            long r4 = r8.f10949t     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            long r6 = r8.u     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L34
            java.util.LinkedHashMap r2 = r8.f10933b     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            if (r2 == 0) goto L2c
            r8.wait()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            goto L12
        L2a:
            r9 = move-exception
            goto L68
        L2c:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            throw r9     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
        L34:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2a
            Nl.A r4 = r8.f10951w     // Catch: java.lang.Throwable -> L2a
            int r4 = r4.f10859c     // Catch: java.lang.Throwable -> L2a
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2a
            long r4 = r8.f10949t     // Catch: java.lang.Throwable -> L2a
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = r4 + r6
            r8.f10949t = r4     // Catch: java.lang.Throwable -> L2a
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            long r12 = r12 - r6
            Nl.A r4 = r8.f10951w
            if (r10 == 0) goto L56
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L56
            r5 = 1
            goto L57
        L56:
            r5 = r3
        L57:
            r4.b(r5, r9, r11, r2)
            goto Ld
        L5b:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            r9.interrupt()     // Catch: java.lang.Throwable -> L2a
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2a
            r9.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L68:
            monitor-exit(r8)
            throw r9
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Nl.r.g(int, boolean, Vl.j, long):void");
    }

    public final void h(int i10, EnumC0630b enumC0630b) {
        this.f10939h.c(new p(this.f10934c + '[' + i10 + "] writeSynReset", this, i10, enumC0630b), 0L);
    }

    public final void i(int i10, long j10) {
        this.f10939h.c(new q(this.f10934c + '[' + i10 + "] windowUpdate", this, i10, j10), 0L);
    }
}
