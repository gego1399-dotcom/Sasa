package k3;

import C2.P;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import dc.C2912h0;
import java.nio.ByteOrder;
import java.util.Collections;
import z2.C5387m;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final int f50490a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50491b;

    /* renamed from: c, reason: collision with root package name */
    public final int f50492c;

    /* renamed from: d, reason: collision with root package name */
    public final int f50493d;

    /* renamed from: e, reason: collision with root package name */
    public final int f50494e;

    /* renamed from: f, reason: collision with root package name */
    public final int f50495f;

    /* renamed from: g, reason: collision with root package name */
    public final int f50496g;

    /* renamed from: h, reason: collision with root package name */
    public final int f50497h;

    /* renamed from: i, reason: collision with root package name */
    public final int f50498i;

    /* renamed from: j, reason: collision with root package name */
    public final long f50499j;

    /* renamed from: k, reason: collision with root package name */
    public final C2912h0 f50500k;

    /* renamed from: l, reason: collision with root package name */
    public final z2.D f50501l;

    public s(int i10, byte[] bArr) {
        C2.x xVar = new C2.x(bArr.length, bArr);
        xVar.q(i10 * 8);
        this.f50490a = xVar.i(16);
        this.f50491b = xVar.i(16);
        this.f50492c = xVar.i(24);
        this.f50493d = xVar.i(24);
        int i11 = xVar.i(20);
        this.f50494e = i11;
        this.f50495f = d(i11);
        this.f50496g = xVar.i(3) + 1;
        int i12 = xVar.i(5) + 1;
        this.f50497h = i12;
        this.f50498i = a(i12);
        this.f50499j = xVar.k(36);
        this.f50500k = null;
        this.f50501l = null;
    }

    public static int a(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 20) {
            return 5;
        }
        if (i10 != 24) {
            return i10 != 32 ? -1 : 7;
        }
        return 6;
    }

    public static int d(int i10) {
        switch (i10) {
            case JosStatusCodes.RTN_CODE_COMMON_ERROR /* 8000 */:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j10 = this.f50499j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / this.f50494e;
    }

    public final androidx.media3.common.b c(byte[] bArr, z2.D d7) {
        bArr[4] = Byte.MIN_VALUE;
        int i10 = this.f50493d;
        if (i10 <= 0) {
            i10 = -1;
        }
        z2.D d8 = this.f50501l;
        if (d8 != null) {
            d7 = d8.b(d7);
        }
        C5387m c5387m = new C5387m();
        c5387m.m = z2.E.p("audio/flac");
        c5387m.n = i10;
        c5387m.f58905E = this.f50496g;
        c5387m.f58906F = this.f50494e;
        String str = P.f2293a;
        c5387m.f58907G = P.E(this.f50497h, ByteOrder.LITTLE_ENDIAN);
        c5387m.f58928p = Collections.singletonList(bArr);
        c5387m.f58925k = d7;
        return new androidx.media3.common.b(c5387m);
    }

    public s(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, C2912h0 c2912h0, z2.D d7) {
        this.f50490a = i10;
        this.f50491b = i11;
        this.f50492c = i12;
        this.f50493d = i13;
        this.f50494e = i14;
        this.f50495f = d(i14);
        this.f50496g = i15;
        this.f50497h = i16;
        this.f50498i = a(i16);
        this.f50499j = j10;
        this.f50500k = c2912h0;
        this.f50501l = d7;
    }
}
