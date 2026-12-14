package Ti;

import Aj.l;
import B.C0133e0;
import Vl.C1019j;
import com.google.android.gms.internal.measurement.X5;
import com.google.android.gms.internal.measurement.Y;
import io.ktor.utils.io.InterfaceC3796t;
import io.ktor.utils.io.J;
import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.DataFormatException;
import kotlin.jvm.internal.Intrinsics;
import pl.C4601a;

/* loaded from: classes4.dex */
public final class a extends InputStream implements InputStreamRetargetInterface {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15827a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15828b;

    public /* synthetic */ a(int i10, Object obj) {
        this.f15827a = i10;
        this.f15828b = obj;
    }

    private final void a() {
    }

    private /* synthetic */ long b(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    private /* synthetic */ long c(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    private /* synthetic */ long d(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    private /* synthetic */ long e(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    private /* synthetic */ long f(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public int available() {
        switch (this.f15827a) {
            case 1:
                return (int) Math.min(((C1019j) this.f15828b).f17162b, Integer.MAX_VALUE);
            case 4:
                return ((a) this.f15828b).available();
            default:
                return super.available();
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        switch (this.f15827a) {
            case 0:
                J.b((InterfaceC3796t) this.f15828b);
                break;
            case 1:
                break;
            case 2:
            case 3:
            default:
                super.close();
                break;
            case 4:
                super.close();
                ((a) this.f15828b).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        switch (this.f15827a) {
            case 0:
                InterfaceC3796t interfaceC3796t = (InterfaceC3796t) this.f15828b;
                if (!interfaceC3796t.e()) {
                    if (interfaceC3796t.d().n1()) {
                        dl.J.y(l.f841a, new C0133e0(interfaceC3796t, null, 11));
                    }
                    if (!interfaceC3796t.e()) {
                        return interfaceC3796t.d().readByte() & 255;
                    }
                }
                return -1;
            case 1:
                C1019j c1019j = (C1019j) this.f15828b;
                if (c1019j.f17162b > 0) {
                    return c1019j.readByte() & 255;
                }
                return -1;
            case 2:
                byte[] bArr = new byte[1];
                if (read(bArr, 0, 1) == -1) {
                    return -1;
                }
                return bArr[0];
            case 3:
                byte[] bArr2 = new byte[1];
                if (((Y) this.f15828b).h(0, 1, bArr2) == -1) {
                    return -1;
                }
                return bArr2[0];
            default:
                return ((a) this.f15828b).read();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        switch (this.f15827a) {
            case 3:
                if (j10 <= 0) {
                    return 0L;
                }
                int i10 = j10 > 2147483647L ? Integer.MAX_VALUE : (int) j10;
                ((Y) this.f15828b).i(i10);
                return i10;
            default:
                return super.skip(j10);
        }
    }

    public String toString() {
        switch (this.f15827a) {
            case 1:
                return ((C1019j) this.f15828b) + ".inputStream()";
            default:
                return super.toString();
        }
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        switch (this.f15827a) {
            case 0:
                return b(outputStream);
            case 1:
                return c(outputStream);
            case 2:
                return d(outputStream);
            case 3:
                return e(outputStream);
            default:
                return f(outputStream);
        }
    }

    public a(X5 x52, Y y6) {
        this.f15827a = 3;
        this.f15828b = y6;
    }

    @Override // java.io.InputStream
    public final int read(byte[] b7, int i10, int i11) {
        switch (this.f15827a) {
            case 0:
                Intrinsics.d(b7, "b");
                InterfaceC3796t interfaceC3796t = (InterfaceC3796t) this.f15828b;
                if (!interfaceC3796t.e()) {
                    if (interfaceC3796t.d().n1()) {
                        dl.J.y(l.f841a, new C0133e0(interfaceC3796t, null, 11));
                    }
                    C4601a d7 = interfaceC3796t.d();
                    d7.getClass();
                    int a2 = interfaceC3796t.d().a(i10, Math.min((int) d7.f54034c, i11) + i10, b7);
                    if (a2 >= 0) {
                        return a2;
                    }
                    if (!interfaceC3796t.e()) {
                        return 0;
                    }
                }
                return -1;
            case 1:
                Intrinsics.d(b7, "sink");
                return ((C1019j) this.f15828b).read(b7, i10, i11);
            case 2:
                X5 x52 = (X5) this.f15828b;
                try {
                    int inflate = x52.f30076a.inflate(b7, i10, i11);
                    if (inflate > 0) {
                        return inflate;
                    }
                    if (i11 == 0) {
                        return 0;
                    }
                    if (x52.f30076a.getRemaining() == 0) {
                        return -1;
                    }
                    int remaining = x52.f30076a.getRemaining();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 70 + String.valueOf(remaining).length());
                    sb2.append("Read no bytes (requested up to ");
                    sb2.append(i11);
                    sb2.append(") but did not reach end of stream, had ");
                    sb2.append(remaining);
                    throw new IOException(sb2.toString());
                } catch (DataFormatException e10) {
                    throw new IOException(e10);
                }
            case 3:
                return ((Y) this.f15828b).h(i10, i11, b7);
            default:
                Intrinsics.d(b7, "b");
                return ((a) this.f15828b).read(b7, i10, i11);
        }
    }
}
