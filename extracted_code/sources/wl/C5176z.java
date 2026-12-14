package wl;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: wl.z, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5176z {

    /* renamed from: e, reason: collision with root package name */
    public static final long[] f57264e = new long[0];

    /* renamed from: a, reason: collision with root package name */
    public final SerialDescriptor f57265a;

    /* renamed from: b, reason: collision with root package name */
    public final D.J f57266b;

    /* renamed from: c, reason: collision with root package name */
    public long f57267c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f57268d;

    public C5176z(SerialDescriptor descriptor, D.J j10) {
        Intrinsics.d(descriptor, "descriptor");
        this.f57265a = descriptor;
        this.f57266b = j10;
        int d7 = descriptor.d();
        if (d7 <= 64) {
            this.f57267c = d7 != 64 ? (-1) << d7 : 0L;
            this.f57268d = f57264e;
            return;
        }
        this.f57267c = 0L;
        int i10 = (d7 - 1) >>> 6;
        long[] jArr = new long[i10];
        if ((d7 & 63) != 0) {
            jArr[i10 - 1] = (-1) << d7;
        }
        this.f57268d = jArr;
    }

    public final void a(int i10) {
        if (i10 < 64) {
            this.f57267c = (1 << i10) | this.f57267c;
        } else {
            int i11 = (i10 >>> 6) - 1;
            long[] jArr = this.f57268d;
            jArr[i11] = (1 << (i10 & 63)) | jArr[i11];
        }
    }

    public final int b() {
        D.J j10;
        int numberOfTrailingZeros;
        SerialDescriptor serialDescriptor = this.f57265a;
        int d7 = serialDescriptor.d();
        do {
            long j11 = this.f57267c;
            j10 = this.f57266b;
            if (j11 == -1) {
                if (d7 <= 64) {
                    return -1;
                }
                long[] jArr = this.f57268d;
                int length = jArr.length;
                int i10 = 0;
                while (i10 < length) {
                    int i11 = i10 + 1;
                    int i12 = i11 * 64;
                    long j12 = jArr[i10];
                    while (j12 != -1) {
                        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j12);
                        j12 |= 1 << numberOfTrailingZeros2;
                        int i13 = numberOfTrailingZeros2 + i12;
                        if (((Boolean) j10.invoke(serialDescriptor, Integer.valueOf(i13))).booleanValue()) {
                            jArr[i10] = j12;
                            return i13;
                        }
                    }
                    jArr[i10] = j12;
                    i10 = i11;
                }
                return -1;
            }
            numberOfTrailingZeros = Long.numberOfTrailingZeros(~j11);
            this.f57267c |= 1 << numberOfTrailingZeros;
        } while (!((Boolean) j10.invoke(serialDescriptor, Integer.valueOf(numberOfTrailingZeros))).booleanValue());
        return numberOfTrailingZeros;
    }
}
