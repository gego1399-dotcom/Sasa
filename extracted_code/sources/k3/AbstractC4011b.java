package k3;

import C2.AbstractC0209b;
import C2.P;
import android.util.Base64;
import androidx.media3.common.DrmInitData;
import com.adjust.sdk.Constants;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import dc.C2912h0;
import fe.C3304a;
import hd.J;
import hd.l0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import w3.C5085a;
import y3.C5299i;
import z2.C5387m;

/* renamed from: k3.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4011b {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f50406a = {1, 2, 3, 6};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f50407b = {48000, 44100, 32000};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f50408c = {24000, 22050, 16000};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f50409d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f50410e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f50411f = {69, 87, LocationRequest.PRIORITY_LOW_POWER, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f50412g = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, Constants.MINIMAL_ERROR_STATUS_CODE, Constants.MINIMAL_ERROR_STATUS_CODE, 2048};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f50413h = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f50414i = {-1, JosStatusCodes.RTN_CODE_COMMON_ERROR, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f50415j = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f50416k = {JosStatusCodes.RTN_CODE_COMMON_ERROR, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f50417l = {5, 8, 10, 12};
    public static final int[] m = {6, 9, 12, 15};
    public static final int[] n = {2, 4, 6, 8};

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f50418o = {9, 11, 13, 16};

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f50419p = {5, 8, 10, 12};

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f50420q = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f50421r = {44100, 48000, 32000};

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f50422s = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f50423t = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] u = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: v, reason: collision with root package name */
    public static final int[] f50424v = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f50425w = {JosStatusCodes.RTN_CODE_COMMON_ERROR, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0081, code lost:
    
        if (r9 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        if (r9 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        if (r9 != 8) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static D2.j A(C2.x r9) {
        /*
            r0 = 16
            int r1 = r9.i(r0)
            int r0 = r9.i(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r9.i(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r1 = 2
            int r2 = r9.i(r1)
            r4 = 3
            if (r2 != r4) goto L32
        L29:
            r9.i(r1)
            boolean r2 = r9.h()
            if (r2 != 0) goto L29
        L32:
            r2 = 10
            int r2 = r9.i(r2)
            boolean r5 = r9.h()
            if (r5 == 0) goto L47
            int r5 = r9.i(r4)
            if (r5 <= 0) goto L47
            r9.t(r1)
        L47:
            boolean r5 = r9.h()
            r6 = 44100(0xac44, float:6.1797E-41)
            r7 = 48000(0xbb80, float:6.7262E-41)
            if (r5 == 0) goto L55
            r5 = r7
            goto L56
        L55:
            r5 = r6
        L56:
            int r9 = r9.i(r3)
            int[] r8 = k3.AbstractC4011b.f50412g
            if (r5 != r6) goto L65
            r6 = 13
            if (r9 != r6) goto L65
            r9 = r8[r9]
            goto L93
        L65:
            if (r5 != r7) goto L92
            r6 = 14
            if (r9 >= r6) goto L92
            r6 = r8[r9]
            int r2 = r2 % 5
            r7 = 8
            r8 = 1
            if (r2 == r8) goto L8b
            r8 = 11
            if (r2 == r1) goto L86
            if (r2 == r4) goto L8b
            if (r2 == r3) goto L7d
            goto L90
        L7d:
            if (r9 == r4) goto L83
            if (r9 == r7) goto L83
            if (r9 != r8) goto L90
        L83:
            int r9 = r6 + 1
            goto L93
        L86:
            if (r9 == r7) goto L83
            if (r9 != r8) goto L90
            goto L83
        L8b:
            if (r9 == r4) goto L83
            if (r9 != r7) goto L90
            goto L83
        L90:
            r9 = r6
            goto L93
        L92:
            r9 = 0
        L93:
            D2.j r1 = new D2.j
            r1.<init>(r5, r0, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.AbstractC4011b.A(C2.x):D2.j");
    }

    public static int B(int i10, byte[] bArr) {
        int i11 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i12 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i12 == 65535) {
            i12 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i11 = 4;
        }
        if (i10 == 44097) {
            i11 += 2;
        }
        return i12 + i11;
    }

    public static void C(C2.x xVar, C4012c c4012c) {
        int i10 = xVar.i(5);
        xVar.t(2);
        if (xVar.h()) {
            xVar.t(5);
        }
        if (i10 >= 7 && i10 <= 10) {
            xVar.s();
        }
        if (xVar.h()) {
            int i11 = xVar.i(3);
            if (c4012c.f50427b == -1 && i10 >= 0 && i10 <= 15 && (i11 == 0 || i11 == 1)) {
                c4012c.f50427b = i10;
            }
            if (xVar.h()) {
                U(xVar);
            }
        }
    }

    public static void D(C2.x xVar, C4012c c4012c) {
        xVar.t(2);
        boolean h6 = xVar.h();
        int i10 = xVar.i(8);
        for (int i11 = 0; i11 < i10; i11++) {
            xVar.t(2);
            if (xVar.h()) {
                xVar.t(5);
            }
            if (h6) {
                xVar.t(24);
            } else {
                if (xVar.h()) {
                    if (!xVar.h()) {
                        xVar.t(4);
                    }
                    c4012c.f50428c = xVar.i(6) + 1;
                }
                xVar.t(4);
            }
        }
        if (xVar.h()) {
            xVar.t(3);
            if (xVar.h()) {
                U(xVar);
            }
        }
    }

    public static int E(ByteBuffer byteBuffer) {
        int i10;
        byte b7;
        int i11;
        byte b8;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int position = byteBuffer.position();
        byte b10 = byteBuffer.get(position);
        if (b10 != -2) {
            if (b10 == -1) {
                i10 = (byteBuffer.get(position + 4) & 7) << 4;
                b8 = byteBuffer.get(position + 7);
            } else if (b10 != 31) {
                i10 = (byteBuffer.get(position + 4) & 1) << 6;
                b7 = byteBuffer.get(position + 5);
            } else {
                i10 = (byteBuffer.get(position + 5) & 7) << 4;
                b8 = byteBuffer.get(position + 6);
            }
            i11 = b8 & 60;
            return (((i11 >> 2) | i10) + 1) * 32;
        }
        i10 = (byteBuffer.get(position + 5) & 1) << 6;
        b7 = byteBuffer.get(position + 4);
        i11 = b7 & 252;
        return (((i11 >> 2) | i10) + 1) * 32;
    }

    public static androidx.media3.common.b F(C2.y yVar, String str, String str2, DrmInitData drmInitData) {
        String str3;
        C2.x xVar = new C2.x();
        xVar.p(yVar);
        int i10 = xVar.i(13) * 1000;
        xVar.t(3);
        int i11 = f50407b[xVar.i(2)];
        xVar.t(10);
        int i12 = f50409d[xVar.i(3)];
        if (xVar.i(1) != 0) {
            i12++;
        }
        xVar.t(3);
        int i13 = xVar.i(4);
        xVar.t(1);
        if (i13 > 0) {
            xVar.t(6);
            if (xVar.i(1) != 0) {
                i12 += 2;
            }
            xVar.t(1);
        }
        if (xVar.b() > 7) {
            xVar.t(7);
            if (xVar.i(1) != 0) {
                str3 = "audio/eac3-joc";
                xVar.c();
                yVar.M(xVar.f());
                C5387m c5387m = new C5387m();
                c5387m.f58915a = str;
                c5387m.m = z2.E.p(str3);
                c5387m.f58905E = i12;
                c5387m.f58906F = i11;
                c5387m.f58929q = drmInitData;
                c5387m.f58918d = str2;
                c5387m.f58923i = i10;
                return new androidx.media3.common.b(c5387m);
            }
        }
        str3 = "audio/eac3";
        xVar.c();
        yVar.M(xVar.f());
        C5387m c5387m2 = new C5387m();
        c5387m2.f58915a = str;
        c5387m2.m = z2.E.p(str3);
        c5387m2.f58905E = i12;
        c5387m2.f58906F = i11;
        c5387m2.f58929q = drmInitData;
        c5387m2.f58918d = str2;
        c5387m2.f58923i = i10;
        return new androidx.media3.common.b(c5387m2);
    }

    public static int G(int i10) {
        int i11;
        int i12;
        if ((i10 & (-2097152)) == -2097152 && (i11 = (i10 >>> 19) & 3) != 1 && (i12 = (i10 >>> 17) & 3) != 0) {
            int i13 = (i10 >>> 12) & 15;
            int i14 = (i10 >>> 10) & 3;
            if (i13 != 0 && i13 != 15 && i14 != 3) {
                if (i12 == 1) {
                    return i11 == 3 ? 1152 : 576;
                }
                if (i12 == 2) {
                    return 1152;
                }
                if (i12 == 3) {
                    return 384;
                }
                throw new IllegalArgumentException();
            }
        }
        return -1;
    }

    public static int H(ByteBuffer byteBuffer) {
        int i10;
        if ((byteBuffer.get(5) & 2) == 0) {
            i10 = 0;
        } else {
            byte b7 = byteBuffer.get(26);
            int i11 = 28;
            int i12 = 28;
            for (int i13 = 0; i13 < b7; i13++) {
                i12 += byteBuffer.get(i13 + 27);
            }
            byte b8 = byteBuffer.get(i12 + 26);
            for (int i14 = 0; i14 < b8; i14++) {
                i11 += byteBuffer.get(i12 + 27 + i14);
            }
            i10 = i12 + i11;
        }
        int i15 = byteBuffer.get(i10 + 26) + 27 + i10;
        return (int) ((o(byteBuffer.get(i15), byteBuffer.limit() - i15 > 1 ? byteBuffer.get(i15 + 1) : (byte) 0) * 48000) / 1000000);
    }

    public static int I(ByteBuffer byteBuffer) {
        return (int) ((o(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : (byte) 0) * 48000) / 1000000);
    }

    public static int J(int i10, ByteBuffer byteBuffer) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i10) + ((byteBuffer.get((byteBuffer.position() + i10) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int K(C2.x xVar, int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 3 && xVar.h(); i11++) {
            i10++;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 += 1 << iArr[i13];
        }
        return xVar.i(iArr[i10]) + i12;
    }

    public static z2.D L(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = (String) list.get(i10);
            String str2 = P.f2293a;
            String[] split = str.split(ContainerUtils.KEY_VALUE_DELIMITER, 2);
            if (split.length != 2) {
                AbstractC0209b.g("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(C5085a.d(new C2.y(Base64.decode(split[1], 0))));
                } catch (RuntimeException e10) {
                    AbstractC0209b.h("VorbisUtil", "Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new B3.a(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new z2.D(arrayList);
    }

    public static l0 M(byte[] bArr) {
        C2.y yVar = new C2.y(bArr);
        yVar.N(1);
        int i10 = 0;
        while (yVar.a() > 0 && yVar.j() == 255) {
            i10 += 255;
            yVar.N(1);
        }
        int z5 = yVar.z() + i10;
        int i11 = 0;
        while (yVar.a() > 0 && yVar.j() == 255) {
            i11 += 255;
            yVar.N(1);
        }
        int z6 = yVar.z() + i11;
        byte[] bArr2 = new byte[z5];
        int i12 = yVar.f2400b;
        System.arraycopy(bArr, i12, bArr2, 0, z5);
        int i13 = i12 + z5 + z6;
        int length = bArr.length - i13;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i13, bArr3, 0, length);
        return J.I(bArr2, bArr3);
    }

    public static z2.D N(o oVar, boolean z5) {
        z2.D r5 = new Zg.a(26).r(oVar, z5 ? null : C5299i.f58222c, 0);
        if (r5 == null || r5.f58760a.length == 0) {
            return null;
        }
        return r5;
    }

    public static int O(int i10, C2.y yVar) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return yVar.z() + 1;
            case 7:
                return yVar.G() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }

    public static z2.D P(o oVar, boolean z5) {
        oVar.p();
        long u6 = oVar.u();
        z2.D N4 = N(oVar, z5);
        oVar.z((int) (oVar.u() - u6));
        return N4;
    }

    public static boolean Q(o oVar, io.flutter.plugin.platform.y yVar) {
        oVar.p();
        byte[] bArr = new byte[4];
        C2.x xVar = new C2.x(4, bArr);
        oVar.b(0, 4, bArr);
        boolean h6 = xVar.h();
        int i10 = xVar.i(7);
        int i11 = xVar.i(24) + 4;
        if (i10 == 0) {
            byte[] bArr2 = new byte[38];
            oVar.readFully(bArr2, 0, 38);
            yVar.f47495b = new s(4, bArr2);
            return h6;
        }
        s sVar = (s) yVar.f47495b;
        if (sVar == null) {
            throw new IllegalArgumentException();
        }
        z2.D d7 = sVar.f50501l;
        if (i10 == 3) {
            C2.y yVar2 = new C2.y(i11);
            oVar.readFully(yVar2.f2399a, 0, i11);
            yVar.f47495b = new s(sVar.f50490a, sVar.f50491b, sVar.f50492c, sVar.f50493d, sVar.f50494e, sVar.f50496g, sVar.f50497h, sVar.f50499j, R(yVar2), sVar.f50501l);
            return h6;
        }
        if (i10 == 4) {
            C2.y yVar3 = new C2.y(i11);
            oVar.readFully(yVar3.f2399a, 0, i11);
            yVar3.N(4);
            z2.D L10 = L(Arrays.asList((String[]) T(yVar3, false, false).f47495b));
            if (d7 != null) {
                L10 = d7.b(L10);
            }
            yVar.f47495b = new s(sVar.f50490a, sVar.f50491b, sVar.f50492c, sVar.f50493d, sVar.f50494e, sVar.f50496g, sVar.f50497h, sVar.f50499j, sVar.f50500k, L10);
            return h6;
        }
        if (i10 != 6) {
            oVar.z(i11);
            return h6;
        }
        C2.y yVar4 = new C2.y(i11);
        oVar.readFully(yVar4.f2399a, 0, i11);
        yVar4.N(4);
        z2.D d8 = new z2.D(J.H(C5085a.d(yVar4)));
        if (d7 != null) {
            d8 = d7.b(d8);
        }
        yVar.f47495b = new s(sVar.f50490a, sVar.f50491b, sVar.f50492c, sVar.f50493d, sVar.f50494e, sVar.f50496g, sVar.f50497h, sVar.f50499j, sVar.f50500k, d8);
        return h6;
    }

    public static C2912h0 R(C2.y yVar) {
        yVar.N(1);
        int C9 = yVar.C();
        long j10 = yVar.f2400b + C9;
        int i10 = C9 / 18;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                break;
            }
            long t9 = yVar.t();
            if (t9 == -1) {
                jArr = Arrays.copyOf(jArr, i11);
                jArr2 = Arrays.copyOf(jArr2, i11);
                break;
            }
            jArr[i11] = t9;
            jArr2[i11] = yVar.t();
            yVar.N(2);
            i11++;
        }
        yVar.N((int) (j10 - yVar.f2400b));
        return new C2912h0(15, jArr, jArr2, false);
    }

    public static void S(o oVar) {
        C2.y yVar = new C2.y(4);
        oVar.readFully(yVar.f2399a, 0, 4);
        if (yVar.B() != 1716281667) {
            throw z2.F.a(null, "Failed to read FLAC stream marker.");
        }
    }

    public static io.flutter.plugin.platform.y T(C2.y yVar, boolean z5, boolean z6) {
        if (z5) {
            V(3, yVar, false);
        }
        yVar.x((int) yVar.q(), StandardCharsets.UTF_8);
        long q5 = yVar.q();
        String[] strArr = new String[(int) q5];
        for (int i10 = 0; i10 < q5; i10++) {
            strArr[i10] = yVar.x((int) yVar.q(), StandardCharsets.UTF_8);
        }
        if (z6 && (yVar.z() & 1) == 0) {
            throw z2.F.a(null, "framing bit expected to be set");
        }
        return new io.flutter.plugin.platform.y(17, strArr);
    }

    public static void U(C2.x xVar) {
        int i10 = xVar.i(6);
        if (i10 < 2 || i10 > 42) {
            throw z2.F.c(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(i10)));
        }
        xVar.t(i10 * 8);
    }

    public static boolean V(int i10, C2.y yVar, boolean z5) {
        if (yVar.a() < 7) {
            if (z5) {
                return false;
            }
            throw z2.F.a(null, "too short header: " + yVar.a());
        }
        if (yVar.z() != i10) {
            if (z5) {
                return false;
            }
            throw z2.F.a(null, "expected header type " + Integer.toHexString(i10));
        }
        if (yVar.z() == 118 && yVar.z() == 111 && yVar.z() == 114 && yVar.z() == 98 && yVar.z() == 105 && yVar.z() == 115) {
            return true;
        }
        if (z5) {
            return false;
        }
        throw z2.F.a(null, "expected characters 'vorbis'");
    }

    public static ArrayList a(byte[] bArr) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((q(bArr) * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static boolean b(k kVar) {
        C2.y yVar = new C2.y(4);
        kVar.l(yVar.f2399a, 0, 4, false);
        return yVar.B() == 1716281667;
    }

    public static boolean c(C2.y yVar, s sVar, int i10, C3304a c3304a) {
        long B10 = yVar.B();
        long j10 = B10 >>> 16;
        if (j10 != i10) {
            return false;
        }
        boolean z5 = (j10 & 1) == 1;
        int i11 = (int) ((B10 >> 12) & 15);
        int i12 = (int) ((B10 >> 8) & 15);
        int i13 = (int) ((B10 >> 4) & 15);
        int i14 = (int) ((B10 >> 1) & 7);
        boolean z6 = (B10 & 1) == 1;
        if (i13 <= 7) {
            if (i13 != sVar.f50496g - 1) {
                return false;
            }
        } else if (i13 > 10 || sVar.f50496g != 2) {
            return false;
        }
        if (!(i14 == 0 || i14 == sVar.f50498i) || z6) {
            return false;
        }
        try {
            long H4 = yVar.H();
            if (!z5) {
                H4 *= sVar.f50491b;
            }
            long j11 = sVar.f50499j;
            if (j11 != 0 && H4 > j11) {
                return false;
            }
            c3304a.f44676a = H4;
            int O6 = O(i11, yVar);
            long j12 = sVar.f50499j;
            boolean z10 = j12 == 0 || H4 + ((long) O6) >= j12;
            if (O6 == -1) {
                return false;
            }
            if ((!z10 && O6 < sVar.f50490a) || O6 > sVar.f50491b) {
                return false;
            }
            int i15 = sVar.f50494e;
            if (i12 != 0) {
                if (i12 <= 11) {
                    if (i12 != sVar.f50495f) {
                        return false;
                    }
                } else if (i12 != 12) {
                    if (i12 > 14) {
                        return false;
                    }
                    int G5 = yVar.G();
                    if (i12 == 14) {
                        G5 *= 10;
                    }
                    if (G5 != i15) {
                        return false;
                    }
                } else if (yVar.z() * 1000 != i15) {
                    return false;
                }
            }
            int z11 = yVar.z();
            int i16 = yVar.f2400b;
            byte[] bArr = yVar.f2399a;
            int i17 = i16 - 1;
            int i18 = 0;
            for (int i19 = yVar.f2400b; i19 < i17; i19++) {
                i18 = P.m[i18 ^ (bArr[i19] & 255)];
            }
            String str = P.f2293a;
            if (z11 != i18) {
                return false;
            }
            if (yVar.a() != 0) {
                int j13 = yVar.j();
                if ((j13 & 128) != 0) {
                    return false;
                }
                int i20 = (j13 & 126) >> 1;
                if ((i20 >= 2 && i20 <= 7) || (i20 >= 13 && i20 <= 31)) {
                    AbstractC0209b.f("Ignoring frame where first subframe has a reserved type: " + i20);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static void d(long j10, C2.y yVar, F[] fArr) {
        int i10;
        while (true) {
            if (yVar.a() <= 1) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (yVar.a() == 0) {
                    i10 = -1;
                    break;
                }
                int z5 = yVar.z();
                i11 += z5;
                if (z5 != 255) {
                    i10 = i11;
                    break;
                }
            }
            int i12 = 0;
            while (true) {
                if (yVar.a() == 0) {
                    i12 = -1;
                    break;
                }
                int z6 = yVar.z();
                i12 += z6;
                if (z6 != 255) {
                    break;
                }
            }
            int i13 = yVar.f2400b + i12;
            if (i12 == -1 || i12 > yVar.a()) {
                AbstractC0209b.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i13 = yVar.f2401c;
            } else if (i10 == 4 && i12 >= 8) {
                int z10 = yVar.z();
                int G5 = yVar.G();
                int m6 = G5 == 49 ? yVar.m() : 0;
                int z11 = yVar.z();
                if (G5 == 47) {
                    yVar.N(1);
                }
                boolean z12 = z10 == 181 && (G5 == 49 || G5 == 47) && z11 == 3;
                if (G5 == 49) {
                    z12 &= m6 == 1195456820;
                }
                if (z12) {
                    e(j10, yVar, fArr);
                }
            }
            yVar.M(i13);
        }
    }

    public static void e(long j10, C2.y yVar, F[] fArr) {
        int z5 = yVar.z();
        if ((z5 & 64) != 0) {
            yVar.N(1);
            int i10 = (z5 & 31) * 3;
            int i11 = yVar.f2400b;
            for (F f6 : fArr) {
                yVar.M(i11);
                f6.c(i10, yVar);
                P4.y.x(j10 != -9223372036854775807L);
                f6.d(j10, 1, i10, 0, null);
            }
        }
    }

    public static int f(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit() - 10;
        for (int i10 = position; i10 <= limit; i10++) {
            String str = P.f2293a;
            int i11 = byteBuffer.getInt(i10 + 4);
            if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                i11 = Integer.reverseBytes(i11);
            }
            if ((i11 & (-2)) == -126718022) {
                return i10 - position;
            }
        }
        return -1;
    }

    public static int g(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0 || i10 >= 3 || i11 < 0 || i12 >= 19) {
            return -1;
        }
        int i13 = f50407b[i10];
        if (i13 == 44100) {
            return ((i11 % 2) + f50411f[i12]) * 2;
        }
        int i14 = f50410e[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }

    public static void h(int i10, C2.y yVar) {
        yVar.J(7);
        byte[] bArr = yVar.f2399a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i10 >> 16) & 255);
        bArr[5] = (byte) ((i10 >> 8) & 255);
        bArr[6] = (byte) (i10 & 255);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int i(byte[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            r2 = -2
            r3 = 7
            r4 = 6
            r5 = 1
            r6 = 4
            if (r1 == r2) goto L4f
            r2 = -1
            if (r1 == r2) goto L3e
            r2 = 31
            if (r1 == r2) goto L26
            r1 = 5
            r1 = r7[r1]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r3]
        L20:
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r6
            r7 = r7 | r1
            int r7 = r7 + r5
            goto L5e
        L26:
            r0 = r7[r4]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 8
            r7 = r7[r1]
        L36:
            r7 = r7 & 60
            int r7 = r7 >> 2
            r7 = r7 | r0
            int r7 = r7 + r5
            r0 = r5
            goto L5e
        L3e:
            r0 = r7[r3]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 9
            r7 = r7[r1]
            goto L36
        L4f:
            r1 = r7[r6]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r4]
            goto L20
        L5e:
            if (r0 == 0) goto L64
            int r7 = r7 * 16
            int r7 = r7 / 14
        L64:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.AbstractC4011b.i(byte[]):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long j(k3.o r9, k3.s r10) {
        /*
            r9.p()
            r0 = 1
            r9.w(r0)
            byte[] r1 = new byte[r0]
            r2 = 0
            r9.b(r2, r0, r1)
            r1 = r1[r2]
            r1 = r1 & r0
            if (r1 != r0) goto L14
            r1 = r0
            goto L15
        L14:
            r1 = r2
        L15:
            r3 = 2
            r9.w(r3)
            if (r1 == 0) goto L1d
            r3 = 7
            goto L1e
        L1d:
            r3 = 6
        L1e:
            C2.y r4 = new C2.y
            r4.<init>(r3)
            byte[] r5 = r4.f2399a
            r6 = r2
        L26:
            if (r6 >= r3) goto L34
            int r7 = r3 - r6
            int r7 = r9.j(r6, r7, r5)
            r8 = -1
            if (r7 != r8) goto L32
            goto L34
        L32:
            int r6 = r6 + r7
            goto L26
        L34:
            r4.L(r6)
            r9.p()
            r5 = 0
            long r3 = r4.H()     // Catch: java.lang.NumberFormatException -> L51
            if (r1 == 0) goto L43
            goto L47
        L43:
            int r9 = r10.f50491b
            long r7 = (long) r9
            long r3 = r3 * r7
        L47:
            long r9 = r10.f50499j
            int r1 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r1 == 0) goto L53
            int r9 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r9 <= 0) goto L53
        L51:
            r0 = r2
            goto L54
        L53:
            r5 = r3
        L54:
            if (r0 == 0) goto L57
            return r5
        L57:
            r9 = 0
            z2.F r9 = z2.F.a(r9, r9)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.AbstractC4011b.j(k3.o, k3.s):long");
    }

    public static int k(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        if ((i10 & (-2097152)) != -2097152 || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i15 = f50421r[i14];
        if (i11 == 2) {
            i15 /= 2;
        } else if (i11 == 0) {
            i15 /= 4;
        }
        int i16 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f50422s[i13 - 1] : f50423t[i13 - 1]) * 12) / i15) + i16) * 4;
        }
        int i17 = i11 == 3 ? i12 == 2 ? u[i13 - 1] : f50424v[i13 - 1] : f50425w[i13 - 1];
        if (i11 == 3) {
            return Rh.C.A(i17, 144, i15, i16);
        }
        return Rh.C.A(i12 == 1 ? 72 : 144, i17, i15, i16);
    }

    public static int l(o oVar) {
        oVar.p();
        C2.y yVar = new C2.y(2);
        oVar.b(0, 2, yVar.f2399a);
        int G5 = yVar.G();
        if ((G5 >> 2) == 16382) {
            oVar.p();
            return G5;
        }
        oVar.p();
        throw z2.F.a(null, "First frame does not start with sync code.");
    }

    public static int m(int i10) {
        if (i10 == 2147385345 || i10 == -25230976 || i10 == 536864768 || i10 == -14745368) {
            return 1;
        }
        if (i10 == 1683496997 || i10 == 622876772) {
            return 2;
        }
        if (i10 == 1078008818 || i10 == -233094848) {
            return 3;
        }
        return (i10 == 1908687592 || i10 == -398277519) ? 4 : 0;
    }

    public static C2.x n(byte[] bArr) {
        byte b7 = bArr[0];
        if (b7 == Byte.MAX_VALUE || b7 == 100 || b7 == 64 || b7 == 113) {
            return new C2.x(bArr.length, bArr);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        byte b8 = copyOf[0];
        if (b8 == -2 || b8 == -1 || b8 == 37 || b8 == -14 || b8 == -24) {
            for (int i10 = 0; i10 < copyOf.length - 1; i10 += 2) {
                byte b10 = copyOf[i10];
                int i11 = i10 + 1;
                copyOf[i10] = copyOf[i11];
                copyOf[i11] = b10;
            }
        }
        C2.x xVar = new C2.x(copyOf.length, copyOf);
        if (copyOf[0] == 31) {
            C2.x xVar2 = new C2.x(copyOf.length, copyOf);
            while (xVar2.b() >= 16) {
                xVar2.t(2);
                int i12 = xVar2.i(14) & 16383;
                int min = Math.min(8 - xVar.f2393d, 14);
                int i13 = xVar.f2393d;
                int i14 = (8 - i13) - min;
                byte[] bArr2 = (byte[]) xVar.f2391b;
                int i15 = xVar.f2392c;
                byte b11 = (byte) (((65280 >> i13) | ((1 << i14) - 1)) & bArr2[i15]);
                bArr2[i15] = b11;
                int i16 = 14 - min;
                bArr2[i15] = (byte) (b11 | ((i12 >>> i16) << i14));
                int i17 = i15 + 1;
                while (i16 > 8) {
                    ((byte[]) xVar.f2391b)[i17] = (byte) (i12 >>> (i16 - 8));
                    i16 -= 8;
                    i17++;
                }
                int i18 = 8 - i16;
                byte[] bArr3 = (byte[]) xVar.f2391b;
                byte b12 = (byte) (bArr3[i17] & ((1 << i18) - 1));
                bArr3[i17] = b12;
                bArr3[i17] = (byte) (((i12 & ((1 << i16) - 1)) << i18) | b12);
                xVar.t(14);
                xVar.a();
            }
        }
        xVar.o(copyOf.length, copyOf);
        return xVar;
    }

    public static long o(byte b7, byte b8) {
        int i10;
        int i11 = b7 & 255;
        int i12 = b7 & 3;
        if (i12 != 0) {
            i10 = 2;
            if (i12 != 1 && i12 != 2) {
                i10 = b8 & 63;
            }
        } else {
            i10 = 1;
        }
        int i13 = i11 >> 3;
        return i10 * (i13 >= 16 ? 2500 << r6 : i13 >= 12 ? HwBuildEx.VersionCodes.CUR_DEVELOPMENT << (i13 & 1) : (i13 & 3) == 3 ? 60000 : HwBuildEx.VersionCodes.CUR_DEVELOPMENT << r6);
    }

    public static int p(int i10, int i11) {
        if (i10 != 1) {
            if (i10 == 3) {
                return i11 == 32 ? 4 : 0;
            }
            if (i10 != 65534) {
                return 0;
            }
        }
        String str = P.f2293a;
        return P.E(i11, ByteOrder.LITTLE_ENDIAN);
    }

    public static int q(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    public static int[] r(int i10) {
        if (i10 == 3) {
            return new int[]{0, 2, 1};
        }
        if (i10 == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i10 == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i10 == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i10 != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    public static boolean s(o oVar, int i10) {
        C2.y yVar = new C2.y(i10);
        if (oVar.l(yVar.f2399a, 0, i10, true)) {
            oVar.p();
            if (m(yVar.i()) == 1 && yVar.a() >= 10) {
                byte[] bArr = new byte[10];
                yVar.k(0, 10, bArr);
                yVar.M(0);
                int i11 = i(bArr);
                if (i11 > 0 && yVar.a() >= i11 + 4) {
                    yVar.N(i11);
                    if (m(yVar.m()) == 2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean t(long j10, long j11) {
        return j10 - j11 <= 80000;
    }

    public static androidx.media3.common.b u(C2.y yVar, String str, String str2, DrmInitData drmInitData) {
        C2.x xVar = new C2.x();
        xVar.p(yVar);
        int i10 = f50407b[xVar.i(2)];
        xVar.t(8);
        int i11 = f50409d[xVar.i(3)];
        if (xVar.i(1) != 0) {
            i11++;
        }
        int i12 = f50410e[xVar.i(5)] * 1000;
        xVar.c();
        yVar.M(xVar.f());
        C5387m c5387m = new C5387m();
        c5387m.f58915a = str;
        c5387m.m = z2.E.p("audio/ac3");
        c5387m.f58905E = i11;
        c5387m.f58906F = i10;
        c5387m.f58929q = drmInitData;
        c5387m.f58918d = str2;
        c5387m.f58922h = i12;
        c5387m.f58923i = i12;
        return new androidx.media3.common.b(c5387m);
    }

    public static int v(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f50406a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static S3.e w(C2.x xVar) {
        int g8;
        int i10;
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int g9 = xVar.g();
        xVar.t(40);
        boolean z5 = xVar.i(5) > 10;
        xVar.q(g9);
        int[] iArr = f50409d;
        int[] iArr2 = f50407b;
        if (z5) {
            xVar.t(16);
            int i22 = xVar.i(2);
            if (i22 == 0) {
                r8 = 0;
            } else if (i22 == 1) {
                r8 = 1;
            } else if (i22 == 2) {
                r8 = 2;
            }
            xVar.t(3);
            g8 = (xVar.i(11) + 1) * 2;
            int i23 = xVar.i(2);
            if (i23 == 3) {
                i16 = f50408c[xVar.i(2)];
                i15 = 3;
                i17 = 6;
            } else {
                i15 = xVar.i(2);
                int i24 = f50406a[i15];
                i16 = iArr2[i23];
                i17 = i24;
            }
            i12 = i17 * 256;
            int i25 = (g8 * i16) / (i17 * 32);
            int i26 = xVar.i(3);
            boolean h6 = xVar.h();
            i11 = iArr[i26] + (h6 ? 1 : 0);
            xVar.t(10);
            if (xVar.h()) {
                xVar.t(8);
            }
            if (i26 == 0) {
                xVar.t(5);
                if (xVar.h()) {
                    xVar.t(8);
                }
            }
            if (r8 == 1 && xVar.h()) {
                xVar.t(16);
            }
            if (xVar.h()) {
                if (i26 > 2) {
                    xVar.t(2);
                }
                if ((i26 & 1) == 0 || i26 <= 2) {
                    i19 = 6;
                } else {
                    i19 = 6;
                    xVar.t(6);
                }
                if ((i26 & 4) != 0) {
                    xVar.t(i19);
                }
                if (h6 && xVar.h()) {
                    xVar.t(5);
                }
                if (r8 == 0) {
                    if (xVar.h()) {
                        i20 = 6;
                        xVar.t(6);
                    } else {
                        i20 = 6;
                    }
                    if (i26 == 0 && xVar.h()) {
                        xVar.t(i20);
                    }
                    if (xVar.h()) {
                        xVar.t(i20);
                    }
                    int i27 = xVar.i(2);
                    if (i27 == 1) {
                        xVar.t(5);
                        i21 = 2;
                    } else {
                        if (i27 == 2) {
                            xVar.t(12);
                        } else if (i27 == 3) {
                            int i28 = xVar.i(5);
                            if (xVar.h()) {
                                xVar.t(5);
                                if (xVar.h()) {
                                    xVar.t(4);
                                }
                                if (xVar.h()) {
                                    xVar.t(4);
                                }
                                if (xVar.h()) {
                                    xVar.t(4);
                                }
                                if (xVar.h()) {
                                    xVar.t(4);
                                }
                                if (xVar.h()) {
                                    xVar.t(4);
                                }
                                if (xVar.h()) {
                                    xVar.t(4);
                                }
                                if (xVar.h()) {
                                    xVar.t(4);
                                }
                                if (xVar.h()) {
                                    if (xVar.h()) {
                                        xVar.t(4);
                                    }
                                    if (xVar.h()) {
                                        xVar.t(4);
                                    }
                                }
                            }
                            if (xVar.h()) {
                                xVar.t(5);
                                if (xVar.h()) {
                                    xVar.t(7);
                                    if (xVar.h()) {
                                        xVar.t(8);
                                        i21 = 2;
                                        xVar.t((i28 + i21) * 8);
                                        xVar.c();
                                    }
                                }
                            }
                            i21 = 2;
                            xVar.t((i28 + i21) * 8);
                            xVar.c();
                        }
                        i21 = 2;
                    }
                    if (i26 < i21) {
                        if (xVar.h()) {
                            xVar.t(14);
                        }
                        if (i26 == 0 && xVar.h()) {
                            xVar.t(14);
                        }
                    }
                    if (xVar.h()) {
                        if (i15 == 0) {
                            xVar.t(5);
                        } else {
                            for (int i29 = 0; i29 < i17; i29++) {
                                if (xVar.h()) {
                                    xVar.t(5);
                                }
                            }
                        }
                    }
                }
            }
            if (xVar.h()) {
                xVar.t(5);
                if (i26 == 2) {
                    xVar.t(4);
                }
                if (i26 >= 6) {
                    xVar.t(2);
                }
                if (xVar.h()) {
                    xVar.t(8);
                }
                if (i26 == 0 && xVar.h()) {
                    xVar.t(8);
                }
                if (i23 < 3) {
                    xVar.s();
                }
            }
            if (r8 == 0 && i15 != 3) {
                xVar.s();
            }
            if (r8 == 2 && (i15 == 3 || xVar.h())) {
                i18 = 6;
                xVar.t(6);
            } else {
                i18 = 6;
            }
            str = (xVar.h() && xVar.i(i18) == 1 && xVar.i(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i14 = i16;
            i13 = i25;
        } else {
            xVar.t(32);
            int i30 = xVar.i(2);
            String str2 = i30 == 3 ? null : "audio/ac3";
            int i31 = xVar.i(6);
            int i32 = f50410e[i31 / 2] * 1000;
            g8 = g(i30, i31);
            xVar.t(8);
            int i33 = xVar.i(3);
            if ((i33 & 1) == 0 || i33 == 1) {
                i10 = 2;
            } else {
                i10 = 2;
                xVar.t(2);
            }
            if ((i33 & 4) != 0) {
                xVar.t(i10);
            }
            if (i33 == i10) {
                xVar.t(i10);
            }
            r8 = i30 < 3 ? iArr2[i30] : -1;
            i11 = iArr[i33] + (xVar.h() ? 1 : 0);
            i12 = 1536;
            str = str2;
            i13 = i32;
            i14 = r8;
        }
        return new S3.e(str, i11, i14, g8, i12, i13);
    }

    public static int x(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b7 = bArr[4];
        return g((b7 & 192) >> 6, b7 & 63);
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x012c, code lost:
    
        if (r14 == 2) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x037f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.media3.common.b y(C2.y r20, java.lang.String r21, java.lang.String r22, androidx.media3.common.DrmInitData r23) {
        /*
            Method dump skipped, instructions count: 958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.AbstractC4011b.y(C2.y, java.lang.String, java.lang.String, androidx.media3.common.DrmInitData):androidx.media3.common.b");
    }

    public static int z(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int position = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(position);
        return A(new C2.x(16, bArr)).f3178c;
    }
}
