package zm;

import A.B;
import Rh.C;
import com.adjust.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Date;
import java.util.UUID;
import rm.c;
import rm.e;
import rm.g;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f59244a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static int A(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return str.getBytes(Constants.ENCODING).length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException();
        }
    }

    public static void B(long j10, ByteBuffer byteBuffer, int i10) {
        if (i10 == 1) {
            J((int) (j10 & 255), byteBuffer);
            return;
        }
        if (i10 == 2) {
            G((int) (j10 & 65535), byteBuffer);
            return;
        }
        if (i10 == 3) {
            I((int) (j10 & 16777215), byteBuffer);
        } else if (i10 == 4) {
            byteBuffer.putInt((int) j10);
        } else {
            if (i10 != 8) {
                throw new RuntimeException(C.j(i10, "I don't know how to read ", " bytes"));
            }
            byteBuffer.putLong(j10);
        }
    }

    public static void C(ByteBuffer byteBuffer, double d7) {
        int i10 = (int) (d7 * 1.073741824E9d);
        byteBuffer.put((byte) (((-16777216) & i10) >> 24));
        byteBuffer.put((byte) ((16711680 & i10) >> 16));
        byteBuffer.put((byte) ((65280 & i10) >> 8));
        byteBuffer.put((byte) (i10 & 255));
    }

    public static void D(ByteBuffer byteBuffer, double d7) {
        int i10 = (int) (d7 * 65536.0d);
        byteBuffer.put((byte) (((-16777216) & i10) >> 24));
        byteBuffer.put((byte) ((16711680 & i10) >> 16));
        byteBuffer.put((byte) ((65280 & i10) >> 8));
        byteBuffer.put((byte) (i10 & 255));
    }

    public static void E(ByteBuffer byteBuffer, double d7) {
        short s6 = (short) (d7 * 256.0d);
        byteBuffer.put((byte) ((65280 & s6) >> 8));
        byteBuffer.put((byte) (s6 & 255));
    }

    public static void F(ByteBuffer byteBuffer, String str) {
        if (str.getBytes().length != 3) {
            throw new IllegalArgumentException(B.m("\"", str, "\" language string isn't exactly 3 characters long!"));
        }
        int i10 = 0;
        for (int i11 = 0; i11 < 3; i11++) {
            i10 += (str.getBytes()[i11] - 96) << ((2 - i11) * 5);
        }
        G(i10, byteBuffer);
    }

    public static void G(int i10, ByteBuffer byteBuffer) {
        J((65535 & i10) >> 8, byteBuffer);
        byteBuffer.put((byte) (i10 & 255));
    }

    public static void H(int i10, ByteBuffer byteBuffer) {
        J(i10 & 255, byteBuffer);
        byteBuffer.put((byte) (((65535 & i10) >> 8) & 255));
    }

    public static void I(int i10, ByteBuffer byteBuffer) {
        G((16777215 & i10) >> 8, byteBuffer);
        byteBuffer.put((byte) (i10 & 255));
    }

    public static void J(int i10, ByteBuffer byteBuffer) {
        byteBuffer.put((byte) (i10 & 255));
    }

    public static void K(ByteBuffer byteBuffer, String str) {
        byteBuffer.put(e(str));
        byteBuffer.put((byte) 0);
    }

    public static int a(byte b7) {
        return b7 < 0 ? b7 + 256 : b7;
    }

    public static long b(Date date) {
        return (date.getTime() / 1000) + 2082844800;
    }

    public static String c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, Constants.ENCODING);
        } catch (UnsupportedEncodingException e10) {
            throw new Error(e10);
        }
    }

    public static Date d(long j10) {
        return new Date((j10 - 2082844800) * 1000);
    }

    public static byte[] e(String str) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(Constants.ENCODING);
        } catch (UnsupportedEncodingException e10) {
            throw new Error(e10);
        }
    }

    public static byte[] f(UUID uuid) {
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        byte[] bArr = new byte[16];
        for (int i10 = 0; i10 < 8; i10++) {
            bArr[i10] = (byte) (mostSignificantBits >>> ((7 - i10) * 8));
        }
        for (int i11 = 8; i11 < 16; i11++) {
            bArr[i11] = (byte) (leastSignificantBits >>> ((7 - i11) * 8));
        }
        return bArr;
    }

    public static byte[] g(byte[] bArr, byte... bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static long[] h(long[] jArr, long... jArr2) {
        if (jArr == null) {
            jArr = new long[0];
        }
        long[] jArr3 = new long[jArr.length + jArr2.length];
        System.arraycopy(jArr, 0, jArr3, 0, jArr.length);
        System.arraycopy(jArr2, 0, jArr3, jArr.length, jArr2.length);
        return jArr3;
    }

    public static String i(int i10, byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[(length << 1) + (i10 > 0 ? length / i10 : 0)];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (i10 > 0 && i12 % i10 == 0 && i11 > 0) {
                cArr[i11] = '-';
                i11++;
            }
            int i13 = i11 + 1;
            byte b7 = bArr[i12];
            char[] cArr2 = f59244a;
            cArr[i11] = cArr2[(b7 & 240) >>> 4];
            i11 += 2;
            cArr[i13] = cArr2[b7 & 15];
        }
        return new String(cArr);
    }

    public static String j(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        StringBuilder sb2 = new StringBuilder();
        while (duplicate.remaining() > 0) {
            byte b7 = duplicate.get();
            char[] cArr = f59244a;
            sb2.append(cArr[(b7 & 240) >>> 4]);
            sb2.append(cArr[b7 & 15]);
        }
        return sb2.toString();
    }

    public static long k(e eVar, g gVar, long j10) {
        long size;
        for (c cVar : eVar.getBoxes()) {
            if (cVar == gVar) {
                return j10;
            }
            if (cVar instanceof e) {
                long k10 = k((e) cVar, gVar, 0L);
                if (k10 > 0) {
                    return k10 + j10;
                }
                size = cVar.getSize();
            } else {
                size = cVar.getSize();
            }
            j10 += size;
        }
        return -1L;
    }

    public static int l(long j10) {
        if (j10 > 2147483647L || j10 < -2147483648L) {
            throw new RuntimeException(B.l("A cast to int has gone wrong. Please contact the mp4parser discussion group (", j10, ")"));
        }
        return (int) j10;
    }

    public static long m(int i10, ByteBuffer byteBuffer) {
        int z5;
        if (i10 == 1) {
            z5 = z(byteBuffer);
        } else if (i10 == 2) {
            z5 = u(byteBuffer);
        } else {
            if (i10 != 3) {
                if (i10 == 4) {
                    return x(byteBuffer);
                }
                if (i10 == 8) {
                    return y(byteBuffer);
                }
                throw new RuntimeException(C.j(i10, "I don't know how to read ", " bytes"));
            }
            z5 = w(byteBuffer);
        }
        return z5;
    }

    public static String n(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        try {
            return new String(bArr, "ISO-8859-1");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static double o(ByteBuffer byteBuffer) {
        byteBuffer.get(new byte[4]);
        return (((((r0[0] << 24) & (-16777216)) | ((r0[1] << 16) & 16711680)) | ((r0[2] << 8) & 65280)) | (r0[3] & 255)) / 1.073741824E9d;
    }

    public static double p(ByteBuffer byteBuffer) {
        byteBuffer.get(new byte[4]);
        return (((((r0[0] << 24) & (-16777216)) | ((r0[1] << 16) & 16711680)) | ((r0[2] << 8) & 65280)) | (r0[3] & 255)) / 65536.0d;
    }

    public static float q(ByteBuffer byteBuffer) {
        byteBuffer.get(new byte[2]);
        return ((short) (((short) ((r0[0] << 8) & 65280)) | (r0[1] & 255))) / 256.0f;
    }

    public static String r(ByteBuffer byteBuffer) {
        int u = u(byteBuffer);
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 3; i10++) {
            sb2.append((char) (((u >> ((2 - i10) * 5)) & 31) + 96));
        }
        return sb2.toString();
    }

    public static String s(int i10, ByteBuffer byteBuffer) {
        byte[] bArr = new byte[i10];
        byteBuffer.get(bArr);
        return c(bArr);
    }

    public static String t(ByteBuffer byteBuffer) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            byte b7 = byteBuffer.get();
            if (b7 == 0) {
                return c(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(b7);
        }
    }

    public static int u(ByteBuffer byteBuffer) {
        return a(byteBuffer.get()) + (a(byteBuffer.get()) << 8);
    }

    public static int v(ByteBuffer byteBuffer) {
        return a(byteBuffer.get()) + (a(byteBuffer.get()) << 8);
    }

    public static int w(ByteBuffer byteBuffer) {
        return a(byteBuffer.get()) + (u(byteBuffer) << 8);
    }

    public static long x(ByteBuffer byteBuffer) {
        long j10 = byteBuffer.getInt();
        return j10 < 0 ? j10 + 4294967296L : j10;
    }

    public static long y(ByteBuffer byteBuffer) {
        long x10 = x(byteBuffer) << 32;
        if (x10 >= 0) {
            return x(byteBuffer) + x10;
        }
        throw new RuntimeException("I don't know how to deal with UInt64! long is not sufficient and I don't want to use BigInt");
    }

    public static int z(ByteBuffer byteBuffer) {
        return a(byteBuffer.get());
    }
}
