package Y6;

import com.huawei.hms.android.SystemUtils;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f18664a;

    /* renamed from: b, reason: collision with root package name */
    public int f18665b;

    /* renamed from: c, reason: collision with root package name */
    public final int f18666c;

    public b(byte[] bArr) {
        int length = bArr.length;
        this.f18664a = bArr;
        this.f18665b = 0;
        this.f18666c = length;
    }

    public static void a(int i10, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        StringBuilder l10 = j0.f.l(i10, "Field ", ": expected ");
        l10.append(i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 5 ? SystemUtils.UNKNOWN : "fixed32" : "length-delimited" : "fixed64" : "varint");
        l10.append(" (wire type ");
        l10.append(i11);
        l10.append(") but got ");
        l10.append(i12 != 0 ? i12 != 1 ? i12 != 2 ? i12 != 5 ? SystemUtils.UNKNOWN : "fixed32" : "length-delimited" : "fixed64" : "varint");
        l10.append(" (wire type ");
        l10.append(i12);
        l10.append(")");
        throw new IOException(l10.toString());
    }

    public boolean b() {
        return g() != 0;
    }

    public byte[] c() {
        int g8 = (int) g();
        if (g8 < 0) {
            throw new IOException(j0.f.f(g8, "Negative length: "));
        }
        int i10 = this.f18665b;
        if (this.f18666c - i10 < g8) {
            throw new EOFException("Not enough bytes for length-delimited field");
        }
        byte[] bArr = new byte[g8];
        System.arraycopy(this.f18664a, i10, bArr, 0, g8);
        this.f18665b += g8;
        return bArr;
    }

    public b d() {
        return new b(c());
    }

    public String e() {
        return new String(c(), StandardCharsets.UTF_8);
    }

    public int f() {
        if (this.f18665b < this.f18666c) {
            return (int) g();
        }
        return 0;
    }

    public long g() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            int i11 = this.f18665b;
            if (i11 >= this.f18666c) {
                throw new EOFException("Truncated varint");
            }
            this.f18665b = i11 + 1;
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((this.f18664a[i11] & 128) == 0) {
                return j10;
            }
        }
        throw new IOException("Malformed varint");
    }

    public void h(int i10) {
        if (i10 == 0) {
            g();
            return;
        }
        int i11 = this.f18666c;
        if (i10 == 1) {
            int i12 = this.f18665b;
            if (i11 - i12 < 8) {
                throw new EOFException("Not enough bytes to skip fixed64");
            }
            this.f18665b = i12 + 8;
            return;
        }
        if (i10 == 2) {
            int g8 = (int) g();
            int i13 = this.f18665b;
            if (i11 - i13 < g8) {
                throw new EOFException("Not enough bytes to skip length-delimited");
            }
            this.f18665b = i13 + g8;
            return;
        }
        if (i10 != 5) {
            throw new IOException(j0.f.f(i10, "Unknown wire type: "));
        }
        int i14 = this.f18665b;
        if (i11 - i14 < 4) {
            throw new EOFException("Not enough bytes to skip fixed32");
        }
        this.f18665b = i14 + 4;
    }

    public b(int i10, int i11, byte[] bArr) {
        this.f18664a = bArr;
        this.f18665b = i10;
        this.f18666c = i11;
    }
}
