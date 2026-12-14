package T2;

import C2.AbstractC0209b;
import C2.AbstractC0211d;
import C2.P;
import I2.C0487e;
import Rh.C;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.Objects;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import z2.C5382h;
import z2.E;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final String f15548a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15549b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15550c;

    /* renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f15551d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f15552e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f15553f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f15554g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f15555h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f15556i;

    /* renamed from: j, reason: collision with root package name */
    public int f15557j;

    /* renamed from: k, reason: collision with root package name */
    public int f15558k;

    /* renamed from: l, reason: collision with root package name */
    public float f15559l;

    public o(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z5, boolean z6, boolean z10, boolean z11, boolean z12, boolean z13) {
        str.getClass();
        this.f15548a = str;
        this.f15549b = str2;
        this.f15550c = str3;
        this.f15551d = codecCapabilities;
        this.f15554g = z5;
        this.f15552e = z11;
        this.f15553f = z12;
        this.f15555h = z13;
        this.f15556i = E.o(str2);
        this.f15559l = -3.4028235E38f;
        this.f15557j = -1;
        this.f15558k = -1;
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d7) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(P.g(i10, widthAlignment) * widthAlignment, P.g(i11, heightAlignment) * heightAlignment);
        int i12 = point.x;
        int i13 = point.y;
        if (d7 == -1.0d || d7 < 1.0d) {
            return videoCapabilities.isSizeSupported(i12, i13);
        }
        double floor = Math.floor(d7);
        if (!videoCapabilities.areSizeAndRateSupported(i12, i13, floor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i12, i13);
        return achievableFrameRatesFor == null || floor <= achievableFrameRatesFor.getUpper().doubleValue();
    }

    public static o i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z5, boolean z6, boolean z10, boolean z11) {
        boolean z12;
        String str4;
        String str5;
        MediaCodecInfo.CodecCapabilities codecCapabilities2;
        boolean z13;
        boolean z14;
        boolean z15;
        String str6;
        boolean z16 = codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback");
        if (codecCapabilities != null) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        boolean z17 = z11 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback"));
        if (Build.VERSION.SDK_INT >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface")) {
            String str7 = Build.MANUFACTURER;
            if (!str7.equals("Xiaomi") && !str7.equals("OPPO") && !str7.equals("realme") && !str7.equals("motorola") && !str7.equals("LENOVO")) {
                z12 = true;
                str6 = str;
                str5 = str3;
                codecCapabilities2 = codecCapabilities;
                z13 = z5;
                z14 = z6;
                z15 = z10;
                str4 = str2;
                return new o(str6, str4, str5, codecCapabilities2, z13, z14, z15, z16, z17, z12);
            }
        }
        z12 = false;
        str4 = str2;
        str5 = str3;
        codecCapabilities2 = codecCapabilities;
        z13 = z5;
        z14 = z6;
        z15 = z10;
        str6 = str;
        return new o(str6, str4, str5, codecCapabilities2, z13, z14, z15, z16, z17, z12);
    }

    public final C0487e b(androidx.media3.common.b bVar, androidx.media3.common.b bVar2) {
        androidx.media3.common.b bVar3;
        androidx.media3.common.b bVar4;
        int i10;
        String str = bVar.n;
        C5382h c5382h = bVar.f21784D;
        String str2 = bVar2.n;
        C5382h c5382h2 = bVar2.f21784D;
        int i11 = !Objects.equals(str, str2) ? 8 : 0;
        if (this.f15556i) {
            if (bVar.f21819z != bVar2.f21819z) {
                i11 |= 1024;
            }
            boolean z5 = (bVar.u == bVar2.u && bVar.f21815v == bVar2.f21815v) ? false : true;
            if (!this.f15552e && z5) {
                i11 |= 512;
            }
            if ((!C5382h.e(c5382h) || !C5382h.e(c5382h2)) && !Objects.equals(c5382h, c5382h2)) {
                i11 |= 2048;
            }
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f15548a) && !bVar.b(bVar2)) {
                i11 |= 2;
            }
            int i12 = bVar.f21816w;
            if (i12 != -1 && (i10 = bVar.f21817x) != -1 && i12 == bVar2.f21816w && i10 == bVar2.f21817x && z5) {
                i11 |= 2;
            }
            if (i11 == 0 && Objects.equals(bVar2.n, "video/dolby-vision")) {
                Pair c2 = AbstractC0211d.c(bVar);
                Pair c4 = AbstractC0211d.c(bVar2);
                if (c2 == null || c4 == null || !((Integer) c2.first).equals(c4.first)) {
                    i11 |= 2;
                }
            }
            if (i11 == 0) {
                return new C0487e(this.f15548a, bVar, bVar2, bVar.b(bVar2) ? 3 : 2, 0);
            }
            bVar3 = bVar;
            bVar4 = bVar2;
        } else {
            bVar3 = bVar;
            bVar4 = bVar2;
            if (bVar3.f21786F != bVar4.f21786F) {
                i11 |= 4096;
            }
            if (bVar3.f21787G != bVar4.f21787G) {
                i11 |= JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
            }
            if (bVar3.f21788H != bVar4.f21788H) {
                i11 |= 16384;
            }
            String str3 = this.f15549b;
            if (i11 == 0 && (str3.equals("audio/mp4a-latm") || str3.equals("audio/ac4"))) {
                Pair c10 = AbstractC0211d.c(bVar3);
                Pair c11 = AbstractC0211d.c(bVar4);
                if (c10 != null && c11 != null) {
                    int intValue = ((Integer) c10.first).intValue();
                    int intValue2 = ((Integer) c11.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new C0487e(this.f15548a, bVar3, bVar4, 3, 0);
                    }
                    if (str3.equals("audio/ac4") && c10.equals(c11)) {
                        return new C0487e(this.f15548a, bVar3, bVar4, 3, 0);
                    }
                }
            }
            if (i11 == 0 && (str3.equals("audio/eac3-joc") || str3.equals("audio/eac3"))) {
                return new C0487e(this.f15548a, bVar3, bVar4, 3, 0);
            }
            if (!bVar3.b(bVar4)) {
                i11 |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i11 |= 2;
            }
            if (i11 == 0) {
                return new C0487e(this.f15548a, bVar3, bVar4, 1, 0);
            }
        }
        return new C0487e(this.f15548a, bVar3, bVar4, 0, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(android.content.Context r19, androidx.media3.common.b r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T2.o.c(android.content.Context, androidx.media3.common.b, boolean):boolean");
    }

    public final boolean d(androidx.media3.common.b bVar) {
        return (Objects.equals(bVar.n, "audio/flac") && bVar.f21788H == 22 && Build.VERSION.SDK_INT < 34 && this.f15548a.equals("c2.android.flac.decoder")) ? false : true;
    }

    public final boolean e(Context context, androidx.media3.common.b bVar) {
        int i10;
        String str = bVar.n;
        String str2 = this.f15549b;
        if ((!str2.equals(str) && !str2.equals(x.c(bVar))) || !c(context, bVar, true) || !d(bVar)) {
            return false;
        }
        if (this.f15556i) {
            int i11 = bVar.u;
            if (i11 > 0 && (i10 = bVar.f21815v) > 0) {
                return g(bVar.f21818y, i11, i10);
            }
        } else {
            int i12 = bVar.f21787G;
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f15551d;
            if (i12 != -1) {
                if (codecCapabilities == null) {
                    h("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    h("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i12)) {
                    h("sampleRate.support, " + i12);
                    return false;
                }
            }
            int i13 = bVar.f21786F;
            if (i13 != -1) {
                if (codecCapabilities == null) {
                    h("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    h("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2)) {
                    int i14 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
                    AbstractC0209b.g("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.f15548a + ", [" + maxInputChannelCount + " to " + i14 + "]");
                    maxInputChannelCount = i14;
                }
                if (maxInputChannelCount < i13) {
                    h("channelCount.support, " + i13);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean f(androidx.media3.common.b bVar) {
        if (this.f15556i) {
            return this.f15552e;
        }
        Pair c2 = AbstractC0211d.c(bVar);
        return c2 != null && ((Integer) c2.first).intValue() == 42;
    }

    public final boolean g(double d7, int i10, int i11) {
        Boolean bool;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f15551d;
        if (codecCapabilities == null) {
            h("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            h("sizeAndRate.vCaps");
            return false;
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 29) {
            int b7 = (i12 < 29 || ((bool = K0.c.f8783a) != null && bool.booleanValue())) ? 0 : F1.b.b(videoCapabilities, i10, i11, d7);
            if (b7 != 2) {
                if (b7 == 1) {
                    StringBuilder k10 = j0.f.k(i10, i11, "sizeAndRate.cover, ", Param.f34045X, "@");
                    k10.append(d7);
                    h(k10.toString());
                    return false;
                }
            }
            return true;
        }
        if (!a(videoCapabilities, i10, i11, d7)) {
            if (i10 < i11) {
                String str = this.f15548a;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && a(videoCapabilities, i11, i10, d7)) {
                    StringBuilder k11 = j0.f.k(i10, i11, "sizeAndRate.rotated, ", Param.f34045X, "@");
                    k11.append(d7);
                    StringBuilder p10 = j0.f.p("AssumedSupport [", k11.toString(), "] [", str, ", ");
                    p10.append(this.f15549b);
                    p10.append("] [");
                    p10.append(P.f2293a);
                    p10.append("]");
                    AbstractC0209b.b(p10.toString());
                    return true;
                }
            }
            StringBuilder k12 = j0.f.k(i10, i11, "sizeAndRate.support, ", Param.f34045X, "@");
            k12.append(d7);
            h(k12.toString());
            return false;
        }
        return true;
    }

    public final void h(String str) {
        StringBuilder v10 = C.v("NoSupport [", str, "] [");
        v10.append(this.f15548a);
        v10.append(", ");
        v10.append(this.f15549b);
        v10.append("] [");
        v10.append(P.f2293a);
        v10.append("]");
        AbstractC0209b.b(v10.toString());
    }

    public final String toString() {
        return this.f15548a;
    }
}
