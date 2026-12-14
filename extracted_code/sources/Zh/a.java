package Zh;

import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f19323a = {Byte.MAX_VALUE, 69, 76, 70};

    public static String a(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b7 : bArr) {
            sb2.append(String.format("%02x", Integer.valueOf(b7 & 255)));
        }
        return sb2.toString();
    }

    public static String b(RandomAccessFile randomAccessFile, long j10, long j11, ByteOrder byteOrder) {
        long j12 = j11 + j10;
        while (true) {
            long j13 = 12 + j10;
            if (j13 > j12) {
                return null;
            }
            randomAccessFile.seek(j10);
            int g8 = g(randomAccessFile, byteOrder);
            int g9 = g(randomAccessFile, byteOrder);
            int g10 = g(randomAccessFile, byteOrder);
            if (g8 < 0 || g9 < 0 || g8 > 256) {
                return null;
            }
            long j14 = j13 + ((g8 + 3) & (-4));
            if (g8 > 0 && g10 == 3 && g9 + j14 <= j12) {
                byte[] bArr = new byte[g8];
                randomAccessFile.readFully(bArr);
                if ("GNU".equals(g8 > 0 ? new String(bArr, 0, Math.max(0, g8 - 1), "US-ASCII") : "") && g9 > 0) {
                    randomAccessFile.seek(j14);
                    byte[] bArr2 = new byte[g9];
                    randomAccessFile.readFully(bArr2);
                    return a(bArr2);
                }
            }
            j10 = ((g9 + 3) & (-4)) + j14;
        }
    }

    public static String c(ByteBuffer byteBuffer, long j10, long j11) {
        long j12 = j11 + j10;
        while (true) {
            long j13 = 12 + j10;
            if (j13 > j12) {
                return null;
            }
            byteBuffer.position((int) j10);
            int i10 = byteBuffer.getInt();
            int i11 = byteBuffer.getInt();
            int i12 = byteBuffer.getInt();
            if (i10 < 0 || i11 < 0 || i10 > 256) {
                return null;
            }
            long j14 = j13 + ((i10 + 3) & (-4));
            if (i10 > 0 && i12 == 3 && i11 + j14 <= j12) {
                byte[] bArr = new byte[i10];
                byteBuffer.get(bArr);
                if ("GNU".equals(new String(bArr, 0, Math.max(0, i10 - 1), StandardCharsets.US_ASCII)) && i11 > 0) {
                    byteBuffer.position((int) j14);
                    byte[] bArr2 = new byte[i11];
                    byteBuffer.get(bArr2);
                    return a(bArr2);
                }
            }
            j10 = ((i11 + 3) & (-4)) + j14;
        }
    }

    public static String d(byte[] bArr) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            int i10 = 0;
            for (int i11 = 0; i11 < 4; i11++) {
                if (wrap.get() != f19323a[i11]) {
                    return null;
                }
            }
            boolean z5 = (wrap.get() & 255) == 2;
            wrap.order((wrap.get() & 255) == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
            if (z5) {
                wrap.position(32);
                long j10 = wrap.getLong();
                wrap.position(54);
                int i12 = wrap.getShort() & 65535;
                int i13 = 65535 & wrap.getShort();
                while (i10 < i13) {
                    int i14 = (int) ((i10 * i12) + j10);
                    wrap.position(i14);
                    if (wrap.getInt() == 4) {
                        wrap.position(i14 + 8);
                        long j11 = wrap.getLong();
                        wrap.position(i14 + 32);
                        String c2 = c(wrap, j11, wrap.getLong());
                        if (c2 != null) {
                            return c2;
                        }
                    }
                    i10++;
                }
                return null;
            }
            wrap.position(28);
            long j12 = wrap.getInt() & 4294967295L;
            wrap.position(42);
            int i15 = wrap.getShort() & 65535;
            int i16 = 65535 & wrap.getShort();
            while (i10 < i16) {
                int i17 = (int) ((i10 * i15) + j12);
                wrap.position(i17);
                if (wrap.getInt() == 4) {
                    wrap.position(i17 + 4);
                    wrap.position(i17 + 16);
                    String c4 = c(wrap, wrap.getInt() & 4294967295L, wrap.getInt() & 4294967295L);
                    if (c4 != null) {
                        return c4;
                    }
                }
                i10++;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String e(RandomAccessFile randomAccessFile) {
        RandomAccessFile randomAccessFile2 = randomAccessFile;
        byte[] bArr = new byte[4];
        randomAccessFile2.readFully(bArr);
        for (int i10 = 0; i10 < 4; i10++) {
            if (bArr[i10] != f19323a[i10]) {
                return null;
            }
        }
        boolean z5 = randomAccessFile2.read() == 2;
        ByteOrder byteOrder = randomAccessFile2.read() == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
        if (z5) {
            randomAccessFile2.seek(32L);
            long h6 = h(randomAccessFile2, byteOrder);
            randomAccessFile2.seek(54L);
            int i11 = i(randomAccessFile2, byteOrder);
            int i12 = i(randomAccessFile2, byteOrder);
            for (int i13 = 0; i13 < i12; i13++) {
                long j10 = (i13 * i11) + h6;
                randomAccessFile2.seek(j10);
                if (g(randomAccessFile2, byteOrder) == 4) {
                    randomAccessFile2.seek(8 + j10);
                    long h10 = h(randomAccessFile2, byteOrder);
                    randomAccessFile2.seek(j10 + 32);
                    String b7 = b(randomAccessFile2, h10, h(randomAccessFile2, byteOrder), byteOrder);
                    if (b7 != null) {
                        return b7;
                    }
                }
            }
            return null;
        }
        randomAccessFile2.seek(28L);
        long g8 = g(randomAccessFile2, byteOrder) & 4294967295L;
        randomAccessFile2.seek(42L);
        int i14 = i(randomAccessFile2, byteOrder);
        int i15 = i(randomAccessFile2, byteOrder);
        int i16 = 0;
        while (i16 < i15) {
            long j11 = (i16 * i14) + g8;
            randomAccessFile2.seek(j11);
            if (g(randomAccessFile2, byteOrder) == 4) {
                randomAccessFile2.seek(4 + j11);
                randomAccessFile2.seek(j11 + 16);
                String b8 = b(randomAccessFile2, g(randomAccessFile2, byteOrder) & 4294967295L, g(randomAccessFile2, byteOrder) & 4294967295L, byteOrder);
                if (b8 != null) {
                    return b8;
                }
            }
            i16++;
            randomAccessFile2 = randomAccessFile;
        }
        return null;
    }

    public static String f(String str) {
        ZipFile zipFile = new ZipFile(str);
        try {
            Enumeration<? extends ZipEntry> entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry nextElement = entries.nextElement();
                if (nextElement.getName().endsWith("/libapp.so")) {
                    InputStream inputStream = zipFile.getInputStream(nextElement);
                    try {
                        int size = (int) nextElement.getSize();
                        byte[] bArr = new byte[size];
                        int i10 = 0;
                        while (i10 < size) {
                            int read = inputStream.read(bArr, i10, size - i10);
                            if (read < 0) {
                                break;
                            }
                            i10 += read;
                        }
                        String d7 = d(bArr);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        zipFile.close();
                        return d7;
                    } finally {
                    }
                }
            }
            zipFile.close();
            return null;
        } catch (Throwable th2) {
            try {
                zipFile.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static int g(RandomAccessFile randomAccessFile, ByteOrder byteOrder) {
        byte[] bArr = new byte[4];
        randomAccessFile.readFully(bArr);
        return ByteBuffer.wrap(bArr).order(byteOrder).getInt();
    }

    public static long h(RandomAccessFile randomAccessFile, ByteOrder byteOrder) {
        byte[] bArr = new byte[8];
        randomAccessFile.readFully(bArr);
        return ByteBuffer.wrap(bArr).order(byteOrder).getLong();
    }

    public static int i(RandomAccessFile randomAccessFile, ByteOrder byteOrder) {
        byte[] bArr = new byte[2];
        randomAccessFile.readFully(bArr);
        return ByteBuffer.wrap(bArr).order(byteOrder).getShort() & 65535;
    }
}
