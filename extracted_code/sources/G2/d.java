package G2;

import C2.P;
import P4.y;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final b f5463a;

    /* renamed from: b, reason: collision with root package name */
    public final long f5464b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5465c;

    /* renamed from: d, reason: collision with root package name */
    public F2.l f5466d;

    /* renamed from: e, reason: collision with root package name */
    public long f5467e;

    /* renamed from: f, reason: collision with root package name */
    public File f5468f;

    /* renamed from: g, reason: collision with root package name */
    public OutputStream f5469g;

    /* renamed from: h, reason: collision with root package name */
    public long f5470h;

    /* renamed from: i, reason: collision with root package name */
    public long f5471i;

    /* renamed from: j, reason: collision with root package name */
    public u f5472j;

    public d(b bVar) {
        bVar.getClass();
        this.f5463a = bVar;
        this.f5464b = 5242880L;
        this.f5465c = 20480;
    }

    public final void a() {
        OutputStream outputStream = this.f5469g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            P.h(this.f5469g);
            this.f5469g = null;
            File file = this.f5468f;
            this.f5468f = null;
            b bVar = this.f5463a;
            long j10 = this.f5470h;
            w wVar = (w) bVar;
            synchronized (wVar) {
                if (file.exists()) {
                    if (j10 == 0) {
                        file.delete();
                        return;
                    }
                    x b7 = x.b(file, j10, -9223372036854775807L, wVar.f5540c);
                    b7.getClass();
                    n C9 = wVar.f5540c.C(b7.f5500a);
                    C9.getClass();
                    y.x(C9.c(b7.f5501b, b7.f5502c));
                    long a2 = q.a(C9.f5522e);
                    if (a2 != -1) {
                        y.x(b7.f5501b + b7.f5502c <= a2);
                    }
                    if (wVar.f5541d != null) {
                        try {
                            wVar.f5541d.e(file.getName(), b7.f5502c, b7.f5505f);
                        } catch (IOException e10) {
                            throw new a(e10);
                        }
                    }
                    wVar.b(b7);
                    try {
                        wVar.f5540c.X();
                        wVar.notifyAll();
                    } catch (IOException e11) {
                        throw new a(e11);
                    }
                }
            }
        } catch (Throwable th2) {
            P.h(this.f5469g);
            this.f5469g = null;
            File file2 = this.f5468f;
            this.f5468f = null;
            file2.delete();
            throw th2;
        }
    }

    public final void b(F2.l lVar) {
        File c2;
        long j10 = lVar.f4848g;
        long min = j10 == -1 ? -1L : Math.min(j10 - this.f5471i, this.f5467e);
        b bVar = this.f5463a;
        String str = lVar.f4849h;
        String str2 = P.f2293a;
        long j11 = lVar.f4847f + this.f5471i;
        w wVar = (w) bVar;
        synchronized (wVar) {
            try {
                wVar.d();
                n C9 = wVar.f5540c.C(str);
                C9.getClass();
                y.x(C9.c(j11, min));
                if (!wVar.f5538a.exists()) {
                    w.e(wVar.f5538a);
                    wVar.o();
                }
                t tVar = wVar.f5539b;
                if (min != -1) {
                    tVar.a(wVar, min);
                } else {
                    tVar.getClass();
                }
                File file = new File(wVar.f5538a, Integer.toString(wVar.f5543f.nextInt(10)));
                if (!file.exists()) {
                    w.e(file);
                }
                c2 = x.c(file, C9.f5518a, j11, System.currentTimeMillis());
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f5468f = c2;
        FileOutputStream fileOutputStream = new FileOutputStream(this.f5468f);
        if (this.f5465c > 0) {
            u uVar = this.f5472j;
            if (uVar == null) {
                this.f5472j = new u(fileOutputStream, this.f5465c);
            } else {
                uVar.a(fileOutputStream);
            }
            this.f5469g = this.f5472j;
        } else {
            this.f5469g = fileOutputStream;
        }
        this.f5470h = 0L;
    }
}
