package z2;

import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C2132b7;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.mp4parser.boxes.dolby.AC3SpecificBox;
import org.mp4parser.boxes.dolby.EC3SpecificBox;
import org.mp4parser.boxes.iso14496.part30.WebVTTSampleEntry;
import org.mp4parser.boxes.iso14496.part30.XMLSubtitleSampleEntry;
import org.mp4parser.boxes.sampleentry.AudioSampleEntry;
import org.mp4parser.boxes.sampleentry.VisualSampleEntry;

/* loaded from: classes.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f58762a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f58763b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    public static boolean a(String str, String str2) {
        C2132b7 g8;
        int a2;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/mp4a-latm":
                if (str2 != null && (g8 = g(str2)) != null && (a2 = g8.a()) != 0 && a2 != 16) {
                }
                break;
        }
        return false;
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C2.P.b0(str)) {
            String e10 = e(str2);
            if (e10 != null && k(e10)) {
                return e10;
            }
        }
        return null;
    }

    public static String c(String str, String str2) {
        if (str != null && str2 != null) {
            String[] b0 = C2.P.b0(str);
            StringBuilder sb2 = new StringBuilder();
            for (String str3 : b0) {
                if (str2.equals(e(str3))) {
                    if (sb2.length() > 0) {
                        sb2.append(",");
                    }
                    sb2.append(str3);
                }
            }
            if (sb2.length() > 0) {
                return sb2.toString();
            }
        }
        return null;
    }

    public static int d(String str, String str2) {
        C2132b7 g8;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (g8 = g(str2)) == null) {
                    return 0;
                }
                return g8.a();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    public static String e(String str) {
        C2132b7 g8;
        String str2 = null;
        if (str != null) {
            String C02 = za.f.C0(str.trim());
            if (C02.startsWith(VisualSampleEntry.TYPE3) || C02.startsWith(VisualSampleEntry.TYPE4)) {
                return "video/avc";
            }
            if (C02.startsWith(VisualSampleEntry.TYPE7) || C02.startsWith(VisualSampleEntry.TYPE6)) {
                return "video/hevc";
            }
            if (C02.startsWith("dvav") || C02.startsWith("dva1") || C02.startsWith("dvhe") || C02.startsWith("dvh1")) {
                return "video/dolby-vision";
            }
            if (C02.startsWith("av01")) {
                return "video/av01";
            }
            if (C02.startsWith("vp9") || C02.startsWith("vp09")) {
                return "video/x-vnd.on2.vp9";
            }
            if (C02.startsWith("vp8") || C02.startsWith("vp08")) {
                return "video/x-vnd.on2.vp8";
            }
            if (C02.startsWith(AudioSampleEntry.TYPE3)) {
                if (C02.startsWith("mp4a.") && (g8 = g(C02)) != null) {
                    str2 = f(g8.f30155a);
                }
                return str2 == null ? "audio/mp4a-latm" : str2;
            }
            if (C02.startsWith("mha1")) {
                return "audio/mha1";
            }
            if (C02.startsWith("mhm1")) {
                return "audio/mhm1";
            }
            if (C02.startsWith(AudioSampleEntry.TYPE8) || C02.startsWith(AC3SpecificBox.TYPE)) {
                return "audio/ac3";
            }
            if (C02.startsWith(AudioSampleEntry.TYPE9) || C02.startsWith(EC3SpecificBox.TYPE)) {
                return "audio/eac3";
            }
            if (C02.startsWith("ec+3")) {
                return "audio/eac3-joc";
            }
            if (C02.startsWith("ac-4") || C02.startsWith("dac4")) {
                return "audio/ac4";
            }
            if (C02.startsWith("dtsc")) {
                return "audio/vnd.dts";
            }
            if (C02.startsWith(AudioSampleEntry.TYPE13)) {
                return "audio/vnd.dts.hd;profile=lbr";
            }
            if (C02.startsWith(AudioSampleEntry.TYPE12) || C02.startsWith(AudioSampleEntry.TYPE11)) {
                return "audio/vnd.dts.hd";
            }
            if (C02.startsWith("dtsx")) {
                return "audio/vnd.dts.uhd;profile=p2";
            }
            if (C02.startsWith("opus")) {
                return "audio/opus";
            }
            if (C02.startsWith("vorbis")) {
                return "audio/vorbis";
            }
            if (C02.startsWith("flac")) {
                return "audio/flac";
            }
            if (C02.startsWith(XMLSubtitleSampleEntry.TYPE)) {
                return "application/ttml+xml";
            }
            if (C02.startsWith(WebVTTSampleEntry.TYPE)) {
                return "text/vtt";
            }
            if (C02.contains("cea708")) {
                return "application/cea-708";
            }
            if (C02.contains("eia608") || C02.contains("cea608")) {
                return "application/cea-608";
            }
            ArrayList arrayList = f58762a;
            if (arrayList.size() > 0) {
                A.B.u(arrayList.get(0));
                throw null;
            }
        }
        return null;
    }

    public static String f(int i10) {
        if (i10 == 32) {
            return "video/mp4v-es";
        }
        if (i10 == 33) {
            return "video/avc";
        }
        if (i10 == 35) {
            return "video/hevc";
        }
        if (i10 == 64) {
            return "audio/mp4a-latm";
        }
        if (i10 == 163) {
            return "video/wvc1";
        }
        if (i10 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i10 == 221) {
            return "audio/vorbis";
        }
        if (i10 == 165) {
            return "audio/ac3";
        }
        if (i10 == 166) {
            return "audio/eac3";
        }
        switch (i10) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case LocationRequest.PRIORITY_LOW_POWER /* 104 */:
                return "audio/mp4a-latm";
            case LocationRequest.PRIORITY_NO_POWER /* 105 */:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i10) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    public static C2132b7 g(String str) {
        Matcher matcher = f58763b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        group.getClass();
        String group2 = matcher.group(2);
        try {
            return new C2132b7(Integer.parseInt(group, 16), group2 != null ? Integer.parseInt(group2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static String h(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    public static int i(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (k(str)) {
            return 1;
        }
        if (o(str)) {
            return 2;
        }
        if (n(str)) {
            return 3;
        }
        if (m(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str) || "application/meta".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        ArrayList arrayList = f58762a;
        if (arrayList.size() <= 0) {
            return -1;
        }
        A.B.u(arrayList.get(0));
        throw null;
    }

    public static String j(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C2.P.b0(str)) {
            String e10 = e(str2);
            if (e10 != null && o(e10)) {
                return e10;
            }
        }
        return null;
    }

    public static boolean k(String str) {
        return "audio".equals(h(str));
    }

    public static boolean l(String str, String str2) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("dvhe") || str.startsWith("dvh1")) {
            return true;
        }
        if (str2 == null) {
            return false;
        }
        return (str2.startsWith("dvhe") && str.startsWith(VisualSampleEntry.TYPE7)) || (str2.startsWith("dvh1") && str.startsWith(VisualSampleEntry.TYPE6)) || ((str2.startsWith("dvav") && str.startsWith(VisualSampleEntry.TYPE4)) || ((str2.startsWith("dva1") && str.startsWith(VisualSampleEntry.TYPE3)) || (str2.startsWith("dav1") && str.startsWith("av01"))));
    }

    public static boolean m(String str) {
        return "image".equals(h(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean n(String str) {
        return "text".equals(h(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    public static boolean o(String str) {
        return "video".equals(h(str));
    }

    public static String p(String str) {
        String C02;
        if (str == null) {
            return null;
        }
        C02 = za.f.C0(str);
        C02.getClass();
        switch (C02) {
            case "video/x-mvhevc":
                return "video/mv-hevc";
            case "audio/x-flac":
                return "audio/flac";
            case "application/x-mpegurl":
                return "application/x-mpegURL";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mpeg-l1":
                return "audio/mpeg-L1";
            case "audio/mpeg-l2":
                return "audio/mpeg-L2";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return C02;
        }
    }
}
