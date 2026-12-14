package F2;

import C2.P;
import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

/* loaded from: classes3.dex */
public final class E implements InterfaceC0375h {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0375h f4795a;

    /* renamed from: b, reason: collision with root package name */
    public final G2.d f4796b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4797c;

    /* renamed from: d, reason: collision with root package name */
    public long f4798d;

    public E(InterfaceC0375h interfaceC0375h, G2.d dVar) {
        interfaceC0375h.getClass();
        this.f4795a = interfaceC0375h;
        dVar.getClass();
        this.f4796b = dVar;
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
        G2.d dVar = this.f4796b;
        try {
            this.f4795a.close();
            if (this.f4797c) {
                this.f4797c = false;
                if (dVar.f5466d == null) {
                    return;
                }
                try {
                    dVar.a();
                } catch (IOException e10) {
                    throw new G2.c(e10);
                }
            }
        } catch (Throwable th2) {
            if (this.f4797c) {
                this.f4797c = false;
                if (dVar.f5466d != null) {
                    try {
                        dVar.a();
                    } catch (IOException e11) {
                        throw new G2.c(e11);
                    }
                }
            }
            throw th2;
        }
    }

    @Override // F2.InterfaceC0375h
    public final long d(l lVar) {
        long d7 = this.f4795a.d(lVar);
        this.f4798d = d7;
        if (d7 == 0) {
            return 0L;
        }
        if (lVar.f4848g == -1 && d7 != -1) {
            lVar = lVar.c(0L, d7);
        }
        int i10 = lVar.f4850i;
        this.f4797c = true;
        G2.d dVar = this.f4796b;
        dVar.getClass();
        lVar.f4849h.getClass();
        if (lVar.f4848g == -1 && (i10 & 2) == 2) {
            dVar.f5466d = null;
        } else {
            dVar.f5466d = lVar;
            dVar.f5467e = (i10 & 4) == 4 ? dVar.f5464b : Long.MAX_VALUE;
            dVar.f5471i = 0L;
            try {
                dVar.b(lVar);
            } catch (IOException e10) {
                throw new G2.c(e10);
            }
        }
        return this.f4798d;
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        return this.f4795a.getUri();
    }

    @Override // F2.InterfaceC0375h
    public final Map n() {
        return this.f4795a.n();
    }

    @Override // F2.InterfaceC0375h
    public final void o(F f6) {
        f6.getClass();
        this.f4795a.o(f6);
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        if (this.f4798d == 0) {
            return -1;
        }
        int read = this.f4795a.read(bArr, i10, i11);
        if (read > 0) {
            G2.d dVar = this.f4796b;
            l lVar = dVar.f5466d;
            if (lVar != null) {
                int i12 = 0;
                while (i12 < read) {
                    try {
                        if (dVar.f5470h == dVar.f5467e) {
                            dVar.a();
                            dVar.b(lVar);
                        }
                        int min = (int) Math.min(read - i12, dVar.f5467e - dVar.f5470h);
                        OutputStream outputStream = dVar.f5469g;
                        String str = P.f2293a;
                        outputStream.write(bArr, i10 + i12, min);
                        i12 += min;
                        long j10 = min;
                        dVar.f5470h += j10;
                        dVar.f5471i += j10;
                    } catch (IOException e10) {
                        throw new G2.c(e10);
                    }
                }
            }
            long j11 = this.f4798d;
            if (j11 != -1) {
                this.f4798d = j11 - read;
            }
        }
        return read;
    }
}
