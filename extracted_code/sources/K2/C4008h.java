package k2;

import Rh.C;
import Rj.J;
import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.deliveryhero.perseus.common.PerseusRetrofitBuilder;
import com.google.android.gms.location.LocationRequest;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* renamed from: k2.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4008h {

    /* renamed from: A, reason: collision with root package name */
    public static final byte[] f50330A;

    /* renamed from: B, reason: collision with root package name */
    public static final byte[] f50331B;

    /* renamed from: C, reason: collision with root package name */
    public static final byte[] f50332C;

    /* renamed from: D, reason: collision with root package name */
    public static final byte[] f50333D;

    /* renamed from: E, reason: collision with root package name */
    public static final byte[] f50334E;

    /* renamed from: F, reason: collision with root package name */
    public static final byte[] f50335F;

    /* renamed from: G, reason: collision with root package name */
    public static final byte[] f50336G;

    /* renamed from: H, reason: collision with root package name */
    public static final byte[] f50337H;

    /* renamed from: I, reason: collision with root package name */
    public static final byte[] f50338I;

    /* renamed from: J, reason: collision with root package name */
    public static final byte[] f50339J;

    /* renamed from: K, reason: collision with root package name */
    public static final byte[] f50340K;

    /* renamed from: L, reason: collision with root package name */
    public static final byte[] f50341L;

    /* renamed from: M, reason: collision with root package name */
    public static final byte[] f50342M;

    /* renamed from: N, reason: collision with root package name */
    public static final byte[] f50343N;

    /* renamed from: O, reason: collision with root package name */
    public static final byte[] f50344O;

    /* renamed from: P, reason: collision with root package name */
    public static final byte[] f50345P;

    /* renamed from: Q, reason: collision with root package name */
    public static final byte[] f50346Q;

    /* renamed from: R, reason: collision with root package name */
    public static final String[] f50347R;

    /* renamed from: S, reason: collision with root package name */
    public static final int[] f50348S;

    /* renamed from: T, reason: collision with root package name */
    public static final byte[] f50349T;

    /* renamed from: U, reason: collision with root package name */
    public static final C4005e f50350U;

    /* renamed from: V, reason: collision with root package name */
    public static final C4005e[][] f50351V;

    /* renamed from: W, reason: collision with root package name */
    public static final C4005e[] f50352W;

    /* renamed from: X, reason: collision with root package name */
    public static final HashMap[] f50353X;

    /* renamed from: Y, reason: collision with root package name */
    public static final HashMap[] f50354Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final Set f50355Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final HashMap f50356a0;
    public static final Charset b0;
    public static final byte[] c0;

    /* renamed from: d0, reason: collision with root package name */
    public static final byte[] f50357d0;

    /* renamed from: e0, reason: collision with root package name */
    public static final Pattern f50358e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final Pattern f50359f0;

    /* renamed from: g0, reason: collision with root package name */
    public static final Pattern f50360g0;

    /* renamed from: v, reason: collision with root package name */
    public static final boolean f50361v = Log.isLoggable("ExifInterface", 3);

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f50362w;

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f50363x;

    /* renamed from: y, reason: collision with root package name */
    public static final byte[] f50364y;

    /* renamed from: z, reason: collision with root package name */
    public static final byte[] f50365z;

    /* renamed from: a, reason: collision with root package name */
    public final String f50366a;

    /* renamed from: b, reason: collision with root package name */
    public final FileDescriptor f50367b;

    /* renamed from: c, reason: collision with root package name */
    public final AssetManager.AssetInputStream f50368c;

    /* renamed from: d, reason: collision with root package name */
    public int f50369d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f50370e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap[] f50371f;

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f50372g;

    /* renamed from: h, reason: collision with root package name */
    public ByteOrder f50373h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f50374i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f50375j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f50376k;

    /* renamed from: l, reason: collision with root package name */
    public int f50377l;
    public int m;
    public byte[] n;

    /* renamed from: o, reason: collision with root package name */
    public int f50378o;

    /* renamed from: p, reason: collision with root package name */
    public int f50379p;

    /* renamed from: q, reason: collision with root package name */
    public int f50380q;

    /* renamed from: r, reason: collision with root package name */
    public int f50381r;

    /* renamed from: s, reason: collision with root package name */
    public int f50382s;

    /* renamed from: t, reason: collision with root package name */
    public C4004d f50383t;
    public boolean u;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        f50362w = new int[]{8, 8, 8};
        f50363x = new int[]{8};
        f50364y = new byte[]{-1, -40, -1};
        f50365z = new byte[]{102, 116, 121, 112};
        f50330A = new byte[]{109, 105, 102, 49};
        f50331B = new byte[]{104, 101, 105, 99};
        f50332C = new byte[]{97, 118, 105, 102};
        f50333D = new byte[]{97, 118, 105, 115};
        f50334E = new byte[]{79, 76, 89, 77, 80, 0};
        f50335F = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        f50336G = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        f50337H = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
        f50338I = new byte[]{82, 73, 70, 70};
        f50339J = new byte[]{87, 69, 66, 80};
        f50340K = new byte[]{69, 88, 73, 70};
        f50341L = new byte[]{-99, 1, 42};
        f50342M = "VP8X".getBytes(Charset.defaultCharset());
        f50343N = "VP8L".getBytes(Charset.defaultCharset());
        f50344O = "VP8 ".getBytes(Charset.defaultCharset());
        f50345P = "ANIM".getBytes(Charset.defaultCharset());
        f50346Q = "ANMF".getBytes(Charset.defaultCharset());
        f50347R = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f50348S = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f50349T = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        C4005e[] c4005eArr = {new C4005e("NewSubfileType", 254, 4), new C4005e("SubfileType", 255, 4), new C4005e("ImageWidth", 256, 3, 4), new C4005e("ImageLength", 257, 3, 4), new C4005e("BitsPerSample", 258, 3), new C4005e("Compression", 259, 3), new C4005e("PhotometricInterpretation", 262, 3), new C4005e("ImageDescription", 270, 2), new C4005e("Make", 271, 2), new C4005e("Model", 272, 2), new C4005e("StripOffsets", 273, 3, 4), new C4005e("Orientation", 274, 3), new C4005e("SamplesPerPixel", 277, 3), new C4005e("RowsPerStrip", 278, 3, 4), new C4005e("StripByteCounts", 279, 3, 4), new C4005e("XResolution", 282, 5), new C4005e("YResolution", 283, 5), new C4005e("PlanarConfiguration", 284, 3), new C4005e("ResolutionUnit", 296, 3), new C4005e("TransferFunction", 301, 3), new C4005e("Software", 305, 2), new C4005e("DateTime", 306, 2), new C4005e("Artist", 315, 2), new C4005e("WhitePoint", 318, 5), new C4005e("PrimaryChromaticities", 319, 5), new C4005e("SubIFDPointer", 330, 4), new C4005e("JPEGInterchangeFormat", 513, 4), new C4005e("JPEGInterchangeFormatLength", 514, 4), new C4005e("YCbCrCoefficients", 529, 5), new C4005e("YCbCrSubSampling", 530, 3), new C4005e("YCbCrPositioning", 531, 3), new C4005e("ReferenceBlackWhite", 532, 5), new C4005e("Copyright", 33432, 2), new C4005e("ExifIFDPointer", 34665, 4), new C4005e("GPSInfoIFDPointer", 34853, 4), new C4005e("SensorTopBorder", 4, 4), new C4005e("SensorLeftBorder", 5, 4), new C4005e("SensorBottomBorder", 6, 4), new C4005e("SensorRightBorder", 7, 4), new C4005e("ISO", 23, 3), new C4005e("JpgFromRaw", 46, 7), new C4005e("Xmp", 700, 1)};
        C4005e[] c4005eArr2 = {new C4005e("ExposureTime", 33434, 5), new C4005e("FNumber", 33437, 5), new C4005e("ExposureProgram", 34850, 3), new C4005e("SpectralSensitivity", 34852, 2), new C4005e("PhotographicSensitivity", 34855, 3), new C4005e("OECF", 34856, 7), new C4005e("SensitivityType", 34864, 3), new C4005e("StandardOutputSensitivity", 34865, 4), new C4005e("RecommendedExposureIndex", 34866, 4), new C4005e("ISOSpeed", 34867, 4), new C4005e("ISOSpeedLatitudeyyy", 34868, 4), new C4005e("ISOSpeedLatitudezzz", 34869, 4), new C4005e("ExifVersion", 36864, 2), new C4005e("DateTimeOriginal", 36867, 2), new C4005e("DateTimeDigitized", 36868, 2), new C4005e("OffsetTime", 36880, 2), new C4005e("OffsetTimeOriginal", 36881, 2), new C4005e("OffsetTimeDigitized", 36882, 2), new C4005e("ComponentsConfiguration", 37121, 7), new C4005e("CompressedBitsPerPixel", 37122, 5), new C4005e("ShutterSpeedValue", 37377, 10), new C4005e("ApertureValue", 37378, 5), new C4005e("BrightnessValue", 37379, 10), new C4005e("ExposureBiasValue", 37380, 10), new C4005e("MaxApertureValue", 37381, 5), new C4005e("SubjectDistance", 37382, 5), new C4005e("MeteringMode", 37383, 3), new C4005e("LightSource", 37384, 3), new C4005e("Flash", 37385, 3), new C4005e("FocalLength", 37386, 5), new C4005e("SubjectArea", 37396, 3), new C4005e("MakerNote", 37500, 7), new C4005e("UserComment", 37510, 7), new C4005e("SubSecTime", 37520, 2), new C4005e("SubSecTimeOriginal", 37521, 2), new C4005e("SubSecTimeDigitized", 37522, 2), new C4005e("FlashpixVersion", 40960, 7), new C4005e("ColorSpace", 40961, 3), new C4005e("PixelXDimension", 40962, 3, 4), new C4005e("PixelYDimension", 40963, 3, 4), new C4005e("RelatedSoundFile", 40964, 2), new C4005e("InteroperabilityIFDPointer", 40965, 4), new C4005e("FlashEnergy", 41483, 5), new C4005e("SpatialFrequencyResponse", 41484, 7), new C4005e("FocalPlaneXResolution", 41486, 5), new C4005e("FocalPlaneYResolution", 41487, 5), new C4005e("FocalPlaneResolutionUnit", 41488, 3), new C4005e("SubjectLocation", 41492, 3), new C4005e("ExposureIndex", 41493, 5), new C4005e("SensingMethod", 41495, 3), new C4005e("FileSource", 41728, 7), new C4005e("SceneType", 41729, 7), new C4005e("CFAPattern", 41730, 7), new C4005e("CustomRendered", 41985, 3), new C4005e("ExposureMode", 41986, 3), new C4005e("WhiteBalance", 41987, 3), new C4005e("DigitalZoomRatio", 41988, 5), new C4005e("FocalLengthIn35mmFilm", 41989, 3), new C4005e("SceneCaptureType", 41990, 3), new C4005e("GainControl", 41991, 3), new C4005e("Contrast", 41992, 3), new C4005e("Saturation", 41993, 3), new C4005e("Sharpness", 41994, 3), new C4005e("DeviceSettingDescription", 41995, 7), new C4005e("SubjectDistanceRange", 41996, 3), new C4005e("ImageUniqueID", 42016, 2), new C4005e("CameraOwnerName", 42032, 2), new C4005e("BodySerialNumber", 42033, 2), new C4005e("LensSpecification", 42034, 5), new C4005e("LensMake", 42035, 2), new C4005e("LensModel", 42036, 2), new C4005e("Gamma", 42240, 5), new C4005e("DNGVersion", 50706, 1), new C4005e("DefaultCropSize", 50720, 3, 4)};
        C4005e[] c4005eArr3 = {new C4005e("GPSVersionID", 0, 1), new C4005e("GPSLatitudeRef", 1, 2), new C4005e("GPSLatitude", 2, 5, 10), new C4005e("GPSLongitudeRef", 3, 2), new C4005e("GPSLongitude", 4, 5, 10), new C4005e("GPSAltitudeRef", 5, 1), new C4005e("GPSAltitude", 6, 5), new C4005e("GPSTimeStamp", 7, 5), new C4005e("GPSSatellites", 8, 2), new C4005e("GPSStatus", 9, 2), new C4005e("GPSMeasureMode", 10, 2), new C4005e("GPSDOP", 11, 5), new C4005e("GPSSpeedRef", 12, 2), new C4005e("GPSSpeed", 13, 5), new C4005e("GPSTrackRef", 14, 2), new C4005e("GPSTrack", 15, 5), new C4005e("GPSImgDirectionRef", 16, 2), new C4005e("GPSImgDirection", 17, 5), new C4005e("GPSMapDatum", 18, 2), new C4005e("GPSDestLatitudeRef", 19, 2), new C4005e("GPSDestLatitude", 20, 5), new C4005e("GPSDestLongitudeRef", 21, 2), new C4005e("GPSDestLongitude", 22, 5), new C4005e("GPSDestBearingRef", 23, 2), new C4005e("GPSDestBearing", 24, 5), new C4005e("GPSDestDistanceRef", 25, 2), new C4005e("GPSDestDistance", 26, 5), new C4005e("GPSProcessingMethod", 27, 7), new C4005e("GPSAreaInformation", 28, 7), new C4005e("GPSDateStamp", 29, 2), new C4005e("GPSDifferential", 30, 3), new C4005e("GPSHPositioningError", 31, 5)};
        C4005e[] c4005eArr4 = {new C4005e("InteroperabilityIndex", 1, 2)};
        C4005e[] c4005eArr5 = {new C4005e("NewSubfileType", 254, 4), new C4005e("SubfileType", 255, 4), new C4005e("ThumbnailImageWidth", 256, 3, 4), new C4005e("ThumbnailImageLength", 257, 3, 4), new C4005e("BitsPerSample", 258, 3), new C4005e("Compression", 259, 3), new C4005e("PhotometricInterpretation", 262, 3), new C4005e("ImageDescription", 270, 2), new C4005e("Make", 271, 2), new C4005e("Model", 272, 2), new C4005e("StripOffsets", 273, 3, 4), new C4005e("ThumbnailOrientation", 274, 3), new C4005e("SamplesPerPixel", 277, 3), new C4005e("RowsPerStrip", 278, 3, 4), new C4005e("StripByteCounts", 279, 3, 4), new C4005e("XResolution", 282, 5), new C4005e("YResolution", 283, 5), new C4005e("PlanarConfiguration", 284, 3), new C4005e("ResolutionUnit", 296, 3), new C4005e("TransferFunction", 301, 3), new C4005e("Software", 305, 2), new C4005e("DateTime", 306, 2), new C4005e("Artist", 315, 2), new C4005e("WhitePoint", 318, 5), new C4005e("PrimaryChromaticities", 319, 5), new C4005e("SubIFDPointer", 330, 4), new C4005e("JPEGInterchangeFormat", 513, 4), new C4005e("JPEGInterchangeFormatLength", 514, 4), new C4005e("YCbCrCoefficients", 529, 5), new C4005e("YCbCrSubSampling", 530, 3), new C4005e("YCbCrPositioning", 531, 3), new C4005e("ReferenceBlackWhite", 532, 5), new C4005e("Copyright", 33432, 2), new C4005e("ExifIFDPointer", 34665, 4), new C4005e("GPSInfoIFDPointer", 34853, 4), new C4005e("DNGVersion", 50706, 1), new C4005e("DefaultCropSize", 50720, 3, 4)};
        f50350U = new C4005e("StripOffsets", 273, 3);
        f50351V = new C4005e[][]{c4005eArr, c4005eArr2, c4005eArr3, c4005eArr4, c4005eArr5, c4005eArr, new C4005e[]{new C4005e("ThumbnailImage", 256, 7), new C4005e("CameraSettingsIFDPointer", 8224, 4), new C4005e("ImageProcessingIFDPointer", 8256, 4)}, new C4005e[]{new C4005e("PreviewImageStart", 257, 4), new C4005e("PreviewImageLength", 258, 4)}, new C4005e[]{new C4005e("AspectFrame", 4371, 3)}, new C4005e[]{new C4005e("ColorSpace", 55, 3)}};
        f50352W = new C4005e[]{new C4005e("SubIFDPointer", 330, 4), new C4005e("ExifIFDPointer", 34665, 4), new C4005e("GPSInfoIFDPointer", 34853, 4), new C4005e("InteroperabilityIFDPointer", 40965, 4), new C4005e("CameraSettingsIFDPointer", 8224, 1), new C4005e("ImageProcessingIFDPointer", 8256, 1)};
        f50353X = new HashMap[10];
        f50354Y = new HashMap[10];
        f50355Z = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f50356a0 = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        b0 = forName;
        c0 = "Exif\u0000\u0000".getBytes(forName);
        f50357d0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat(PerseusRetrofitBuilder.DATE_FORMAT_DATE_TIME, locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            C4005e[][] c4005eArr6 = f50351V;
            if (i10 >= c4005eArr6.length) {
                HashMap hashMap = f50356a0;
                C4005e[] c4005eArr7 = f50352W;
                hashMap.put(Integer.valueOf(c4005eArr7[0].f50324a), 5);
                hashMap.put(Integer.valueOf(c4005eArr7[1].f50324a), 1);
                hashMap.put(Integer.valueOf(c4005eArr7[2].f50324a), 2);
                hashMap.put(Integer.valueOf(c4005eArr7[3].f50324a), 3);
                hashMap.put(Integer.valueOf(c4005eArr7[4].f50324a), 7);
                hashMap.put(Integer.valueOf(c4005eArr7[5].f50324a), 8);
                Pattern.compile(".*[1-9].*");
                f50358e0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f50359f0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f50360g0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f50353X[i10] = new HashMap();
            f50354Y[i10] = new HashMap();
            for (C4005e c4005e : c4005eArr6[i10]) {
                f50353X[i10].put(Integer.valueOf(c4005e.f50324a), c4005e);
                f50354Y[i10].put(c4005e.f50325b, c4005e);
            }
            i10++;
        }
    }

    public C4008h(String str) {
        FileInputStream fileInputStream;
        boolean z5;
        C4005e[][] c4005eArr = f50351V;
        this.f50371f = new HashMap[c4005eArr.length];
        this.f50372g = new HashSet(c4005eArr.length);
        this.f50373h = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream2 = null;
        this.f50368c = null;
        this.f50366a = str;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                z5 = true;
            } catch (Exception unused) {
                z5 = false;
            }
            if (z5) {
                this.f50367b = fileInputStream.getFD();
            } else {
                this.f50367b = null;
            }
            s(fileInputStream);
            J.i(fileInputStream);
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            J.i(fileInputStream2);
            throw th;
        }
    }

    public static Pair p(String str) {
        if (str.contains(",")) {
            String[] split = str.split(",", -1);
            Pair p10 = p(split[0]);
            if (((Integer) p10.first).intValue() == 2) {
                return p10;
            }
            for (int i10 = 1; i10 < split.length; i10++) {
                Pair p11 = p(split[i10]);
                int intValue = (((Integer) p11.first).equals(p10.first) || ((Integer) p11.second).equals(p10.first)) ? ((Integer) p10.first).intValue() : -1;
                int intValue2 = (((Integer) p10.second).intValue() == -1 || !(((Integer) p11.first).equals(p10.second) || ((Integer) p11.second).equals(p10.second))) ? -1 : ((Integer) p10.second).intValue();
                if (intValue == -1 && intValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (intValue == -1) {
                    p10 = new Pair(Integer.valueOf(intValue2), -1);
                } else if (intValue2 == -1) {
                    p10 = new Pair(Integer.valueOf(intValue), -1);
                }
            }
            return p10;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long parseLong = Long.parseLong(str);
                    return (parseLong < 0 || parseLong > 65535) ? parseLong < 0 ? new Pair(9, -1) : new Pair(4, -1) : new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] split2 = str.split("/", -1);
        if (split2.length == 2) {
            try {
                long parseDouble = (long) Double.parseDouble(split2[0]);
                long parseDouble2 = (long) Double.parseDouble(split2[1]);
                if (parseDouble >= 0 && parseDouble2 >= 0) {
                    if (parseDouble <= 2147483647L && parseDouble2 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public static ByteOrder v(C4002b c4002b) {
        short readShort = c4002b.readShort();
        if (readShort == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00f9 A[Catch: all -> 0x0102, Exception -> 0x0105, TryCatch #19 {Exception -> 0x0105, all -> 0x0102, blocks: (B:67:0x00f5, B:69:0x00f9, B:71:0x0117, B:75:0x0108), top: B:66:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0108 A[Catch: all -> 0x0102, Exception -> 0x0105, TryCatch #19 {Exception -> 0x0105, all -> 0x0102, blocks: (B:67:0x00f5, B:69:0x00f9, B:71:0x0117, B:75:0x0108), top: B:66:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C4008h.A():void");
    }

    public final void B(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) {
        byte readByte;
        if (f50361v) {
            Objects.toString(bufferedInputStream);
            Objects.toString(bufferedOutputStream);
        }
        C4002b c4002b = new C4002b(bufferedInputStream);
        C4003c c4003c = new C4003c(bufferedOutputStream, ByteOrder.BIG_ENDIAN);
        if (c4002b.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        c4003c.a(-1);
        if (c4002b.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        c4003c.a(-40);
        c4003c.a(-1);
        c4003c.a(-31);
        this.f50379p = J(c4003c);
        C4004d c4004d = this.f50383t;
        byte[] bArr = f50357d0;
        if (c4004d != null) {
            c4003c.write(-1);
            c4003c.a(-31);
            c4003c.e(bArr.length + 2 + this.f50383t.f50323d.length);
            c4003c.write(bArr);
            c4003c.write(this.f50383t.f50323d);
            this.u = true;
        }
        byte[] bArr2 = new byte[4096];
        while (c4002b.readByte() == -1) {
            do {
                readByte = c4002b.readByte();
            } while (readByte == -1);
            if (readByte == -39 || readByte == -38) {
                c4003c.a(-1);
                c4003c.a(readByte);
                J.m(c4002b, c4003c);
                return;
            }
            if (readByte != -31) {
                c4003c.a(-1);
                c4003c.a(readByte);
                int readUnsignedShort = c4002b.readUnsignedShort();
                c4003c.e(readUnsignedShort);
                int i10 = readUnsignedShort - 2;
                if (i10 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i10 > 0) {
                    int read = c4002b.read(bArr2, 0, Math.min(i10, 4096));
                    if (read >= 0) {
                        c4003c.write(bArr2, 0, read);
                        i10 -= read;
                    }
                }
            } else {
                int readUnsignedShort2 = c4002b.readUnsignedShort();
                int i11 = readUnsignedShort2 - 2;
                if (i11 < 0) {
                    throw new IOException("Invalid length");
                }
                int length = bArr.length;
                byte[] bArr3 = c0;
                byte[] bArr4 = i11 >= length ? new byte[bArr.length] : i11 >= bArr3.length ? new byte[bArr3.length] : null;
                if (bArr4 != null) {
                    c4002b.readFully(bArr4);
                    if (J.P(bArr4, bArr3) || J.P(bArr4, bArr)) {
                        c4002b.a(i11 - bArr4.length);
                    }
                }
                c4003c.a(-1);
                c4003c.a(readByte);
                c4003c.e(readUnsignedShort2);
                if (bArr4 != null) {
                    i11 -= bArr4.length;
                    c4003c.write(bArr4);
                }
                while (i11 > 0) {
                    int read2 = c4002b.read(bArr2, 0, Math.min(i11, 4096));
                    if (read2 >= 0) {
                        c4003c.write(bArr2, 0, read2);
                        i11 -= read2;
                    }
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x003d A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x005b -> B:9:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C(java.io.BufferedInputStream r9, java.io.BufferedOutputStream r10) {
        /*
            r8 = this;
            boolean r0 = k2.C4008h.f50361v
            if (r0 == 0) goto La
            java.util.Objects.toString(r9)
            java.util.Objects.toString(r10)
        La:
            k2.b r0 = new k2.b
            r0.<init>(r9)
            k2.c r9 = new k2.c
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r9.<init>(r10, r1)
            byte[] r10 = k2.C4008h.f50336G
            int r10 = r10.length
            Rj.J.n(r0, r9, r10)
            k2.d r10 = r8.f50383t
            r1 = 1
            r2 = 0
            if (r10 != 0) goto L26
            boolean r10 = r8.u
            if (r10 == 0) goto L5b
        L26:
            r10 = r1
        L27:
            if (r1 != 0) goto L30
            if (r10 == 0) goto L2c
            goto L30
        L2c:
            Rj.J.m(r0, r9)
            return
        L30:
            int r3 = r0.readInt()
            int r4 = r0.readInt()
            r5 = 1229472850(0x49484452, float:820293.1)
            if (r4 != r5) goto L5d
            r9.b(r3)
            r9.b(r4)
            int r3 = r3 + 4
            Rj.J.n(r0, r9, r3)
            int r3 = r8.f50379p
            if (r3 != 0) goto L50
            r8.K(r9)
            r1 = r2
        L50:
            k2.d r3 = r8.f50383t
            if (r3 == 0) goto L27
            boolean r3 = r8.u
            if (r3 != 0) goto L27
            r8.L(r9)
        L5b:
            r10 = r2
            goto L27
        L5d:
            r5 = 1700284774(0x65584966, float:6.383657E22)
            if (r4 != r5) goto L6e
            if (r1 == 0) goto L6e
            r8.K(r9)
            int r3 = r3 + 4
            r0.a(r3)
            r1 = r2
            goto L27
        L6e:
            r5 = 1767135348(0x69545874, float:1.6044374E25)
            if (r4 != r5) goto La0
            byte[] r5 = k2.C4008h.f50337H
            int r6 = r5.length
            if (r3 < r6) goto La0
            int r6 = r5.length
            byte[] r7 = new byte[r6]
            r0.readFully(r7)
            int r6 = r3 - r6
            int r6 = r6 + 4
            boolean r5 = java.util.Arrays.equals(r7, r5)
            if (r5 == 0) goto L93
            k2.d r10 = r8.f50383t
            if (r10 == 0) goto L8f
            r8.L(r9)
        L8f:
            r0.a(r6)
            goto L5b
        L93:
            r9.b(r3)
            r9.b(r4)
            r9.write(r7)
            Rj.J.n(r0, r9, r6)
            goto L27
        La0:
            r9.b(r3)
            r9.b(r4)
            int r3 = r3 + 4
            Rj.J.n(r0, r9, r3)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C4008h.C(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0264 A[Catch: all -> 0x022c, Exception -> 0x0231, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x0231, all -> 0x022c, blocks: (B:22:0x0264, B:121:0x0222, B:126:0x023d), top: B:11:0x003c }] */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.io.BufferedOutputStream, java.io.OutputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v10, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r24v13 */
    /* JADX WARN: Type inference failed for: r24v14 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v8 */
    /* JADX WARN: Type inference failed for: r24v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D(java.io.BufferedInputStream r23, java.io.BufferedOutputStream r24) {
        /*
            Method dump skipped, instructions count: 668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C4008h.D(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x040b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E(java.lang.String r35, java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 1090
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C4008h.E(java.lang.String, java.lang.String):void");
    }

    public final void F(C4002b c4002b) {
        C4004d c4004d;
        HashMap hashMap = this.f50371f[4];
        C4004d c4004d2 = (C4004d) hashMap.get("Compression");
        if (c4004d2 == null) {
            this.f50378o = 6;
            q(c4002b, hashMap);
            return;
        }
        int i10 = c4004d2.i(this.f50373h);
        this.f50378o = i10;
        if (i10 != 1) {
            if (i10 == 6) {
                q(c4002b, hashMap);
                return;
            } else if (i10 != 7) {
                return;
            }
        }
        C4004d c4004d3 = (C4004d) hashMap.get("BitsPerSample");
        if (c4004d3 != null) {
            int[] iArr = (int[]) c4004d3.k(this.f50373h);
            int[] iArr2 = f50362w;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.f50369d != 3 || (c4004d = (C4004d) hashMap.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int i11 = c4004d.i(this.f50373h);
                if ((i11 != 1 || !Arrays.equals(iArr, f50363x)) && (i11 != 6 || !Arrays.equals(iArr, iArr2))) {
                    return;
                }
            }
            C4004d c4004d4 = (C4004d) hashMap.get("StripOffsets");
            C4004d c4004d5 = (C4004d) hashMap.get("StripByteCounts");
            if (c4004d4 == null || c4004d5 == null) {
                return;
            }
            long[] l10 = J.l(c4004d4.k(this.f50373h));
            long[] l11 = J.l(c4004d5.k(this.f50373h));
            if (l10 == null || l10.length == 0) {
                Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                return;
            }
            if (l11 == null || l11.length == 0) {
                Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                return;
            }
            if (l10.length != l11.length) {
                Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                return;
            }
            long j10 = 0;
            for (long j11 : l11) {
                j10 += j11;
            }
            int i12 = (int) j10;
            byte[] bArr = new byte[i12];
            this.f50376k = true;
            this.f50375j = true;
            this.f50374i = true;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < l10.length; i15++) {
                int i16 = (int) l10[i15];
                int i17 = (int) l11[i15];
                if (i15 < l10.length - 1 && i16 + i17 != l10[i15 + 1]) {
                    this.f50376k = false;
                }
                int i18 = i16 - i13;
                if (i18 < 0) {
                    return;
                }
                try {
                    c4002b.a(i18);
                    int i19 = i13 + i18;
                    byte[] bArr2 = new byte[i17];
                    c4002b.readFully(bArr2);
                    i13 = i19 + i17;
                    System.arraycopy(bArr2, 0, bArr, i14, i17);
                    i14 += i17;
                } catch (EOFException unused) {
                    return;
                }
            }
            this.n = bArr;
            if (this.f50376k) {
                this.f50377l = (int) l10[0];
                this.m = i12;
            }
        }
    }

    public final void G(int i10, int i11) {
        HashMap[] hashMapArr = this.f50371f;
        if (hashMapArr[i10].isEmpty() || hashMapArr[i11].isEmpty()) {
            return;
        }
        C4004d c4004d = (C4004d) hashMapArr[i10].get("ImageLength");
        C4004d c4004d2 = (C4004d) hashMapArr[i10].get("ImageWidth");
        C4004d c4004d3 = (C4004d) hashMapArr[i11].get("ImageLength");
        C4004d c4004d4 = (C4004d) hashMapArr[i11].get("ImageWidth");
        if (c4004d == null || c4004d2 == null || c4004d3 == null || c4004d4 == null) {
            return;
        }
        int i12 = c4004d.i(this.f50373h);
        int i13 = c4004d2.i(this.f50373h);
        int i14 = c4004d3.i(this.f50373h);
        int i15 = c4004d4.i(this.f50373h);
        if (i12 >= i14 || i13 >= i15) {
            return;
        }
        HashMap hashMap = hashMapArr[i10];
        hashMapArr[i10] = hashMapArr[i11];
        hashMapArr[i11] = hashMap;
    }

    public final void H(C4007g c4007g, int i10) {
        C4004d f6;
        C4004d f10;
        HashMap[] hashMapArr = this.f50371f;
        C4004d c4004d = (C4004d) hashMapArr[i10].get("DefaultCropSize");
        C4004d c4004d2 = (C4004d) hashMapArr[i10].get("SensorTopBorder");
        C4004d c4004d3 = (C4004d) hashMapArr[i10].get("SensorLeftBorder");
        C4004d c4004d4 = (C4004d) hashMapArr[i10].get("SensorBottomBorder");
        C4004d c4004d5 = (C4004d) hashMapArr[i10].get("SensorRightBorder");
        if (c4004d != null) {
            if (c4004d.f50320a == 5) {
                C4006f[] c4006fArr = (C4006f[]) c4004d.k(this.f50373h);
                if (c4006fArr == null || c4006fArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(c4006fArr));
                    return;
                } else {
                    f6 = C4004d.e(new C4006f[]{c4006fArr[0]}, this.f50373h);
                    f10 = C4004d.e(new C4006f[]{c4006fArr[1]}, this.f50373h);
                }
            } else {
                int[] iArr = (int[]) c4004d.k(this.f50373h);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                f6 = C4004d.f(iArr[0], this.f50373h);
                f10 = C4004d.f(iArr[1], this.f50373h);
            }
            hashMapArr[i10].put("ImageWidth", f6);
            hashMapArr[i10].put("ImageLength", f10);
            return;
        }
        if (c4004d2 != null && c4004d3 != null && c4004d4 != null && c4004d5 != null) {
            int i11 = c4004d2.i(this.f50373h);
            int i12 = c4004d4.i(this.f50373h);
            int i13 = c4004d5.i(this.f50373h);
            int i14 = c4004d3.i(this.f50373h);
            if (i12 <= i11 || i13 <= i14) {
                return;
            }
            C4004d f11 = C4004d.f(i12 - i11, this.f50373h);
            C4004d f12 = C4004d.f(i13 - i14, this.f50373h);
            hashMapArr[i10].put("ImageLength", f11);
            hashMapArr[i10].put("ImageWidth", f12);
            return;
        }
        C4004d c4004d6 = (C4004d) hashMapArr[i10].get("ImageLength");
        C4004d c4004d7 = (C4004d) hashMapArr[i10].get("ImageWidth");
        if (c4004d6 == null || c4004d7 == null) {
            C4004d c4004d8 = (C4004d) hashMapArr[i10].get("JPEGInterchangeFormat");
            C4004d c4004d9 = (C4004d) hashMapArr[i10].get("JPEGInterchangeFormatLength");
            if (c4004d8 == null || c4004d9 == null) {
                return;
            }
            int i15 = c4004d8.i(this.f50373h);
            int i16 = c4004d8.i(this.f50373h);
            c4007g.b(i15);
            byte[] bArr = new byte[i16];
            c4007g.readFully(bArr);
            f(new C4002b(bArr), i15, i10);
        }
    }

    public final void I() {
        G(0, 5);
        G(0, 4);
        G(5, 4);
        HashMap[] hashMapArr = this.f50371f;
        C4004d c4004d = (C4004d) hashMapArr[1].get("PixelXDimension");
        C4004d c4004d2 = (C4004d) hashMapArr[1].get("PixelYDimension");
        if (c4004d != null && c4004d2 != null) {
            hashMapArr[0].put("ImageWidth", c4004d);
            hashMapArr[0].put("ImageLength", c4004d2);
        }
        if (hashMapArr[4].isEmpty() && r(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        r(hashMapArr[4]);
        z(0, "ThumbnailOrientation", "Orientation");
        z(0, "ThumbnailImageLength", "ImageLength");
        z(0, "ThumbnailImageWidth", "ImageWidth");
        z(5, "ThumbnailOrientation", "Orientation");
        z(5, "ThumbnailImageLength", "ImageLength");
        z(5, "ThumbnailImageWidth", "ImageWidth");
        z(4, "Orientation", "ThumbnailOrientation");
        z(4, "ImageLength", "ThumbnailImageLength");
        z(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final int J(C4003c c4003c) {
        HashMap[] hashMapArr;
        int i10;
        int i11;
        char c2;
        char c4;
        int[] iArr;
        int i12;
        C4005e[][] c4005eArr = f50351V;
        int[] iArr2 = new int[c4005eArr.length];
        int[] iArr3 = new int[c4005eArr.length];
        C4005e[] c4005eArr2 = f50352W;
        for (C4005e c4005e : c4005eArr2) {
            y(c4005e.f50325b);
        }
        if (this.f50374i) {
            if (this.f50375j) {
                y("StripOffsets");
                y("StripByteCounts");
            } else {
                y("JPEGInterchangeFormat");
                y("JPEGInterchangeFormatLength");
            }
        }
        int i13 = 0;
        while (true) {
            int length = c4005eArr.length;
            hashMapArr = this.f50371f;
            if (i13 >= length) {
                break;
            }
            Iterator it = hashMapArr[i13].entrySet().iterator();
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    it.remove();
                }
            }
            i13++;
        }
        if (hashMapArr[1].isEmpty()) {
            i10 = 1;
            i11 = 0;
        } else {
            i10 = 1;
            i11 = 0;
            hashMapArr[0].put(c4005eArr2[1].f50325b, C4004d.c(0L, this.f50373h));
        }
        if (hashMapArr[2].isEmpty()) {
            c2 = 2;
        } else {
            c2 = 2;
            hashMapArr[i11].put(c4005eArr2[2].f50325b, C4004d.c(0L, this.f50373h));
        }
        if (hashMapArr[3].isEmpty()) {
            c4 = 3;
        } else {
            c4 = 3;
            hashMapArr[i10].put(c4005eArr2[3].f50325b, C4004d.c(0L, this.f50373h));
        }
        int i14 = 4;
        if (this.f50374i) {
            if (this.f50375j) {
                hashMapArr[4].put("StripOffsets", C4004d.f(i11, this.f50373h));
                hashMapArr[4].put("StripByteCounts", C4004d.f(this.m, this.f50373h));
            } else {
                hashMapArr[4].put("JPEGInterchangeFormat", C4004d.c(0L, this.f50373h));
                hashMapArr[4].put("JPEGInterchangeFormatLength", C4004d.c(this.m, this.f50373h));
            }
        }
        int i15 = 0;
        while (true) {
            int length2 = c4005eArr.length;
            iArr = f50348S;
            if (i15 >= length2) {
                break;
            }
            Iterator it2 = hashMapArr[i15].entrySet().iterator();
            int i16 = 0;
            while (it2.hasNext()) {
                C4004d c4004d = (C4004d) ((Map.Entry) it2.next()).getValue();
                c4004d.getClass();
                int i17 = iArr[c4004d.f50320a] * c4004d.f50321b;
                if (i17 > 4) {
                    i16 += i17;
                }
            }
            iArr3[i15] = iArr3[i15] + i16;
            i15++;
        }
        int i18 = 8;
        for (int i19 = 0; i19 < c4005eArr.length; i19++) {
            if (!hashMapArr[i19].isEmpty()) {
                iArr2[i19] = i18;
                i18 = (hashMapArr[i19].size() * 12) + 6 + iArr3[i19] + i18;
            }
        }
        if (this.f50374i) {
            if (this.f50375j) {
                hashMapArr[4].put("StripOffsets", C4004d.f(i18, this.f50373h));
            } else {
                hashMapArr[4].put("JPEGInterchangeFormat", C4004d.c(i18, this.f50373h));
            }
            this.f50377l = i18;
            i18 += this.m;
        }
        if (this.f50369d == 4) {
            i18 += 8;
        }
        if (f50361v) {
            for (int i20 = 0; i20 < c4005eArr.length; i20++) {
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i20), Integer.valueOf(iArr2[i20]), Integer.valueOf(hashMapArr[i20].size()), Integer.valueOf(iArr3[i20]), Integer.valueOf(i18));
            }
        }
        if (!hashMapArr[i10].isEmpty()) {
            hashMapArr[0].put(c4005eArr2[i10].f50325b, C4004d.c(iArr2[i10], this.f50373h));
        }
        if (!hashMapArr[c2].isEmpty()) {
            hashMapArr[0].put(c4005eArr2[c2].f50325b, C4004d.c(iArr2[c2], this.f50373h));
        }
        if (!hashMapArr[c4].isEmpty()) {
            hashMapArr[i10].put(c4005eArr2[c4].f50325b, C4004d.c(iArr2[c4], this.f50373h));
        }
        int i21 = this.f50369d;
        if (i21 == 4) {
            if (i18 > 65535) {
                throw new IllegalStateException(C.j(i18, "Size of exif data (", " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)"));
            }
            c4003c.e(i18);
            c4003c.write(c0);
        } else if (i21 == 13) {
            c4003c.b(i18);
            c4003c.b(1700284774);
        } else if (i21 == 14) {
            c4003c.write(f50340K);
            c4003c.b(i18);
        }
        int size = c4003c.f50318a.size();
        c4003c.c(this.f50373h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        c4003c.f50319b = this.f50373h;
        c4003c.e(42);
        c4003c.d(8L);
        int i22 = 0;
        while (i22 < c4005eArr.length) {
            if (hashMapArr[i22].isEmpty()) {
                i12 = i14;
            } else {
                c4003c.e(hashMapArr[i22].size());
                int size2 = (hashMapArr[i22].size() * 12) + iArr2[i22] + 2 + i14;
                for (Map.Entry entry : hashMapArr[i22].entrySet()) {
                    int i23 = ((C4005e) f50354Y[i22].get(entry.getKey())).f50324a;
                    C4004d c4004d2 = (C4004d) entry.getValue();
                    c4004d2.getClass();
                    int i24 = c4004d2.f50321b;
                    int i25 = c4004d2.f50320a;
                    int i26 = iArr[i25] * i24;
                    c4003c.e(i23);
                    c4003c.e(i25);
                    c4003c.b(i24);
                    if (i26 > 4) {
                        c4003c.d(size2);
                        size2 += i26;
                    } else {
                        c4003c.write(c4004d2.f50323d);
                        if (i26 < 4) {
                            while (i26 < 4) {
                                c4003c.a(0);
                                i26++;
                            }
                        }
                    }
                    i14 = 4;
                }
                int i27 = i14;
                if (i22 != 0 || hashMapArr[i27].isEmpty()) {
                    c4003c.d(0L);
                } else {
                    c4003c.d(iArr2[i27]);
                }
                Iterator it3 = hashMapArr[i22].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = ((C4004d) ((Map.Entry) it3.next()).getValue()).f50323d;
                    if (bArr.length > 4) {
                        c4003c.write(bArr, 0, bArr.length);
                    }
                }
                i12 = 4;
            }
            i22++;
            i14 = i12;
        }
        if (this.f50374i) {
            c4003c.write(n());
        }
        if (this.f50369d == 14 && i18 % 2 == i10) {
            c4003c.a(0);
        }
        c4003c.f50319b = ByteOrder.BIG_ENDIAN;
        return size;
    }

    public final void K(C4003c c4003c) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f50379p = c4003c.f50318a.size() + J(new C4003c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        c4003c.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        c4003c.b((int) crc32.getValue());
    }

    public final void L(C4003c c4003c) {
        c4003c.b(this.f50383t.f50323d.length + 22);
        CRC32 crc32 = new CRC32();
        c4003c.b(1767135348);
        crc32.update(LocationRequest.PRIORITY_NO_POWER);
        crc32.update(26964);
        crc32.update(6902872);
        crc32.update(1767135348);
        byte[] bArr = f50337H;
        c4003c.write(bArr);
        crc32.update(bArr);
        c4003c.write(this.f50383t.f50323d);
        crc32.update(this.f50383t.f50323d);
        c4003c.b((int) crc32.getValue());
        this.u = true;
    }

    public final void a() {
        String b7 = b("DateTimeOriginal");
        HashMap[] hashMapArr = this.f50371f;
        if (b7 != null && b("DateTime") == null) {
            hashMapArr[0].put("DateTime", C4004d.b(b7));
        }
        if (b("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", C4004d.c(0L, this.f50373h));
        }
        if (b("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", C4004d.c(0L, this.f50373h));
        }
        if (b("Orientation") == null) {
            hashMapArr[0].put("Orientation", C4004d.c(0L, this.f50373h));
        }
        if (b("LightSource") == null) {
            hashMapArr[1].put("LightSource", C4004d.c(0L, this.f50373h));
        }
    }

    public final String b(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        C4004d d7 = d(str);
        if (d7 != null) {
            int i10 = d7.f50320a;
            if (str.equals("GPSTimeStamp")) {
                if (i10 != 5 && i10 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i10);
                    return null;
                }
                C4006f[] c4006fArr = (C4006f[]) d7.k(this.f50373h);
                if (c4006fArr == null || c4006fArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(c4006fArr));
                    return null;
                }
                C4006f c4006f = c4006fArr[0];
                Integer valueOf = Integer.valueOf((int) (c4006f.f50328a / c4006f.f50329b));
                C4006f c4006f2 = c4006fArr[1];
                Integer valueOf2 = Integer.valueOf((int) (c4006f2.f50328a / c4006f2.f50329b));
                C4006f c4006f3 = c4006fArr[2];
                return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (c4006f3.f50328a / c4006f3.f50329b)));
            }
            if (!f50355Z.contains(str)) {
                return d7.j(this.f50373h);
            }
            try {
                return Double.toString(d7.h(this.f50373h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int c() {
        C4004d d7 = d("Orientation");
        if (d7 == null) {
            return 1;
        }
        try {
            return d7.i(this.f50373h);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    public final C4004d d(String str) {
        C4004d c4004d;
        int i10;
        C4004d c4004d2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i10 = this.f50369d) != 4 && ((i10 == 9 || i10 == 15 || i10 == 12 || i10 == 13) && (c4004d2 = this.f50383t) != null)) {
            return c4004d2;
        }
        for (int i11 = 0; i11 < f50351V.length; i11++) {
            C4004d c4004d3 = (C4004d) this.f50371f[i11].get(str);
            if (c4004d3 != null) {
                return c4004d3;
            }
        }
        if (!"Xmp".equals(str) || (c4004d = this.f50383t) == null) {
            return null;
        }
        return c4004d;
    }

    public final void e(C4007g c4007g, int i10) {
        String str;
        String str2;
        String str3;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
        if (i10 == 15 && i11 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new C4001a(c4007g));
                String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
                String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
                String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
                String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(extractMetadata3)) {
                    str = mediaMetadataRetriever.extractMetadata(29);
                    str3 = mediaMetadataRetriever.extractMetadata(30);
                    str2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(extractMetadata4)) {
                    str = mediaMetadataRetriever.extractMetadata(18);
                    str3 = mediaMetadataRetriever.extractMetadata(19);
                    str2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                HashMap[] hashMapArr = this.f50371f;
                if (str != null) {
                    hashMapArr[0].put("ImageWidth", C4004d.f(Integer.parseInt(str), this.f50373h));
                }
                if (str3 != null) {
                    hashMapArr[0].put("ImageLength", C4004d.f(Integer.parseInt(str3), this.f50373h));
                }
                if (str2 != null) {
                    int parseInt = Integer.parseInt(str2);
                    hashMapArr[0].put("Orientation", C4004d.f(parseInt != 90 ? parseInt != 180 ? parseInt != 270 ? 1 : 8 : 3 : 6, this.f50373h));
                }
                if (extractMetadata != null && extractMetadata2 != null) {
                    int parseInt2 = Integer.parseInt(extractMetadata);
                    int parseInt3 = Integer.parseInt(extractMetadata2);
                    if (parseInt3 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    c4007g.b(parseInt2);
                    byte[] bArr = new byte[6];
                    c4007g.readFully(bArr);
                    int i12 = parseInt2 + 6;
                    int i13 = parseInt3 - 6;
                    if (!Arrays.equals(bArr, c0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i13];
                    c4007g.readFully(bArr2);
                    this.f50379p = i12;
                    w(0, bArr2);
                }
                String extractMetadata5 = mediaMetadataRetriever.extractMetadata(41);
                String extractMetadata6 = mediaMetadataRetriever.extractMetadata(42);
                if (extractMetadata5 != null && extractMetadata6 != null) {
                    int parseInt4 = Integer.parseInt(extractMetadata5);
                    int parseInt5 = Integer.parseInt(extractMetadata6);
                    long j10 = parseInt4;
                    c4007g.b(j10);
                    byte[] bArr3 = new byte[parseInt5];
                    c4007g.readFully(bArr3);
                    this.f50383t = new C4004d(j10, bArr3, 1, parseInt5);
                    this.u = true;
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } finally {
            }
        } catch (RuntimeException e10) {
            throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e10);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0060. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x0063. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0066. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010c A[LOOP:0: B:9:0x0023->B:35:0x010c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(k2.C4002b r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C4008h.f(k2.b, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x00e5, code lost:
    
        if (r6 == null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0185, code lost:
    
        r5 = r16;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0124 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int g(java.io.BufferedInputStream r19) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C4008h.g(java.io.BufferedInputStream):int");
    }

    public final void h(C4007g c4007g) {
        int i10;
        int i11;
        k(c4007g);
        HashMap[] hashMapArr = this.f50371f;
        C4004d c4004d = (C4004d) hashMapArr[1].get("MakerNote");
        if (c4004d != null) {
            C4007g c4007g2 = new C4007g(c4004d.f50323d);
            c4007g2.f50315c = this.f50373h;
            byte[] bArr = f50334E;
            byte[] bArr2 = new byte[bArr.length];
            c4007g2.readFully(bArr2);
            c4007g2.b(0L);
            byte[] bArr3 = f50335F;
            byte[] bArr4 = new byte[bArr3.length];
            c4007g2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c4007g2.b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c4007g2.b(12L);
            }
            x(c4007g2, 6);
            C4004d c4004d2 = (C4004d) hashMapArr[7].get("PreviewImageStart");
            C4004d c4004d3 = (C4004d) hashMapArr[7].get("PreviewImageLength");
            if (c4004d2 != null && c4004d3 != null) {
                hashMapArr[5].put("JPEGInterchangeFormat", c4004d2);
                hashMapArr[5].put("JPEGInterchangeFormatLength", c4004d3);
            }
            C4004d c4004d4 = (C4004d) hashMapArr[8].get("AspectFrame");
            if (c4004d4 != null) {
                int[] iArr = (int[]) c4004d4.k(this.f50373h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                C4004d f6 = C4004d.f(i14, this.f50373h);
                C4004d f10 = C4004d.f(i15, this.f50373h);
                hashMapArr[0].put("ImageWidth", f6);
                hashMapArr[0].put("ImageLength", f10);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0047, code lost:
    
        r18.u = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0049, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(k2.C4002b r19) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C4008h.i(k2.b):void");
    }

    public final void j(C4002b c4002b) {
        if (f50361v) {
            Objects.toString(c4002b);
        }
        c4002b.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c4002b.readFully(bArr);
        c4002b.readFully(bArr2);
        c4002b.readFully(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        c4002b.a(i10 - c4002b.f50314b);
        c4002b.readFully(bArr4);
        f(new C4002b(bArr4), i10, 5);
        c4002b.a(i12 - c4002b.f50314b);
        c4002b.f50315c = ByteOrder.BIG_ENDIAN;
        int readInt = c4002b.readInt();
        for (int i13 = 0; i13 < readInt; i13++) {
            int readUnsignedShort = c4002b.readUnsignedShort();
            int readUnsignedShort2 = c4002b.readUnsignedShort();
            if (readUnsignedShort == f50350U.f50324a) {
                short readShort = c4002b.readShort();
                short readShort2 = c4002b.readShort();
                C4004d f6 = C4004d.f(readShort, this.f50373h);
                C4004d f10 = C4004d.f(readShort2, this.f50373h);
                HashMap[] hashMapArr = this.f50371f;
                hashMapArr[0].put("ImageLength", f6);
                hashMapArr[0].put("ImageWidth", f10);
                return;
            }
            c4002b.a(readUnsignedShort2);
        }
    }

    public final void k(C4007g c4007g) {
        t(c4007g);
        x(c4007g, 0);
        H(c4007g, 0);
        H(c4007g, 5);
        H(c4007g, 4);
        I();
        if (this.f50369d == 8) {
            HashMap[] hashMapArr = this.f50371f;
            C4004d c4004d = (C4004d) hashMapArr[1].get("MakerNote");
            if (c4004d != null) {
                C4007g c4007g2 = new C4007g(c4004d.f50323d);
                c4007g2.f50315c = this.f50373h;
                c4007g2.a(6);
                x(c4007g2, 9);
                C4004d c4004d2 = (C4004d) hashMapArr[9].get("ColorSpace");
                if (c4004d2 != null) {
                    hashMapArr[1].put("ColorSpace", c4004d2);
                }
            }
        }
    }

    public final void l(C4007g c4007g) {
        if (f50361v) {
            Objects.toString(c4007g);
        }
        k(c4007g);
        HashMap[] hashMapArr = this.f50371f;
        C4004d c4004d = (C4004d) hashMapArr[0].get("JpgFromRaw");
        if (c4004d != null) {
            f(new C4002b(c4004d.f50323d), (int) c4004d.f50322c, 5);
        }
        C4004d c4004d2 = (C4004d) hashMapArr[0].get("ISO");
        C4004d c4004d3 = (C4004d) hashMapArr[1].get("PhotographicSensitivity");
        if (c4004d2 == null || c4004d3 != null) {
            return;
        }
        hashMapArr[1].put("PhotographicSensitivity", c4004d2);
    }

    public final boolean m(C4007g c4007g) {
        byte[] bArr = c0;
        byte[] bArr2 = new byte[bArr.length];
        c4007g.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArr3 = new byte[1024];
        int i10 = 0;
        while (true) {
            if (i10 == bArr3.length) {
                bArr3 = Arrays.copyOf(bArr3, bArr3.length * 2);
            }
            int read = c4007g.f50313a.read(bArr3, i10, bArr3.length - i10);
            if (read == -1) {
                byte[] copyOf = Arrays.copyOf(bArr3, i10);
                this.f50379p = bArr.length;
                w(0, copyOf);
                return true;
            }
            i10 += read;
            c4007g.f50314b += read;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] n() {
        /*
            r9 = this;
            java.lang.String r0 = "Error closing fd."
            java.lang.String r1 = "ExifInterfaceUtils"
            boolean r2 = r9.f50374i
            r3 = 0
            if (r2 != 0) goto Lb
            goto La0
        Lb:
            byte[] r2 = r9.n
            if (r2 == 0) goto L10
            return r2
        L10:
            android.content.res.AssetManager$AssetInputStream r2 = r9.f50368c     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            if (r2 == 0) goto L2d
            boolean r4 = r2.markSupported()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L26
            if (r4 == 0) goto L29
            r2.reset()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L26
        L1d:
            r4 = r3
            goto L55
        L1f:
            r4 = move-exception
            r8 = r3
            r3 = r2
            r2 = r4
            r4 = r8
            goto L85
        L26:
            r4 = r3
            goto L93
        L29:
            Rj.J.i(r2)
            return r3
        L2d:
            java.lang.String r2 = r9.f50366a     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            if (r2 == 0) goto L40
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            java.lang.String r4 = r9.f50366a     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            goto L1d
        L39:
            r4 = move-exception
            r2 = r4
            r4 = r3
            goto L85
        L3d:
            r2 = r3
            r4 = r2
            goto L93
        L40:
            java.io.FileDescriptor r2 = r9.f50367b     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            java.io.FileDescriptor r2 = android.system.Os.dup(r2)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
            int r4 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Throwable -> L7e java.lang.Exception -> L82
            r5 = 0
            android.system.Os.lseek(r2, r5, r4)     // Catch: java.lang.Throwable -> L7e java.lang.Exception -> L82
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L7e java.lang.Exception -> L82
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L7e java.lang.Exception -> L82
            r8 = r4
            r4 = r2
            r2 = r8
        L55:
            k2.b r5 = new k2.b     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L93
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L93
            int r6 = r9.f50377l     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L93
            int r7 = r9.f50379p     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L93
            int r6 = r6 + r7
            r5.a(r6)     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L93
            int r6 = r9.m     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L93
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L93
            r5.readFully(r6)     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L93
            r9.n = r6     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L93
            Rj.J.i(r2)
            if (r4 == 0) goto L78
            android.system.Os.close(r4)     // Catch: android.system.ErrnoException -> L74
            return r6
        L74:
            r2 = move-exception
            android.util.Log.e(r1, r0, r2)
        L78:
            return r6
        L79:
            r3 = move-exception
            r8 = r3
            r3 = r2
        L7c:
            r2 = r8
            goto L85
        L7e:
            r4 = move-exception
            r8 = r4
            r4 = r2
            goto L7c
        L82:
            r4 = r2
            r2 = r3
            goto L93
        L85:
            Rj.J.i(r3)
            if (r4 == 0) goto L92
            android.system.Os.close(r4)     // Catch: android.system.ErrnoException -> L8e
            goto L92
        L8e:
            r3 = move-exception
            android.util.Log.e(r1, r0, r3)
        L92:
            throw r2
        L93:
            Rj.J.i(r2)
            if (r4 == 0) goto La0
            android.system.Os.close(r4)     // Catch: android.system.ErrnoException -> L9c
            goto La0
        L9c:
            r2 = move-exception
            android.util.Log.e(r1, r0, r2)
        La0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C4008h.n():byte[]");
    }

    public final void o(C4002b c4002b) {
        if (f50361v) {
            Objects.toString(c4002b);
        }
        c4002b.f50315c = ByteOrder.LITTLE_ENDIAN;
        c4002b.a(f50338I.length);
        int readInt = c4002b.readInt() + 8;
        byte[] bArr = f50339J;
        c4002b.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                c4002b.readFully(bArr2);
                int readInt2 = c4002b.readInt();
                int i10 = length + 8;
                if (Arrays.equals(f50340K, bArr2)) {
                    byte[] bArr3 = new byte[readInt2];
                    c4002b.readFully(bArr3);
                    byte[] bArr4 = c0;
                    if (J.P(bArr3, bArr4)) {
                        bArr3 = Arrays.copyOfRange(bArr3, bArr4.length, readInt2);
                    }
                    this.f50379p = i10;
                    w(0, bArr3);
                    F(new C4002b(bArr3));
                    return;
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                length = i10 + readInt2;
                if (length == readInt) {
                    return;
                }
                if (length > readInt) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                c4002b.a(readInt2);
            } catch (EOFException e10) {
                throw new IOException("Encountered corrupt WebP file.", e10);
            }
        }
    }

    public final void q(C4002b c4002b, HashMap hashMap) {
        C4004d c4004d = (C4004d) hashMap.get("JPEGInterchangeFormat");
        C4004d c4004d2 = (C4004d) hashMap.get("JPEGInterchangeFormatLength");
        if (c4004d == null || c4004d2 == null) {
            return;
        }
        int i10 = c4004d.i(this.f50373h);
        int i11 = c4004d2.i(this.f50373h);
        if (this.f50369d == 7) {
            i10 += this.f50380q;
        }
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        this.f50374i = true;
        if (this.f50366a == null && this.f50368c == null && this.f50367b == null) {
            byte[] bArr = new byte[i11];
            c4002b.a(i10);
            c4002b.readFully(bArr);
            this.n = bArr;
        }
        this.f50377l = i10;
        this.m = i11;
    }

    public final boolean r(HashMap hashMap) {
        C4004d c4004d = (C4004d) hashMap.get("ImageLength");
        C4004d c4004d2 = (C4004d) hashMap.get("ImageWidth");
        if (c4004d == null || c4004d2 == null) {
            return false;
        }
        return c4004d.i(this.f50373h) <= 512 && c4004d2.i(this.f50373h) <= 512;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(java.io.InputStream r9) {
        /*
            r8 = this;
            boolean r0 = k2.C4008h.f50361v
            r1 = 0
            r2 = r1
        L4:
            k2.e[][] r3 = k2.C4008h.f50351V     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            int r3 = r3.length     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            if (r2 >= r3) goto L1e
            java.util.HashMap[] r3 = r8.f50371f     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r4.<init>()     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r3[r2] = r4     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            int r2 = r2 + 1
            goto L4
        L15:
            r9 = move-exception
            goto Lb4
        L18:
            r9 = move-exception
            goto Laa
        L1b:
            r9 = move-exception
            goto Laa
        L1e:
            boolean r2 = r8.f50370e
            if (r2 != 0) goto L30
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r4 = 5000(0x1388, float:7.006E-42)
            r3.<init>(r9, r4)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            int r9 = r8.g(r3)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r8.f50369d = r9     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r9 = r3
        L30:
            int r3 = r8.f50369d     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r4 = 14
            r5 = 13
            r6 = 9
            r7 = 4
            if (r3 == r7) goto L83
            if (r3 == r6) goto L83
            if (r3 == r5) goto L83
            if (r3 != r4) goto L42
            goto L83
        L42:
            k2.g r1 = new k2.g     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            if (r2 == 0) goto L58
            boolean r9 = r8.m(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            if (r9 != 0) goto L79
            r8.a()
            if (r0 == 0) goto Lc5
            r8.u()
            return
        L58:
            int r9 = r8.f50369d     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r2 = 12
            if (r9 == r2) goto L76
            r2 = 15
            if (r9 != r2) goto L63
            goto L76
        L63:
            r2 = 7
            if (r9 != r2) goto L6a
            r8.h(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L79
        L6a:
            r2 = 10
            if (r9 != r2) goto L72
            r8.l(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L79
        L72:
            r8.k(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto L79
        L76:
            r8.e(r1, r9)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
        L79:
            int r9 = r8.f50379p     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            long r2 = (long) r9     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r1.b(r2)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r8.F(r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto La1
        L83:
            k2.b r2 = new k2.b     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            int r9 = r8.f50369d     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            if (r9 != r7) goto L90
            r8.f(r2, r1, r1)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto La1
        L90:
            if (r9 != r5) goto L96
            r8.i(r2)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto La1
        L96:
            if (r9 != r6) goto L9c
            r8.j(r2)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
            goto La1
        L9c:
            if (r9 != r4) goto La1
            r8.o(r2)     // Catch: java.lang.Throwable -> L15 java.lang.UnsupportedOperationException -> L18 java.io.IOException -> L1b
        La1:
            r8.a()
            if (r0 == 0) goto Lc5
            r8.u()
            return
        Laa:
            if (r0 == 0) goto Lbd
            java.lang.String r1 = "ExifInterface"
            java.lang.String r2 = "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface."
            android.util.Log.w(r1, r2, r9)     // Catch: java.lang.Throwable -> L15
            goto Lbd
        Lb4:
            r8.a()
            if (r0 == 0) goto Lbc
            r8.u()
        Lbc:
            throw r9
        Lbd:
            r8.a()
            if (r0 == 0) goto Lc5
            r8.u()
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C4008h.s(java.io.InputStream):void");
    }

    public final void t(C4007g c4007g) {
        ByteOrder v10 = v(c4007g);
        this.f50373h = v10;
        c4007g.f50315c = v10;
        int readUnsignedShort = c4007g.readUnsignedShort();
        int i10 = this.f50369d;
        if (i10 != 7 && i10 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = c4007g.readInt();
        if (readInt < 8) {
            throw new IOException(j0.f.f(readInt, "Invalid first Ifd offset: "));
        }
        int i11 = readInt - 8;
        if (i11 > 0) {
            c4007g.a(i11);
        }
    }

    public final void u() {
        int i10 = 0;
        while (true) {
            HashMap[] hashMapArr = this.f50371f;
            if (i10 >= hashMapArr.length) {
                return;
            }
            hashMapArr[i10].size();
            for (Map.Entry entry : hashMapArr[i10].entrySet()) {
                C4004d c4004d = (C4004d) entry.getValue();
                c4004d.toString();
                c4004d.j(this.f50373h);
            }
            i10++;
        }
    }

    public final void w(int i10, byte[] bArr) {
        C4007g c4007g = new C4007g(bArr);
        t(c4007g);
        x(c4007g, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(k2.C4007g r27, int r28) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C4008h.x(k2.g, int):void");
    }

    public final void y(String str) {
        for (int i10 = 0; i10 < f50351V.length; i10++) {
            this.f50371f[i10].remove(str);
        }
    }

    public final void z(int i10, String str, String str2) {
        HashMap[] hashMapArr = this.f50371f;
        if (hashMapArr[i10].isEmpty() || hashMapArr[i10].get(str) == null) {
            return;
        }
        HashMap hashMap = hashMapArr[i10];
        hashMap.put(str2, (C4004d) hashMap.get(str));
        hashMapArr[i10].remove(str);
    }

    public C4008h(InputStream inputStream) {
        C4005e[][] c4005eArr = f50351V;
        this.f50371f = new HashMap[c4005eArr.length];
        this.f50372g = new HashSet(c4005eArr.length);
        this.f50373h = ByteOrder.BIG_ENDIAN;
        this.f50366a = null;
        this.f50370e = false;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f50368c = (AssetManager.AssetInputStream) inputStream;
            this.f50367b = null;
        } else {
            if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                try {
                    Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                    this.f50368c = null;
                    this.f50367b = fileInputStream.getFD();
                } catch (Exception unused) {
                }
            }
            this.f50368c = null;
            this.f50367b = null;
        }
        s(inputStream);
    }
}
