package k2;

import Rh.C;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* renamed from: k2.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4004d {

    /* renamed from: a, reason: collision with root package name */
    public final int f50320a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50321b;

    /* renamed from: c, reason: collision with root package name */
    public final long f50322c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f50323d;

    public C4004d(int i10, int i11, byte[] bArr) {
        this(-1L, bArr, i10, i11);
    }

    public static C4004d a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new C4004d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(C4008h.b0);
        return new C4004d(1, bytes.length, bytes);
    }

    public static C4004d b(String str) {
        byte[] bytes = str.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(C4008h.b0);
        return new C4004d(2, bytes.length, bytes);
    }

    public static C4004d c(long j10, ByteOrder byteOrder) {
        return d(new long[]{j10}, byteOrder);
    }

    public static C4004d d(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C4008h.f50348S[4] * jArr.length]);
        wrap.order(byteOrder);
        for (long j10 : jArr) {
            wrap.putInt((int) j10);
        }
        return new C4004d(4, jArr.length, wrap.array());
    }

    public static C4004d e(C4006f[] c4006fArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C4008h.f50348S[5] * c4006fArr.length]);
        wrap.order(byteOrder);
        for (C4006f c4006f : c4006fArr) {
            wrap.putInt((int) c4006f.f50328a);
            wrap.putInt((int) c4006f.f50329b);
        }
        return new C4004d(5, c4006fArr.length, wrap.array());
    }

    public static C4004d f(int i10, ByteOrder byteOrder) {
        return g(new int[]{i10}, byteOrder);
    }

    public static C4004d g(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C4008h.f50348S[3] * iArr.length]);
        wrap.order(byteOrder);
        for (int i10 : iArr) {
            wrap.putShort((short) i10);
        }
        return new C4004d(3, iArr.length, wrap.array());
    }

    public final double h(ByteOrder byteOrder) {
        Object k10 = k(byteOrder);
        if (k10 == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (k10 instanceof String) {
            return Double.parseDouble((String) k10);
        }
        if (k10 instanceof long[]) {
            if (((long[]) k10).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (k10 instanceof int[]) {
            if (((int[]) k10).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (k10 instanceof double[]) {
            double[] dArr = (double[]) k10;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(k10 instanceof C4006f[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        C4006f[] c4006fArr = (C4006f[]) k10;
        if (c4006fArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        C4006f c4006f = c4006fArr[0];
        return c4006f.f50328a / c4006f.f50329b;
    }

    public final int i(ByteOrder byteOrder) {
        Object k10 = k(byteOrder);
        if (k10 == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (k10 instanceof String) {
            return Integer.parseInt((String) k10);
        }
        if (k10 instanceof long[]) {
            long[] jArr = (long[]) k10;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(k10 instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) k10;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String j(ByteOrder byteOrder) {
        Object k10 = k(byteOrder);
        if (k10 == null) {
            return null;
        }
        if (k10 instanceof String) {
            return (String) k10;
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        if (k10 instanceof long[]) {
            long[] jArr = (long[]) k10;
            while (i10 < jArr.length) {
                sb2.append(jArr[i10]);
                i10++;
                if (i10 != jArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }
        if (k10 instanceof int[]) {
            int[] iArr = (int[]) k10;
            while (i10 < iArr.length) {
                sb2.append(iArr[i10]);
                i10++;
                if (i10 != iArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }
        if (k10 instanceof double[]) {
            double[] dArr = (double[]) k10;
            while (i10 < dArr.length) {
                sb2.append(dArr[i10]);
                i10++;
                if (i10 != dArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }
        if (!(k10 instanceof C4006f[])) {
            return null;
        }
        C4006f[] c4006fArr = (C4006f[]) k10;
        while (i10 < c4006fArr.length) {
            sb2.append(c4006fArr[i10].f50328a);
            sb2.append('/');
            sb2.append(c4006fArr[i10].f50329b);
            i10++;
            if (i10 != c4006fArr.length) {
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:100:0x0032 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v23, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v24, types: [long[]] */
    /* JADX WARN: Type inference failed for: r14v25, types: [k2.f[]] */
    /* JADX WARN: Type inference failed for: r14v26, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v27, types: [int[]] */
    /* JADX WARN: Type inference failed for: r14v28, types: [k2.f[]] */
    /* JADX WARN: Type inference failed for: r14v29, types: [double[]] */
    /* JADX WARN: Type inference failed for: r14v30, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r14v31, types: [double[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable k(java.nio.ByteOrder r14) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C4004d.k(java.nio.ByteOrder):java.io.Serializable");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(C4008h.f50347R[this.f50320a]);
        sb2.append(", data length:");
        return C.k(this.f50323d.length, ")", sb2);
    }

    public C4004d(long j10, byte[] bArr, int i10, int i11) {
        this.f50320a = i10;
        this.f50321b = i11;
        this.f50322c = j10;
        this.f50323d = bArr;
    }
}
