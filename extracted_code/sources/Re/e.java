package Re;

import A.B;
import B.V0;
import P2.u;
import Rh.C;
import V2.r;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import g0.AbstractC3328c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: h, reason: collision with root package name */
    public static final Logger f14338h = Logger.getLogger(e.class.getName());

    /* renamed from: i, reason: collision with root package name */
    public static final Map f14339i;

    /* renamed from: j, reason: collision with root package name */
    public static final Map f14340j;

    /* renamed from: k, reason: collision with root package name */
    public static final Map f14341k;

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f14342l;
    public static final Pattern m;
    public static final Pattern n;

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f14343o;

    /* renamed from: p, reason: collision with root package name */
    public static final Pattern f14344p;

    /* renamed from: q, reason: collision with root package name */
    public static final Pattern f14345q;

    /* renamed from: r, reason: collision with root package name */
    public static final Pattern f14346r;

    /* renamed from: s, reason: collision with root package name */
    public static final Pattern f14347s;

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f14348t;
    public static final Pattern u;

    /* renamed from: v, reason: collision with root package name */
    public static final Pattern f14349v;

    /* renamed from: w, reason: collision with root package name */
    public static final Pattern f14350w;

    /* renamed from: x, reason: collision with root package name */
    public static final Pattern f14351x;

    /* renamed from: y, reason: collision with root package name */
    public static e f14352y;

    /* renamed from: a, reason: collision with root package name */
    public final r f14353a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f14354b;

    /* renamed from: c, reason: collision with root package name */
    public final u f14355c = new u(8, (byte) 0);

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f14356d = new HashSet(35);

    /* renamed from: e, reason: collision with root package name */
    public final u f14357e = new u(100);

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f14358f = new HashSet(320);

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f14359g = new HashSet();

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(54, "9");
        Collections.unmodifiableMap(hashMap);
        HashSet hashSet = new HashSet();
        hashSet.add(86);
        Collections.unmodifiableSet(hashSet);
        HashSet hashSet2 = new HashSet();
        hashSet2.add(52);
        hashSet2.add(54);
        hashSet2.add(55);
        hashSet2.add(62);
        hashSet2.addAll(hashSet);
        Collections.unmodifiableSet(hashSet2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put('0', '0');
        hashMap2.put('1', '1');
        hashMap2.put('2', '2');
        hashMap2.put('3', '3');
        hashMap2.put('4', '4');
        hashMap2.put('5', '5');
        hashMap2.put('6', '6');
        hashMap2.put('7', '7');
        hashMap2.put('8', '8');
        hashMap2.put('9', '9');
        HashMap hashMap3 = new HashMap(40);
        hashMap3.put('A', '2');
        hashMap3.put('B', '2');
        hashMap3.put('C', '2');
        hashMap3.put('D', '3');
        hashMap3.put('E', '3');
        hashMap3.put('F', '3');
        hashMap3.put('G', '4');
        hashMap3.put('H', '4');
        hashMap3.put('I', '4');
        hashMap3.put('J', '5');
        hashMap3.put('K', '5');
        hashMap3.put('L', '5');
        hashMap3.put('M', '6');
        hashMap3.put('N', '6');
        hashMap3.put('O', '6');
        hashMap3.put('P', '7');
        hashMap3.put('Q', '7');
        hashMap3.put('R', '7');
        hashMap3.put('S', '7');
        hashMap3.put('T', '8');
        hashMap3.put('U', '8');
        hashMap3.put('V', '8');
        hashMap3.put('W', '9');
        hashMap3.put('X', '9');
        hashMap3.put('Y', '9');
        hashMap3.put('Z', '9');
        Map unmodifiableMap = Collections.unmodifiableMap(hashMap3);
        f14340j = unmodifiableMap;
        HashMap hashMap4 = new HashMap(100);
        hashMap4.putAll(unmodifiableMap);
        hashMap4.putAll(hashMap2);
        f14341k = Collections.unmodifiableMap(hashMap4);
        HashMap hashMap5 = new HashMap();
        hashMap5.putAll(hashMap2);
        hashMap5.put('+', '+');
        hashMap5.put('*', '*');
        hashMap5.put('#', '#');
        f14339i = Collections.unmodifiableMap(hashMap5);
        HashMap hashMap6 = new HashMap();
        for (Character ch2 : unmodifiableMap.keySet()) {
            hashMap6.put(Character.valueOf(Character.toLowerCase(ch2.charValue())), ch2);
            hashMap6.put(ch2, ch2);
        }
        hashMap6.putAll(hashMap2);
        hashMap6.put('-', '-');
        hashMap6.put((char) 65293, '-');
        hashMap6.put((char) 8208, '-');
        hashMap6.put((char) 8209, '-');
        hashMap6.put((char) 8210, '-');
        hashMap6.put((char) 8211, '-');
        hashMap6.put((char) 8212, '-');
        hashMap6.put((char) 8213, '-');
        hashMap6.put((char) 8722, '-');
        hashMap6.put('/', '/');
        hashMap6.put((char) 65295, '/');
        hashMap6.put(' ', ' ');
        hashMap6.put((char) 12288, ' ');
        hashMap6.put((char) 8288, ' ');
        hashMap6.put('.', '.');
        hashMap6.put((char) 65294, '.');
        Collections.unmodifiableMap(hashMap6);
        Pattern.compile("[\\d]+(?:[~⁓∼～][\\d]+)?");
        StringBuilder sb2 = new StringBuilder();
        Map map = f14340j;
        sb2.append(Arrays.toString(map.keySet().toArray()).replaceAll("[, \\[\\]]", ""));
        sb2.append(Arrays.toString(map.keySet().toArray()).toLowerCase().replaceAll("[, \\[\\]]", ""));
        String sb3 = sb2.toString();
        f14342l = Pattern.compile("[+＋]+");
        m = Pattern.compile("[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]+");
        n = Pattern.compile("(\\p{Nd})");
        f14343o = Pattern.compile("[+＋\\p{Nd}]");
        f14344p = Pattern.compile("[\\\\/] *x");
        f14345q = Pattern.compile("[[\\P{N}&&\\P{L}]&&[^#]]+$");
        f14346r = Pattern.compile("(?:.*?[A-Za-z]){3}.*");
        String m6 = B.m("\\p{Nd}{2}|[+＋]*+(?:[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～*]*\\p{Nd}){3,}[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～*", sb3, "\\p{Nd}]*");
        String a2 = a(true);
        a(false);
        f14347s = Pattern.compile("^\\+(\\p{Nd}|[\\-\\.\\(\\)]?)*\\p{Nd}(\\p{Nd}|[\\-\\.\\(\\)]?)*$");
        String h6 = j0.f.h(sb3, "\\p{Nd}");
        f14348t = Pattern.compile("^(" + B.o("[", h6, "]+((\\-)*[", h6, "])*") + "\\.)*" + B.o("[", sb3, "]+((\\-)*[", h6, "])*") + "\\.?$");
        StringBuilder sb4 = new StringBuilder("(?:");
        sb4.append(a2);
        sb4.append(")$");
        u = Pattern.compile(sb4.toString(), 66);
        f14349v = Pattern.compile(m6 + "(?:" + a2 + ")?", 66);
        Pattern.compile("(\\D+)");
        f14350w = Pattern.compile("(\\$\\d)");
        f14351x = Pattern.compile("\\(?\\$1\\)?");
        f14352y = null;
    }

    public e(r rVar, HashMap hashMap) {
        this.f14353a = rVar;
        this.f14354b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            List list = (List) entry.getValue();
            if (list.size() == 1 && "001".equals(list.get(0))) {
                this.f14359g.add(entry.getKey());
            } else {
                this.f14358f.addAll(list);
            }
        }
        if (this.f14358f.remove("001")) {
            f14338h.log(Level.WARNING, "invalid metadata (country calling code was mapped to the non-geo entity as well as specific region(s))");
        }
        this.f14356d.addAll((Collection) hashMap.get(1));
    }

    public static int A(StringBuilder sb2, h hVar, int i10) {
        i l10 = l(hVar, i10);
        ArrayList arrayList = l10.f14421c.isEmpty() ? hVar.f14397b.f14421c : l10.f14421c;
        ArrayList arrayList2 = l10.f14422d;
        if (i10 == 3) {
            i l11 = l(hVar, 1);
            if (l11.f14421c.size() == 1 && ((Integer) l11.f14421c.get(0)).intValue() == -1) {
                return A(sb2, hVar, 2);
            }
            i l12 = l(hVar, 2);
            ArrayList arrayList3 = l12.f14421c;
            ArrayList arrayList4 = l12.f14421c;
            boolean z5 = (arrayList3.size() == 1 && ((Integer) arrayList4.get(0)).intValue() == -1) ? false : true;
            ArrayList arrayList5 = l12.f14422d;
            if (z5) {
                ArrayList arrayList6 = new ArrayList(arrayList);
                if (arrayList4.size() == 0) {
                    arrayList4 = hVar.f14397b.f14421c;
                }
                arrayList6.addAll(arrayList4);
                Collections.sort(arrayList6);
                if (arrayList2.isEmpty()) {
                    arrayList2 = arrayList5;
                } else {
                    ArrayList arrayList7 = new ArrayList(arrayList2);
                    arrayList7.addAll(arrayList5);
                    Collections.sort(arrayList7);
                    arrayList2 = arrayList7;
                }
                arrayList = arrayList6;
            }
        }
        if (((Integer) arrayList.get(0)).intValue() == -1) {
            return 5;
        }
        int length = sb2.length();
        if (arrayList2.contains(Integer.valueOf(length))) {
            return 2;
        }
        int intValue = ((Integer) arrayList.get(0)).intValue();
        if (intValue != length) {
            if (intValue > length) {
                return 4;
            }
            if (((Integer) arrayList.get(arrayList.size() - 1)).intValue() < length) {
                return 6;
            }
            if (!arrayList.subList(1, arrayList.size()).contains(Integer.valueOf(length))) {
                return 5;
            }
        }
        return 1;
    }

    public static String a(boolean z5) {
        String str = ";ext=" + b(20);
        String str2 = "[  \\t,]*(?:e?xt(?:ensi(?:ó?|ó))?n?|ｅ?ｘｔｎ?|доб|anexo)[:\\.．]?[  \\t,-]*" + b(20) + "#?";
        String str3 = "[  \\t,]*(?:[xｘ#＃~～]|int|ｉｎｔ)[:\\.．]?[  \\t,-]*" + b(9) + "#?";
        String str4 = "[- ]+" + b(6) + "#";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb2.append(str2);
        sb2.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb2.append(str3);
        String q5 = B.q(sb2, HiAnalyticsConstant.REPORT_VAL_SEPARATOR, str4);
        if (!z5) {
            return q5;
        }
        return q5 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + ("[  \\t]*(?:,{2}|;)[:\\.．]?[  \\t,-]*" + b(15) + "#?") + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + ("[  \\t]*(?:,)+[:\\.．]?[  \\t,-]*" + b(9) + "#?");
    }

    public static String b(int i10) {
        return C.j(i10, "(\\p{Nd}{1,", "})");
    }

    public static a e(String str) {
        return new a(str);
    }

    public static synchronized e g() {
        e eVar;
        synchronized (e.class) {
            try {
                if (f14352y == null) {
                    Te.a aVar = Te.a.f15814d;
                    Ue.a aVar2 = aVar.f15816b;
                    if (aVar2 == null) {
                        throw new IllegalArgumentException("metadataLoader could not be null.");
                    }
                    e eVar2 = new e(new r(aVar.f15817c, aVar2, aVar.f15815a), android.support.v4.media.session.a.u());
                    synchronized (e.class) {
                        f14352y = eVar2;
                    }
                }
                eVar = f14352y;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eVar;
    }

    public static String k(k kVar) {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        if (kVar.f14430f && (i10 = kVar.f14432h) > 0) {
            char[] cArr = new char[i10];
            Arrays.fill(cArr, '0');
            sb2.append(new String(cArr));
        }
        sb2.append(kVar.f14426b);
        return sb2.toString();
    }

    public static i l(h hVar, int i10) {
        switch (AbstractC3328c.d(i10)) {
            case 0:
            case 2:
                return hVar.f14399d;
            case 1:
                return hVar.f14401f;
            case 3:
                return hVar.f14403h;
            case 4:
                return hVar.f14405j;
            case 5:
                return hVar.f14407l;
            case 6:
                return hVar.f14409p;
            case 7:
                return hVar.n;
            case 8:
                return hVar.f14411r;
            case 9:
                return hVar.f14413t;
            case 10:
                return hVar.f14416x;
            default:
                return hVar.f14397b;
        }
    }

    public static void v(StringBuilder sb2) {
        if (f14346r.matcher(sb2).matches()) {
            sb2.replace(0, sb2.length(), x(sb2, f14341k));
        } else {
            sb2.replace(0, sb2.length(), w(sb2));
        }
    }

    public static String w(CharSequence charSequence) {
        StringBuilder sb2 = new StringBuilder(charSequence.length());
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            int digit = Character.digit(charSequence.charAt(i10), 10);
            if (digit != -1) {
                sb2.append(digit);
            }
        }
        return sb2.toString();
    }

    public static String x(CharSequence charSequence, Map map) {
        StringBuilder sb2 = new StringBuilder(charSequence.length());
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            Character ch2 = (Character) map.get(Character.valueOf(Character.toUpperCase(charSequence.charAt(i10))));
            if (ch2 != null) {
                sb2.append(ch2);
            }
        }
        return sb2.toString();
    }

    public static void z(int i10, int i11, StringBuilder sb2) {
        int d7 = AbstractC3328c.d(i11);
        if (d7 == 0) {
            sb2.insert(0, i10).insert(0, '+');
        } else if (d7 == 1) {
            sb2.insert(0, " ").insert(0, i10).insert(0, '+');
        } else {
            if (d7 != 3) {
                return;
            }
            sb2.insert(0, "-").insert(0, i10).insert(0, '+').insert(0, "tel:");
        }
    }

    public final int c(StringBuilder sb2, StringBuilder sb3) {
        if (sb2.length() != 0 && sb2.charAt(0) != '0') {
            int length = sb2.length();
            for (int i10 = 1; i10 <= 3 && i10 <= length; i10++) {
                int parseInt = Integer.parseInt(sb2.substring(0, i10));
                if (this.f14354b.containsKey(Integer.valueOf(parseInt))) {
                    sb3.append(sb2.substring(i10));
                    return parseInt;
                }
            }
        }
        return 0;
    }

    public final String d(k kVar, int i10) {
        u uVar;
        f fVar;
        StringBuilder sb2 = new StringBuilder(20);
        sb2.setLength(0);
        int i11 = kVar.f14425a;
        String k10 = k(kVar);
        if (i10 == 1) {
            sb2.append(k10);
            z(i11, 1, sb2);
        } else if (this.f14354b.containsKey(Integer.valueOf(i11))) {
            h j10 = j(i11, n(i11));
            Iterator it = ((j10.f14394Y.size() == 0 || i10 == 3) ? j10.f14393X : j10.f14394Y).iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                uVar = this.f14357e;
                if (!hasNext) {
                    fVar = null;
                    break;
                }
                fVar = (f) it.next();
                int size = fVar.f14362c.size();
                if (size != 0) {
                    if (!uVar.T((String) fVar.f14362c.get(size - 1)).matcher(k10).lookingAt()) {
                        continue;
                    }
                }
                if (uVar.T(fVar.f14360a).matcher(k10).matches()) {
                    break;
                }
            }
            if (fVar != null) {
                String str = fVar.f14361b;
                Matcher matcher = uVar.T(fVar.f14360a).matcher(k10);
                String str2 = fVar.f14364e;
                k10 = (i10 != 3 || str2 == null || str2.length() <= 0) ? matcher.replaceAll(str) : matcher.replaceAll(f14350w.matcher(str).replaceFirst(str2));
                if (i10 == 4) {
                    Matcher matcher2 = m.matcher(k10);
                    if (matcher2.lookingAt()) {
                        k10 = matcher2.replaceFirst("");
                    }
                    k10 = matcher2.reset(k10).replaceAll("-");
                }
            }
            sb2.append(k10);
            if (kVar.f14427c && kVar.f14428d.length() > 0) {
                if (i10 == 4) {
                    sb2.append(";ext=");
                    sb2.append(kVar.f14428d);
                } else if (j10.f14384P) {
                    sb2.append(j10.f14386Q);
                    sb2.append(kVar.f14428d);
                } else {
                    sb2.append(" ext. ");
                    sb2.append(kVar.f14428d);
                }
            }
            z(i11, i10, sb2);
        } else {
            sb2.append(k10);
        }
        return sb2.toString();
    }

    public final int f(String str) {
        if (str != null && this.f14358f.contains(str)) {
            h i10 = i(str);
            if (i10 != null) {
                return i10.f14377J;
            }
            throw new IllegalArgumentException(C.p("Invalid region code: ", str));
        }
        Level level = Level.WARNING;
        StringBuilder sb2 = new StringBuilder("Invalid or missing region code (");
        if (str == null) {
            str = "null";
        }
        sb2.append(str);
        sb2.append(") provided.");
        f14338h.log(level, sb2.toString());
        return 0;
    }

    public final h h(int i10) {
        if (!this.f14359g.contains(Integer.valueOf(i10))) {
            return null;
        }
        r rVar = this.f14353a;
        rVar.getClass();
        List list = (List) android.support.v4.media.session.a.u().get(Integer.valueOf(i10));
        if (list != null && !list.contains("001")) {
            throw new IllegalArgumentException(i10 + " calling code belongs to a geo entity");
        }
        h hVar = (h) ((ConcurrentHashMap) ((Ve.a) ((r) ((V0) rVar.f16521c).A(((Ve.c) ((Ve.d) rVar.f16520b)).a(Integer.valueOf(i10)))).f16520b).f17033b).get(Integer.valueOf(i10));
        String f6 = j0.f.f(i10, "Missing metadata for country code ");
        if (hVar != null) {
            return hVar;
        }
        throw new c(f6);
    }

    public final h i(String str) {
        if (str == null || !this.f14358f.contains(str)) {
            return null;
        }
        r rVar = this.f14353a;
        rVar.getClass();
        if (str.equals("001")) {
            throw new IllegalArgumentException(str.concat(" region code is a non-geo entity"));
        }
        h hVar = (h) ((ConcurrentHashMap) ((Ve.a) ((r) ((V0) rVar.f16521c).A(((Ve.c) ((Ve.d) rVar.f16520b)).a(str))).f16521c).f17033b).get(str);
        String concat = "Missing metadata for region code ".concat(str);
        if (hVar != null) {
            return hVar;
        }
        throw new c(concat);
    }

    public final h j(int i10, String str) {
        return "001".equals(str) ? h(i10) : i(str);
    }

    public final int m(String str, h hVar) {
        if (!q(str, hVar.f14397b)) {
            return 12;
        }
        if (q(str, hVar.f14405j)) {
            return 5;
        }
        if (q(str, hVar.f14403h)) {
            return 4;
        }
        if (q(str, hVar.f14407l)) {
            return 6;
        }
        if (q(str, hVar.f14409p)) {
            return 7;
        }
        if (q(str, hVar.n)) {
            return 8;
        }
        if (q(str, hVar.f14411r)) {
            return 9;
        }
        if (q(str, hVar.f14413t)) {
            return 10;
        }
        if (q(str, hVar.f14416x)) {
            return 11;
        }
        return q(str, hVar.f14399d) ? (hVar.f14392W || q(str, hVar.f14401f)) ? 3 : 1 : (hVar.f14392W || !q(str, hVar.f14401f)) ? 12 : 2;
    }

    public final String n(int i10) {
        List list = (List) this.f14354b.get(Integer.valueOf(i10));
        return list == null ? "ZZ" : (String) list.get(0);
    }

    public final String o(k kVar) {
        int i10 = kVar.f14425a;
        List<String> list = (List) this.f14354b.get(Integer.valueOf(i10));
        if (list == null) {
            f14338h.log(Level.INFO, "Missing/invalid country_code (" + i10 + ")");
            return null;
        }
        if (list.size() == 1) {
            return (String) list.get(0);
        }
        String k10 = k(kVar);
        for (String str : list) {
            h i11 = i(str);
            if (i11.f14383O0) {
                if (this.f14357e.T(i11.f14385P0).matcher(k10).lookingAt()) {
                    return str;
                }
            } else if (m(k10, i11) != 12) {
                return str;
            }
        }
        return null;
    }

    public final Set p() {
        return Collections.unmodifiableSet(this.f14358f);
    }

    public final boolean q(String str, i iVar) {
        int length = str.length();
        ArrayList arrayList = iVar.f14421c;
        if (arrayList.size() <= 0 || arrayList.contains(Integer.valueOf(length))) {
            return this.f14355c.U(str, iVar);
        }
        return false;
    }

    public final boolean r(k kVar) {
        return s(kVar, o(kVar));
    }

    public final boolean s(k kVar, String str) {
        int i10 = kVar.f14425a;
        h j10 = j(i10, str);
        if (j10 == null) {
            return false;
        }
        if (!"001".equals(str)) {
            h i11 = i(str);
            if (i11 == null) {
                throw new IllegalArgumentException(C.p("Invalid region code: ", str));
            }
            if (i10 != i11.f14377J) {
                return false;
            }
        }
        return m(k(kVar), j10) != 12;
    }

    public final int t(CharSequence charSequence, h hVar, StringBuilder sb2, k kVar) {
        if (charSequence.length() == 0) {
            return 0;
        }
        StringBuilder sb3 = new StringBuilder(charSequence);
        String str = hVar != null ? hVar.f14378K : "NonMatch";
        if (sb3.length() != 0) {
            Matcher matcher = f14342l.matcher(sb3);
            if (matcher.lookingAt()) {
                sb3.delete(0, matcher.end());
                v(sb3);
            } else {
                Pattern T7 = this.f14357e.T(str);
                v(sb3);
                Matcher matcher2 = T7.matcher(sb3);
                if (matcher2.lookingAt()) {
                    int end = matcher2.end();
                    Matcher matcher3 = n.matcher(sb3.substring(end));
                    if (!matcher3.find() || !w(matcher3.group(1)).equals("0")) {
                        sb3.delete(0, end);
                    }
                }
            }
            if (sb3.length() <= 2) {
                throw new d(3, "Phone number had an IDD, but after this was not long enough to be a viable phone number.");
            }
            int c2 = c(sb3, sb2);
            if (c2 == 0) {
                throw new d(1, "Country calling code supplied was not recognised.");
            }
            kVar.f14425a = c2;
            return c2;
        }
        if (hVar != null) {
            int i10 = hVar.f14377J;
            String valueOf = String.valueOf(i10);
            String sb4 = sb3.toString();
            if (sb4.startsWith(valueOf)) {
                StringBuilder sb5 = new StringBuilder(sb4.substring(valueOf.length()));
                i iVar = hVar.f14397b;
                u(sb5, hVar, null);
                u uVar = this.f14355c;
                if ((!uVar.U(sb3, iVar) && uVar.U(sb5, iVar)) || A(sb3, hVar, 12) == 6) {
                    sb2.append((CharSequence) sb5);
                    kVar.f14425a = i10;
                    return i10;
                }
            }
        }
        kVar.f14425a = 0;
        return 0;
    }

    public final void u(StringBuilder sb2, h hVar, StringBuilder sb3) {
        int length = sb2.length();
        String str = hVar.f14389S;
        if (length == 0 || str.length() == 0) {
            return;
        }
        Matcher matcher = this.f14357e.T(str).matcher(sb2);
        if (matcher.lookingAt()) {
            i iVar = hVar.f14397b;
            u uVar = this.f14355c;
            boolean U10 = uVar.U(sb2, iVar);
            int groupCount = matcher.groupCount();
            String str2 = hVar.f14391V;
            if (str2 == null || str2.length() == 0 || matcher.group(groupCount) == null) {
                if (!U10 || uVar.U(sb2.substring(matcher.end()), iVar)) {
                    if (sb3 != null && groupCount > 0 && matcher.group(groupCount) != null) {
                        sb3.append(matcher.group(1));
                    }
                    sb2.delete(0, matcher.end());
                    return;
                }
                return;
            }
            StringBuilder sb4 = new StringBuilder(sb2);
            sb4.replace(0, length, matcher.replaceFirst(str2));
            if (!U10 || uVar.U(sb4.toString(), iVar)) {
                if (sb3 != null && groupCount > 1) {
                    sb3.append(matcher.group(1));
                }
                sb2.replace(0, sb2.length(), sb4.toString());
            }
        }
    }

    public final k y(String str, String str2) {
        String substring;
        CharSequence charSequence;
        int t9;
        k kVar = new k();
        kVar.f14425a = 0;
        kVar.f14426b = 0L;
        String str3 = "";
        kVar.f14428d = "";
        kVar.f14430f = false;
        kVar.f14432h = 1;
        kVar.f14433i = "";
        kVar.f14435k = "";
        kVar.f14434j = 5;
        if (str == null) {
            throw new d(2, "The phone number supplied was null.");
        }
        if (str.length() > 250) {
            throw new d(5, "The string supplied was too long to parse.");
        }
        StringBuilder sb2 = new StringBuilder();
        String str4 = str.toString();
        int indexOf = str4.indexOf(";phone-context=");
        if (indexOf == -1) {
            substring = null;
        } else {
            int i10 = indexOf + 15;
            if (i10 >= str4.length()) {
                substring = "";
            } else {
                int indexOf2 = str4.indexOf(59, i10);
                substring = indexOf2 != -1 ? str4.substring(i10, indexOf2) : str4.substring(i10);
            }
        }
        if (substring != null && (substring.length() == 0 || !(f14347s.matcher(substring).matches() || f14348t.matcher(substring).matches()))) {
            throw new d(2, "The phone-context value is invalid.");
        }
        if (substring != null) {
            if (substring.charAt(0) == '+') {
                sb2.append(substring);
            }
            int indexOf3 = str4.indexOf("tel:");
            sb2.append(str4.substring(indexOf3 >= 0 ? indexOf3 + 4 : 0, indexOf));
        } else {
            Matcher matcher = f14343o.matcher(str4);
            if (matcher.find()) {
                charSequence = str4.subSequence(matcher.start(), str4.length());
                Matcher matcher2 = f14345q.matcher(charSequence);
                if (matcher2.find()) {
                    charSequence = charSequence.subSequence(0, matcher2.start());
                }
                Matcher matcher3 = f14344p.matcher(charSequence);
                if (matcher3.find()) {
                    charSequence = charSequence.subSequence(0, matcher3.start());
                }
            } else {
                charSequence = "";
            }
            sb2.append(charSequence);
        }
        int indexOf4 = sb2.indexOf(";isub=");
        if (indexOf4 > 0) {
            sb2.delete(indexOf4, sb2.length());
        }
        int length = sb2.length();
        Pattern pattern = f14349v;
        if (!(length < 2 ? false : pattern.matcher(sb2).matches())) {
            throw new d(2, "The string supplied did not seem to be a phone number.");
        }
        boolean z5 = str2 != null && this.f14358f.contains(str2);
        Pattern pattern2 = f14342l;
        if (!z5 && (sb2.length() == 0 || !pattern2.matcher(sb2).lookingAt())) {
            throw new d(1, "Missing or invalid default region.");
        }
        Matcher matcher4 = u.matcher(sb2);
        if (matcher4.find()) {
            String substring2 = sb2.substring(0, matcher4.start());
            if (substring2.length() < 2 ? false : pattern.matcher(substring2).matches()) {
                int groupCount = matcher4.groupCount();
                int i11 = 1;
                while (true) {
                    if (i11 > groupCount) {
                        break;
                    }
                    if (matcher4.group(i11) != null) {
                        str3 = matcher4.group(i11);
                        sb2.delete(matcher4.start(), sb2.length());
                        break;
                    }
                    i11++;
                }
            }
        }
        if (str3.length() > 0) {
            kVar.f14427c = true;
            kVar.f14428d = str3;
        }
        h i12 = i(str2);
        StringBuilder sb3 = new StringBuilder();
        try {
            t9 = t(sb2, i12, sb3, kVar);
        } catch (d e10) {
            Matcher matcher5 = pattern2.matcher(sb2);
            int i13 = e10.f14336a;
            if (i13 != 1 || !matcher5.lookingAt()) {
                throw new d(i13, e10.getMessage());
            }
            t9 = t(sb2.substring(matcher5.end()), i12, sb3, kVar);
            if (t9 == 0) {
                throw new d(1, "Could not interpret numbers after plus-sign.");
            }
        }
        if (t9 != 0) {
            String n3 = n(t9);
            if (!n3.equals(str2)) {
                i12 = j(t9, n3);
            }
        } else {
            v(sb2);
            sb3.append((CharSequence) sb2);
            if (str2 != null) {
                kVar.f14425a = i12.f14377J;
            }
        }
        if (sb3.length() < 2) {
            throw new d(4, "The string supplied is too short to be a phone number.");
        }
        if (i12 != null) {
            StringBuilder sb4 = new StringBuilder();
            StringBuilder sb5 = new StringBuilder(sb3);
            u(sb5, i12, sb4);
            int A9 = A(sb5, i12, 12);
            if (A9 != 4 && A9 != 2 && A9 != 5) {
                sb3 = sb5;
            }
        }
        int length2 = sb3.length();
        if (length2 < 2) {
            throw new d(4, "The string supplied is too short to be a phone number.");
        }
        if (length2 > 17) {
            throw new d(5, "The string supplied is too long to be a phone number.");
        }
        if (sb3.length() > 1 && sb3.charAt(0) == '0') {
            kVar.f14429e = true;
            kVar.f14430f = true;
            int i14 = 1;
            while (i14 < sb3.length() - 1 && sb3.charAt(i14) == '0') {
                i14++;
            }
            if (i14 != 1) {
                kVar.f14431g = true;
                kVar.f14432h = i14;
            }
        }
        kVar.f14426b = Long.parseLong(sb3.toString());
        return kVar;
    }
}
