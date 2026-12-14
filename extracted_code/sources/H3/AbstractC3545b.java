package h3;

import android.os.SystemClock;
import j0.f;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Arrays;

/* renamed from: h3.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3545b {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f46134a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f46135b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static boolean f46136c;

    /* renamed from: d, reason: collision with root package name */
    public static long f46137d;

    public static long a() {
        byte b7;
        SocketTimeoutException socketTimeoutException;
        byte[] bArr;
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            Object obj = f46135b;
            synchronized (obj) {
            }
            datagramSocket.setSoTimeout(1000);
            synchronized (obj) {
            }
            InetAddress[] allByName = InetAddress.getAllByName("time.android.com");
            int length = allByName.length;
            byte b8 = 0;
            SocketTimeoutException socketTimeoutException2 = null;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                byte[] bArr2 = new byte[48];
                DatagramPacket datagramPacket = new DatagramPacket(bArr2, 48, allByName[i10], 123);
                bArr2[b8] = 27;
                long currentTimeMillis = System.currentTimeMillis();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (currentTimeMillis == 0) {
                    Arrays.fill(bArr2, 40, 48, b8);
                    b7 = b8;
                    socketTimeoutException = socketTimeoutException2;
                    bArr = bArr2;
                } else {
                    long j10 = currentTimeMillis / 1000;
                    long j11 = currentTimeMillis - (j10 * 1000);
                    b7 = b8;
                    socketTimeoutException = socketTimeoutException2;
                    long j12 = j10 + 2208988800L;
                    bArr = bArr2;
                    bArr[40] = (byte) (j12 >> 24);
                    bArr[41] = (byte) (j12 >> 16);
                    bArr[42] = (byte) (j12 >> 8);
                    bArr[43] = (byte) j12;
                    long j13 = (j11 * 4294967296L) / 1000;
                    bArr[44] = (byte) (j13 >> 24);
                    bArr[45] = (byte) (j13 >> 16);
                    bArr[46] = (byte) (j13 >> 8);
                    bArr[47] = (byte) (Math.random() * 255.0d);
                }
                datagramSocket.send(datagramPacket);
                byte[] bArr3 = bArr;
                try {
                    datagramSocket.receive(new DatagramPacket(bArr3, 48));
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j14 = (elapsedRealtime2 - elapsedRealtime) + currentTimeMillis;
                    byte b10 = bArr3[b7];
                    int i12 = bArr3[1] & 255;
                    long d7 = d(24, bArr3);
                    long d8 = d(32, bArr3);
                    long d10 = d(40, bArr3);
                    b((byte) ((b10 >> 6) & 3), (byte) (b10 & 7), i12, d10);
                    long j15 = (j14 + (((d10 - j14) + (d8 - d7)) / 2)) - elapsedRealtime2;
                    datagramSocket.close();
                    return j15;
                } catch (SocketTimeoutException e10) {
                    if (socketTimeoutException == null) {
                        socketTimeoutException2 = e10;
                    } else {
                        SocketTimeoutException socketTimeoutException3 = socketTimeoutException;
                        socketTimeoutException3.addSuppressed(e10);
                        socketTimeoutException2 = socketTimeoutException3;
                    }
                    int i13 = i11 + 1;
                    if (i11 >= 10) {
                        break;
                    }
                    i10++;
                    i11 = i13;
                    b8 = b7;
                }
            }
            socketTimeoutException2.getClass();
            throw socketTimeoutException2;
        } finally {
        }
    }

    public static void b(byte b7, byte b8, int i10, long j10) {
        if (b7 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b8 != 4 && b8 != 5) {
            throw new IOException(f.f(b8, "SNTP: Untrusted mode: "));
        }
        if (i10 == 0 || i10 > 15) {
            throw new IOException(f.f(i10, "SNTP: Untrusted stratum: "));
        }
        if (j10 == 0) {
            throw new IOException("SNTP: Zero transmitTime");
        }
    }

    public static long c(int i10, byte[] bArr) {
        int i11 = bArr[i10];
        int i12 = bArr[i10 + 1];
        int i13 = bArr[i10 + 2];
        int i14 = bArr[i10 + 3];
        if ((i11 & 128) == 128) {
            i11 = (i11 & 127) + 128;
        }
        if ((i12 & 128) == 128) {
            i12 = (i12 & 127) + 128;
        }
        if ((i13 & 128) == 128) {
            i13 = (i13 & 127) + 128;
        }
        if ((i14 & 128) == 128) {
            i14 = (i14 & 127) + 128;
        }
        return (i11 << 24) + (i12 << 16) + (i13 << 8) + i14;
    }

    public static long d(int i10, byte[] bArr) {
        long c2 = c(i10, bArr);
        long c4 = c(i10 + 4, bArr);
        if (c2 == 0 && c4 == 0) {
            return 0L;
        }
        return ((c4 * 1000) / 4294967296L) + ((c2 - 2208988800L) * 1000);
    }
}
