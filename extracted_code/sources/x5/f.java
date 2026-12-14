package x5;

import F2.v;
import F2.y;
import Vl.C1012c;
import Vl.C1015f;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import b2.C1439b;
import b2.InterfaceC1440c;
import com.google.android.gms.internal.measurement.C2226l1;
import com.google.android.gms.internal.measurement.C2246n1;
import com.google.android.gms.internal.measurement.C2325v1;
import com.google.android.gms.internal.measurement.X1;
import com.google.android.gms.internal.measurement.Z1;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import g3.o;
import io.sentry.L0;
import io.sentry.SentryOptions;
import io.sentry.metrics.IMetricsBatchProcessorFactory;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import k2.C4008h;
import kotlin.jvm.internal.Intrinsics;
import nc.AbstractC4427z;
import nc.InterfaceC4410q;
import t2.InterfaceC4844b;
import z2.F;

/* loaded from: classes.dex */
public final class f implements Md.a, Xd.a, InterfaceC4844b, InterfaceC1440c, IMetricsBatchProcessorFactory, InterfaceC4410q {

    /* renamed from: b, reason: collision with root package name */
    public static f f57415b;

    /* renamed from: c, reason: collision with root package name */
    public static f f57416c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f f57417d = new f(15);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f f57418e = new f(16);

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f f57419f = new f(17);

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f f57420g = new f(18);

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ f f57421h = new f(19);

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ f f57422i = new f(20);

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ f f57423j = new f(21);

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ f f57424k = new f(22);

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ f f57425l = new f(23);
    public static final /* synthetic */ f m = new f(24);
    public static final /* synthetic */ f n = new f(25);

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ f f57426o = new f(26);

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ f f57427p = new f(27);

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ f f57428q = new f(28);

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ f f57429r = new f(29);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57430a;

    public /* synthetic */ f(int i10) {
        this.f57430a = i10;
    }

    public static final void c(C1015f c1015f, long j10, boolean z5) {
        ReentrantLock reentrantLock = C1015f.f17144h;
        if (C1015f.f17148l == null) {
            C1015f.f17148l = new C1015f();
            C1012c c1012c = new C1012c("Okio Watchdog");
            c1012c.setDaemon(true);
            c1012c.start();
        }
        long nanoTime = System.nanoTime();
        if (j10 != 0 && z5) {
            c1015f.f17151g = Math.min(j10, c1015f.c() - nanoTime) + nanoTime;
        } else if (j10 != 0) {
            c1015f.f17151g = j10 + nanoTime;
        } else {
            if (!z5) {
                throw new AssertionError();
            }
            c1015f.f17151g = c1015f.c();
        }
        long j11 = c1015f.f17151g - nanoTime;
        C1015f c1015f2 = C1015f.f17148l;
        Intrinsics.checkNotNull(c1015f2);
        while (true) {
            C1015f c1015f3 = c1015f2.f17150f;
            if (c1015f3 == null) {
                break;
            }
            Intrinsics.checkNotNull(c1015f3);
            if (j11 < c1015f3.f17151g - nanoTime) {
                break;
            }
            c1015f2 = c1015f2.f17150f;
            Intrinsics.checkNotNull(c1015f2);
        }
        c1015f.f17150f = c1015f2.f17150f;
        c1015f2.f17150f = c1015f;
        if (c1015f2 == C1015f.f17148l) {
            C1015f.f17145i.signal();
        }
    }

    public static C1015f d() {
        C1015f c1015f = C1015f.f17148l;
        Intrinsics.checkNotNull(c1015f);
        C1015f c1015f2 = c1015f.f17150f;
        if (c1015f2 == null) {
            long nanoTime = System.nanoTime();
            C1015f.f17145i.await(C1015f.f17146j, TimeUnit.MILLISECONDS);
            C1015f c1015f3 = C1015f.f17148l;
            Intrinsics.checkNotNull(c1015f3);
            if (c1015f3.f17150f != null || System.nanoTime() - nanoTime < C1015f.f17147k) {
                return null;
            }
            return C1015f.f17148l;
        }
        long nanoTime2 = c1015f2.f17151g - System.nanoTime();
        if (nanoTime2 > 0) {
            C1015f.f17145i.await(nanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        C1015f c1015f4 = C1015f.f17148l;
        Intrinsics.checkNotNull(c1015f4);
        c1015f4.f17150f = c1015f2.f17150f;
        c1015f2.f17150f = null;
        c1015f2.f17149e = 2;
        return c1015f2;
    }

    public static void e(C4008h c4008h, C4008h c4008h2) {
        for (String str : Arrays.asList("ImageDescription", "Make", "Model", "Software", "DateTime", "Artist", "Copyright", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "ISOSpeedRatings", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ExifVersion", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "FocalLength", "MakerNote", "UserComment", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "FlashpixVersion", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "Orientation")) {
            if (c4008h.b(str) != null) {
                c4008h2.E(str, c4008h.b(str));
            }
        }
        c4008h2.A();
    }

    public static S3.f f(g3.h hVar, C3.h hVar2) {
        IOException iOException = (IOException) hVar2.f2541c;
        if (!(iOException instanceof y)) {
            return null;
        }
        int i10 = ((y) iOException).f4887c;
        if (i10 != 403 && i10 != 404 && i10 != 410 && i10 != 416 && i10 != 500 && i10 != 503) {
            return null;
        }
        if (hVar.a(1)) {
            return new S3.f(1, 2, 300000L);
        }
        if (hVar.a(2)) {
            return new S3.f(2, 2, 60000L);
        }
        return null;
    }

    public static long i(C3.h hVar) {
        for (Throwable th2 = (IOException) hVar.f2541c; th2 != null; th2 = th2.getCause()) {
            if ((th2 instanceof F) || (th2 instanceof FileNotFoundException) || (th2 instanceof v) || (th2 instanceof o)) {
                return -9223372036854775807L;
            }
            if ((th2 instanceof F2.i) && ((F2.i) th2).f4826a == 2008) {
                return -9223372036854775807L;
            }
        }
        return Math.min((hVar.f2540b - 1) * 1000, 5000);
    }

    @Override // io.sentry.metrics.IMetricsBatchProcessorFactory
    /* renamed from: a */
    public io.sentry.metrics.a mo57a(SentryOptions sentryOptions, L0 l02) {
        return new vd.l(sentryOptions, l02);
    }

    @Override // nc.InterfaceC4410q
    public Object b() {
        switch (this.f57430a) {
            case 15:
                return new Boolean(C2325v1.a());
            case 16:
                List list = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(14, "measurement.edpb.events_cached_in_no_data_mode", "_f,_v,_cmp").get();
            case 17:
                List list2 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(72, 50000L, "measurement.upload.max_public_events_per_day").get()).longValue());
            case 18:
                List list3 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(16, "measurement.sgtm.google_signal.url", "https://app-measurement.com/s/d").get();
            case 19:
                List list4 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(52, 21600000L, "measurement.sgtm.upload.retry_max_wait").get();
            case 20:
                List list5 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(46, 5L, "measurement.sgtm.upload.batches_retrieval_limit").get()).longValue());
            case 21:
                List list6 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(5, 86400000L, "measurement.config.cache_time").get();
            case 22:
                List list7 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(9, 1000L, "measurement.upload.debug_upload_interval").get();
            case 23:
                List list8 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(64, 15000L, "measurement.upload.initial_upload_delay_time").get();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                List list9 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(15, 605000L, "measurement.upload.google_signal_max_queue_time").get();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                List list10 = AbstractC4427z.f52944a;
                X1.f30074b.get();
                return (Boolean) Z1.f30114a.k0(0, "measurement.test.boolean_flag", false).get();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                List list11 = AbstractC4427z.f52944a;
                X1.f30074b.get();
                return Integer.valueOf((int) ((Long) Z1.f30114a.l0(3, -2L, "measurement.test.int_flag").get()).longValue());
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                List list12 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(3, 100L, "measurement.max_bundles_per_iteration").get()).longValue());
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                List list13 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(18, 1L, "measurement.dma_consent.max_daily_dcu_realtime_events").get()).longValue());
            default:
                List list14 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(32, "measurement.rb.attribution.app_allowlist", "").get();
        }
    }

    @Override // b2.InterfaceC1440c
    public Object g(C1439b c1439b) {
        throw c1439b;
    }

    public int h(int i10) {
        return i10 == 7 ? 6 : 3;
    }

    @Override // Md.a
    public void v(Bundle bundle) {
        Log.isLoggable("FirebaseCrashlytics", 3);
    }

    @Override // Xd.a
    public StackTraceElement[] x(StackTraceElement[] stackTraceElementArr) {
        int i10;
        HashMap hashMap = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i11 = 0;
        int i12 = 0;
        int i13 = 1;
        while (i11 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i11];
            Integer num = (Integer) hashMap.get(stackTraceElement);
            if (num != null) {
                int intValue = num.intValue();
                int i14 = i11 - intValue;
                if (i11 + i14 <= stackTraceElementArr.length) {
                    for (int i15 = 0; i15 < i14; i15++) {
                        if (stackTraceElementArr[intValue + i15].equals(stackTraceElementArr[i11 + i15])) {
                        }
                    }
                    int intValue2 = i11 - num.intValue();
                    if (i13 < 10) {
                        System.arraycopy(stackTraceElementArr, i11, stackTraceElementArr2, i12, intValue2);
                        i12 += intValue2;
                        i13++;
                    }
                    i10 = (intValue2 - 1) + i11;
                    hashMap.put(stackTraceElement, Integer.valueOf(i11));
                    i11 = i10 + 1;
                }
            }
            stackTraceElementArr2[i12] = stackTraceElementArr[i11];
            i12++;
            i13 = 1;
            i10 = i11;
            hashMap.put(stackTraceElement, Integer.valueOf(i11));
            i11 = i10 + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i12];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i12);
        return i12 < stackTraceElementArr.length ? stackTraceElementArr3 : stackTraceElementArr;
    }

    public f() {
        this.f57430a = 2;
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        new E6.v(18);
    }

    public f(Context context) {
        this.f57430a = 1;
    }
}
