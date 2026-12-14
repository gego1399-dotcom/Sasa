package Nl;

import java.io.IOException;
import java.util.ArrayDeque;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final int f10982a;

    /* renamed from: b, reason: collision with root package name */
    public final r f10983b;

    /* renamed from: c, reason: collision with root package name */
    public long f10984c;

    /* renamed from: d, reason: collision with root package name */
    public long f10985d;

    /* renamed from: e, reason: collision with root package name */
    public long f10986e;

    /* renamed from: f, reason: collision with root package name */
    public long f10987f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayDeque f10988g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f10989h;

    /* renamed from: i, reason: collision with root package name */
    public final x f10990i;

    /* renamed from: j, reason: collision with root package name */
    public final w f10991j;

    /* renamed from: k, reason: collision with root package name */
    public final y f10992k;

    /* renamed from: l, reason: collision with root package name */
    public final y f10993l;
    public EnumC0630b m;
    public IOException n;

    public z(int i10, r connection, boolean z5, boolean z6, Gl.r rVar) {
        Intrinsics.d(connection, "connection");
        this.f10982a = i10;
        this.f10983b = connection;
        this.f10987f = connection.f10946q.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f10988g = arrayDeque;
        this.f10990i = new x(this, connection.f10945p.a(), z6);
        this.f10991j = new w(this, z5);
        this.f10992k = new y(this);
        this.f10993l = new y(this);
        if (rVar == null) {
            if (!g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (g()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(rVar);
        }
    }

    public final void a() {
        boolean z5;
        boolean h6;
        byte[] bArr = Hl.b.f6703a;
        synchronized (this) {
            try {
                x xVar = this.f10990i;
                if (!xVar.f10977b && xVar.f10980e) {
                    w wVar = this.f10991j;
                    if (!wVar.f10972a) {
                        if (wVar.f10974c) {
                        }
                    }
                    z5 = true;
                    h6 = h();
                    Unit unit = Unit.INSTANCE;
                }
                z5 = false;
                h6 = h();
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z5) {
            c(EnumC0630b.CANCEL, null);
        } else {
            if (h6) {
                return;
            }
            this.f10983b.d(this.f10982a);
        }
    }

    public final void b() {
        w wVar = this.f10991j;
        if (wVar.f10974c) {
            throw new IOException("stream closed");
        }
        if (wVar.f10972a) {
            throw new IOException("stream finished");
        }
        if (this.m != null) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            EnumC0630b enumC0630b = this.m;
            Intrinsics.checkNotNull(enumC0630b);
            throw new E(enumC0630b);
        }
    }

    public final void c(EnumC0630b enumC0630b, IOException iOException) {
        if (d(enumC0630b, iOException)) {
            this.f10983b.f10951w.g(this.f10982a, enumC0630b);
        }
    }

    public final boolean d(EnumC0630b enumC0630b, IOException iOException) {
        byte[] bArr = Hl.b.f6703a;
        synchronized (this) {
            if (this.m != null) {
                return false;
            }
            this.m = enumC0630b;
            this.n = iOException;
            notifyAll();
            if (this.f10990i.f10977b && this.f10991j.f10972a) {
                return false;
            }
            Unit unit = Unit.INSTANCE;
            this.f10983b.d(this.f10982a);
            return true;
        }
    }

    public final void e(EnumC0630b enumC0630b) {
        if (d(enumC0630b, null)) {
            this.f10983b.h(this.f10982a, enumC0630b);
        }
    }

    public final w f() {
        synchronized (this) {
            try {
                if (!this.f10989h && !g()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this.f10991j;
    }

    public final boolean g() {
        boolean z5 = (this.f10982a & 1) == 1;
        this.f10983b.getClass();
        return true == z5;
    }

    public final synchronized boolean h() {
        try {
            if (this.m != null) {
                return false;
            }
            x xVar = this.f10990i;
            if (!xVar.f10977b) {
                if (xVar.f10980e) {
                }
                return true;
            }
            w wVar = this.f10991j;
            if (wVar.f10972a || wVar.f10974c) {
                if (this.f10989h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:4:0x0008, B:8:0x0010, B:10:0x0021, B:11:0x0025, B:19:0x0018), top: B:3:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(Gl.r r3, boolean r4) {
        /*
            r2 = this;
            java.lang.String r0 = "headers"
            kotlin.jvm.internal.Intrinsics.d(r3, r0)
            byte[] r0 = Hl.b.f6703a
            monitor-enter(r2)
            boolean r0 = r2.f10989h     // Catch: java.lang.Throwable -> L16
            r1 = 1
            if (r0 == 0) goto L18
            if (r4 != 0) goto L10
            goto L18
        L10:
            Nl.x r3 = r2.f10990i     // Catch: java.lang.Throwable -> L16
            r3.getClass()     // Catch: java.lang.Throwable -> L16
            goto L1f
        L16:
            r3 = move-exception
            goto L39
        L18:
            r2.f10989h = r1     // Catch: java.lang.Throwable -> L16
            java.util.ArrayDeque r0 = r2.f10988g     // Catch: java.lang.Throwable -> L16
            r0.add(r3)     // Catch: java.lang.Throwable -> L16
        L1f:
            if (r4 == 0) goto L25
            Nl.x r3 = r2.f10990i     // Catch: java.lang.Throwable -> L16
            r3.f10977b = r1     // Catch: java.lang.Throwable -> L16
        L25:
            boolean r3 = r2.h()     // Catch: java.lang.Throwable -> L16
            r2.notifyAll()     // Catch: java.lang.Throwable -> L16
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L16
            monitor-exit(r2)
            if (r3 != 0) goto L38
            Nl.r r3 = r2.f10983b
            int r4 = r2.f10982a
            r3.d(r4)
        L38:
            return
        L39:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Nl.z.i(Gl.r, boolean):void");
    }

    public final synchronized void j(EnumC0630b enumC0630b) {
        if (this.m == null) {
            this.m = enumC0630b;
            notifyAll();
        }
    }
}
