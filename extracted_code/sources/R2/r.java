package R2;

import C2.P;
import android.util.Base64;
import androidx.media3.common.DrmInitData;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import z2.AbstractC5381g;
import z2.F;

/* loaded from: classes3.dex */
public final class r implements g3.r {

    /* renamed from: a, reason: collision with root package name */
    public final o f13429a;

    /* renamed from: b, reason: collision with root package name */
    public final l f13430b;

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f13396c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f13398d = Pattern.compile("VIDEO=\"((?:.|\f)+?)\"");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f13400e = Pattern.compile("AUDIO=\"((?:.|\f)+?)\"");

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f13402f = Pattern.compile("SUBTITLES=\"((?:.|\f)+?)\"");

    /* renamed from: g, reason: collision with root package name */
    public static final Pattern f13404g = Pattern.compile("CLOSED-CAPTIONS=\"((?:.|\f)+?)\"");

    /* renamed from: h, reason: collision with root package name */
    public static final Pattern f13406h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: i, reason: collision with root package name */
    public static final Pattern f13408i = Pattern.compile("CHANNELS=\"((?:.|\f)+?)\"");

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f13410j = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f13412k = Pattern.compile("CODECS=\"((?:.|\f)+?)\"");

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f13414l = Pattern.compile("SUPPLEMENTAL-CODECS=\"((?:.|\f)+?)\"");
    public static final Pattern m = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern n = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f13418o = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: p, reason: collision with root package name */
    public static final Pattern f13419p = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: q, reason: collision with root package name */
    public static final Pattern f13420q = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");

    /* renamed from: r, reason: collision with root package name */
    public static final Pattern f13421r = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: s, reason: collision with root package name */
    public static final Pattern f13422s = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f13423t = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern u = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: v, reason: collision with root package name */
    public static final Pattern f13424v = a("CAN-SKIP-DATERANGES");

    /* renamed from: w, reason: collision with root package name */
    public static final Pattern f13425w = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: x, reason: collision with root package name */
    public static final Pattern f13426x = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: y, reason: collision with root package name */
    public static final Pattern f13427y = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: z, reason: collision with root package name */
    public static final Pattern f13428z = a("CAN-BLOCK-RELOAD");

    /* renamed from: A, reason: collision with root package name */
    public static final Pattern f13358A = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: B, reason: collision with root package name */
    public static final Pattern f13359B = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: C, reason: collision with root package name */
    public static final Pattern f13360C = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: D, reason: collision with root package name */
    public static final Pattern f13361D = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: E, reason: collision with root package name */
    public static final Pattern f13362E = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: F, reason: collision with root package name */
    public static final Pattern f13363F = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: G, reason: collision with root package name */
    public static final Pattern f13364G = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: H, reason: collision with root package name */
    public static final Pattern f13365H = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: I, reason: collision with root package name */
    public static final Pattern f13366I = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: J, reason: collision with root package name */
    public static final Pattern f13367J = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: K, reason: collision with root package name */
    public static final Pattern f13368K = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: L, reason: collision with root package name */
    public static final Pattern f13369L = Pattern.compile("KEYFORMAT=\"((?:.|\f)+?)\"");

    /* renamed from: M, reason: collision with root package name */
    public static final Pattern f13370M = Pattern.compile("KEYFORMATVERSIONS=\"((?:.|\f)+?)\"");

    /* renamed from: N, reason: collision with root package name */
    public static final Pattern f13371N = Pattern.compile("URI=\"((?:.|\f)+?)\"");

    /* renamed from: O, reason: collision with root package name */
    public static final Pattern f13372O = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: P, reason: collision with root package name */
    public static final Pattern f13374P = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: Q, reason: collision with root package name */
    public static final Pattern f13376Q = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: R, reason: collision with root package name */
    public static final Pattern f13378R = Pattern.compile("LANGUAGE=\"((?:.|\f)+?)\"");

    /* renamed from: S, reason: collision with root package name */
    public static final Pattern f13380S = Pattern.compile("NAME=\"((?:.|\f)+?)\"");

    /* renamed from: T, reason: collision with root package name */
    public static final Pattern f13382T = Pattern.compile("GROUP-ID=\"((?:.|\f)+?)\"");

    /* renamed from: V, reason: collision with root package name */
    public static final Pattern f13385V = Pattern.compile("CHARACTERISTICS=\"((?:.|\f)+?)\"");

    /* renamed from: W, reason: collision with root package name */
    public static final Pattern f13386W = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: X, reason: collision with root package name */
    public static final Pattern f13388X = a("AUTOSELECT");

    /* renamed from: Y, reason: collision with root package name */
    public static final Pattern f13390Y = a("DEFAULT");

    /* renamed from: Z, reason: collision with root package name */
    public static final Pattern f13392Z = a("FORCED");

    /* renamed from: O0, reason: collision with root package name */
    public static final Pattern f13373O0 = a("INDEPENDENT");

    /* renamed from: P0, reason: collision with root package name */
    public static final Pattern f13375P0 = a("GAP");

    /* renamed from: Q0, reason: collision with root package name */
    public static final Pattern f13377Q0 = a("PRECISE");

    /* renamed from: R0, reason: collision with root package name */
    public static final Pattern f13379R0 = Pattern.compile("VALUE=\"((?:.|\f)+?)\"");

    /* renamed from: S0, reason: collision with root package name */
    public static final Pattern f13381S0 = Pattern.compile("IMPORT=\"((?:.|\f)+?)\"");

    /* renamed from: T0, reason: collision with root package name */
    public static final Pattern f13383T0 = Pattern.compile("[:,]ID=\"((?:.|\f)+?)\"");

    /* renamed from: U0, reason: collision with root package name */
    public static final Pattern f13384U0 = Pattern.compile("CLASS=\"((?:.|\f)+?)\"");
    public static final Pattern V0 = Pattern.compile("START-DATE=\"((?:.|\f)+?)\"");

    /* renamed from: W0, reason: collision with root package name */
    public static final Pattern f13387W0 = Pattern.compile("CUE=\"((?:.|\f)+?)\"");

    /* renamed from: X0, reason: collision with root package name */
    public static final Pattern f13389X0 = Pattern.compile("END-DATE=\"((?:.|\f)+?)\"");

    /* renamed from: Y0, reason: collision with root package name */
    public static final Pattern f13391Y0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");

    /* renamed from: Z0, reason: collision with root package name */
    public static final Pattern f13393Z0 = a("END-ON-NEXT");

    /* renamed from: a1, reason: collision with root package name */
    public static final Pattern f13394a1 = Pattern.compile("X-ASSET-URI=\"((?:.|\f)+?)\"");

    /* renamed from: b1, reason: collision with root package name */
    public static final Pattern f13395b1 = Pattern.compile("X-ASSET-LIST=\"((?:.|\f)+?)\"");

    /* renamed from: c1, reason: collision with root package name */
    public static final Pattern f13397c1 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: d1, reason: collision with root package name */
    public static final Pattern f13399d1 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");

    /* renamed from: e1, reason: collision with root package name */
    public static final Pattern f13401e1 = Pattern.compile("X-SNAP=\"((?:.|\f)+?)\"");

    /* renamed from: f1, reason: collision with root package name */
    public static final Pattern f13403f1 = Pattern.compile("X-RESTRICT=\"((?:.|\f)+?)\"");

    /* renamed from: g1, reason: collision with root package name */
    public static final Pattern f13405g1 = Pattern.compile("X-CONTENT-MAY-VARY=\"((?:.|\f)+?)\"");

    /* renamed from: h1, reason: collision with root package name */
    public static final Pattern f13407h1 = Pattern.compile("X-TIMELINE-OCCUPIES=\"((?:.|\f)+?)\"");

    /* renamed from: i1, reason: collision with root package name */
    public static final Pattern f13409i1 = Pattern.compile("X-TIMELINE-STYLE=\"((?:.|\f)+?)\"");

    /* renamed from: j1, reason: collision with root package name */
    public static final Pattern f13411j1 = Pattern.compile("X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b");

    /* renamed from: k1, reason: collision with root package name */
    public static final Pattern f13413k1 = Pattern.compile("X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b");

    /* renamed from: l1, reason: collision with root package name */
    public static final Pattern f13415l1 = Pattern.compile("X-SKIP-CONTROL-LABEL-ID=\"((?:.|\f)+?)\"");

    /* renamed from: m1, reason: collision with root package name */
    public static final Pattern f13416m1 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* renamed from: n1, reason: collision with root package name */
    public static final Pattern f13417n1 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public r() {
        this(o.f13346l, null);
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static DrmInitData b(String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i10 = 0; i10 < schemeDataArr.length; i10++) {
            DrmInitData.SchemeData schemeData = schemeDataArr[i10];
            schemeDataArr2[i10] = new DrmInitData.SchemeData(schemeData.f21774b, schemeData.f21775c, schemeData.f21776d, null);
        }
        return new DrmInitData(str, true, schemeDataArr2);
    }

    public static DrmInitData.SchemeData c(String str, String str2, HashMap hashMap) {
        String i10 = i(str, f13370M, "1", hashMap);
        boolean equals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = f13371N;
        if (equals) {
            String j10 = j(str, pattern, hashMap);
            return new DrmInitData.SchemeData(AbstractC5381g.f58886d, null, "video/mp4", Base64.decode(j10.substring(j10.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = AbstractC5381g.f58886d;
            String str3 = P.f2293a;
            return new DrmInitData.SchemeData(uuid, null, "hls", str.getBytes(StandardCharsets.UTF_8));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(i10)) {
            return null;
        }
        String j11 = j(str, pattern, hashMap);
        byte[] decode = Base64.decode(j11.substring(j11.indexOf(44)), 0);
        UUID uuid2 = AbstractC5381g.f58887e;
        return new DrmInitData.SchemeData(uuid2, null, "video/mp4", io.sentry.config.a.u(uuid2, null, decode));
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x08ed, code lost:
    
        if (r7.equals(r14) != false) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0909, code lost:
    
        if (r7.equals(r15) != false) goto L354;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:240:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x091d  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0931  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0957  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0aef  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0afd  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0b15  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0b2b  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0b4a  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0b69  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0b88  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0bad  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0be1  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0be9  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0c08  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0c29  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0c61  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0ce8  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0cfc  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0d10  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0d28  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0d47  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0d64  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0c9c  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0b01  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0af6  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0923  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0e28  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0e5b  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0e5e  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0e41  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x0fc4  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x0fc7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static R2.l d(R2.o r131, R2.l r132, com.google.android.gms.auth.api.signin.internal.i r133, java.lang.String r134) {
        /*
            Method dump skipped, instructions count: 4214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R2.r.d(R2.o, R2.l, com.google.android.gms.auth.api.signin.internal.i, java.lang.String):R2.l");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0231, code lost:
    
        if (r3 > 0) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x025f  */
    /* JADX WARN: Type inference failed for: r43v3 */
    /* JADX WARN: Type inference failed for: r43v5 */
    /* JADX WARN: Type inference failed for: r43v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static R2.o e(com.google.android.gms.auth.api.signin.internal.i r43, java.lang.String r44) {
        /*
            Method dump skipped, instructions count: 1616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R2.r.e(com.google.android.gms.auth.api.signin.internal.i, java.lang.String):R2.o");
    }

    public static boolean f(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    public static double g(String str, Pattern pattern, double d7) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d7;
        }
        String group = matcher.group(1);
        group.getClass();
        return Double.parseDouble(group);
    }

    public static long h(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -1L;
        }
        String group = matcher.group(1);
        group.getClass();
        return Long.parseLong(group);
    }

    public static String i(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : l(str2, map);
    }

    public static String j(String str, Pattern pattern, Map map) {
        String i10 = i(str, pattern, null, map);
        if (i10 != null) {
            return i10;
        }
        throw F.b("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    public static String l(String str, Map map) {
        Matcher matcher = f13416m1.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(1);
            if (map.containsKey(group)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(group)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0069 A[Catch: all -> 0x0096, LOOP:0: B:13:0x0069->B:38:0x0069, LOOP_START, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:13:0x0069, B:15:0x006f, B:18:0x007a, B:53:0x0082, B:20:0x0098, B:22:0x00a0, B:24:0x00a8, B:26:0x00b0, B:28:0x00b8, B:30:0x00c0, B:32:0x00c8, B:34:0x00d0, B:36:0x00d9, B:41:0x00dd, B:62:0x00ff, B:63:0x0105, B:67:0x0030, B:69:0x0036, B:74:0x003f, B:76:0x0048, B:81:0x0051, B:83:0x0057, B:85:0x005d, B:87:0x0062), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ff A[Catch: all -> 0x0096, TRY_ENTER, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:13:0x0069, B:15:0x006f, B:18:0x007a, B:53:0x0082, B:20:0x0098, B:22:0x00a0, B:24:0x00a8, B:26:0x00b0, B:28:0x00b8, B:30:0x00c0, B:32:0x00c8, B:34:0x00d0, B:36:0x00d9, B:41:0x00dd, B:62:0x00ff, B:63:0x0105, B:67:0x0030, B:69:0x0036, B:74:0x003f, B:76:0x0048, B:81:0x0051, B:83:0x0057, B:85:0x005d, B:87:0x0062), top: B:2:0x000f }] */
    @Override // g3.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(android.net.Uri r7, F2.j r8) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R2.r.k(android.net.Uri, F2.j):java.lang.Object");
    }

    public r(o oVar, l lVar) {
        this.f13429a = oVar;
        this.f13430b = lVar;
    }
}
