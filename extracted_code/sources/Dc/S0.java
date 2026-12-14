package dc;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.firebase.messaging.C2637g;
import com.huawei.hms.flutter.map.constants.Param;
import com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.CopyAndPayFragment;
import io.sentry.Breadcrumb;
import io.sentry.protocol.User;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import qj.AbstractC4667a;
import xb.C5194a;

/* loaded from: classes3.dex */
public final class S0 extends AbstractC2947z0 {

    /* renamed from: d, reason: collision with root package name */
    public static final List f41992d = Arrays.asList("detail", "checkout", "checkout_option", "click", "add", "remove", "purchase", "refund");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f41993e = Pattern.compile("dimension(\\d+)");

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f41994f = Pattern.compile("metric(\\d+)");

    /* renamed from: g, reason: collision with root package name */
    public static final Set f41995g = CollectionUtils.setOf("", "0", "false");

    /* renamed from: h, reason: collision with root package name */
    public static final Map f41996h = CollectionUtils.mapOf("transactionId", "&ti", "transactionAffiliation", "&ta", "transactionTax", "&tt", "transactionShipping", "&ts", "transactionTotal", "&tr", "transactionCurrency", "&cu");

    /* renamed from: i, reason: collision with root package name */
    public static final Map f41997i = CollectionUtils.mapOf("name", "&in", "sku", "&ic", Breadcrumb.JsonKeys.CATEGORY, "&iv", "price", "&ip", "quantity", "&iq", "currency", "&cu");

    /* renamed from: a, reason: collision with root package name */
    public final C2637g f41998a;

    /* renamed from: b, reason: collision with root package name */
    public final C2906e0 f41999b;

    /* renamed from: c, reason: collision with root package name */
    public HashMap f42000c;

    public S0(Context context, C2906e0 c2906e0) {
        C2637g c2637g = new C2637g(1, false);
        c2637g.f33119c = context;
        this.f41999b = c2906e0;
        this.f41998a = c2637g;
    }

    public static LinkedHashMap c(j1 j1Var) {
        Preconditions.checkNotNull(j1Var);
        Preconditions.checkArgument(j1Var instanceof q1);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Serializable K5 = AbstractC2931r0.K(AbstractC2931r0.M(j1Var));
        Preconditions.checkState(K5 instanceof Map);
        for (Map.Entry entry : ((Map) K5).entrySet()) {
            linkedHashMap.put(entry.getKey().toString(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    public static LinkedHashMap d(j1 j1Var) {
        LinkedHashMap c2 = c(j1Var);
        String str = (String) c2.get("&aip");
        if (str != null && f41995g.contains(str.toLowerCase())) {
            c2.remove("&aip");
        }
        return c2;
    }

    public static C5194a e(Map map) {
        C5194a c5194a = new C5194a();
        c5194a.f57505a = new HashMap();
        Object obj = map.get(User.JsonKeys.ID);
        if (obj != null) {
            c5194a.a(User.JsonKeys.ID, String.valueOf(obj));
        }
        Object obj2 = map.get("name");
        if (obj2 != null) {
            c5194a.a("nm", String.valueOf(obj2));
        }
        Object obj3 = map.get(CopyAndPayFragment.BRAND_KEY);
        if (obj3 != null) {
            c5194a.a("br", String.valueOf(obj3));
        }
        Object obj4 = map.get(Breadcrumb.JsonKeys.CATEGORY);
        if (obj4 != null) {
            c5194a.a("ca", String.valueOf(obj4));
        }
        Object obj5 = map.get("variant");
        if (obj5 != null) {
            c5194a.a("va", String.valueOf(obj5));
        }
        Object obj6 = map.get("coupon");
        if (obj6 != null) {
            c5194a.a("cc", String.valueOf(obj6));
        }
        Object obj7 = map.get(Param.POSITION);
        if (obj7 != null) {
            c5194a.a("ps", Integer.toString(g(obj7).intValue()));
        }
        Object obj8 = map.get("price");
        if (obj8 != null) {
            c5194a.a("pr", Double.toString(f(obj8).doubleValue()));
        }
        Object obj9 = map.get("quantity");
        if (obj9 != null) {
            c5194a.a("qt", Integer.toString(g(obj9).intValue()));
        }
        for (String str : map.keySet()) {
            Matcher matcher = f41993e.matcher(str);
            if (matcher.matches()) {
                try {
                    c5194a.a(AbstractC4667a.e(Integer.parseInt(matcher.group(1)), "cd"), String.valueOf(map.get(str)));
                } catch (NumberFormatException unused) {
                    String valueOf = String.valueOf(str);
                    AbstractC2931r0.s(valueOf.length() != 0 ? "illegal number in custom dimension value: ".concat(valueOf) : new String("illegal number in custom dimension value: "));
                }
            } else {
                Matcher matcher2 = f41994f.matcher(str);
                if (matcher2.matches()) {
                    try {
                        c5194a.a(AbstractC4667a.e(Integer.parseInt(matcher2.group(1)), "cm"), Integer.toString(g(map.get(str)).intValue()));
                    } catch (NumberFormatException unused2) {
                        String valueOf2 = String.valueOf(str);
                        AbstractC2931r0.s(valueOf2.length() != 0 ? "illegal number in custom metric value: ".concat(valueOf2) : new String("illegal number in custom metric value: "));
                    }
                }
            }
        }
        return c5194a;
    }

    public static Double f(Object obj) {
        if (obj instanceof String) {
            try {
                return Double.valueOf((String) obj);
            } catch (NumberFormatException e10) {
                String valueOf = String.valueOf(e10.getMessage());
                throw new RuntimeException(valueOf.length() != 0 ? "Cannot convert the object to Double: ".concat(valueOf) : new String("Cannot convert the object to Double: "));
            }
        }
        if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        String valueOf2 = String.valueOf(obj.toString());
        throw new RuntimeException(valueOf2.length() != 0 ? "Cannot convert the object to Double: ".concat(valueOf2) : new String("Cannot convert the object to Double: "));
    }

    public static Integer g(Object obj) {
        if (obj instanceof String) {
            try {
                return Integer.valueOf((String) obj);
            } catch (NumberFormatException e10) {
                String valueOf = String.valueOf(e10.getMessage());
                throw new RuntimeException(valueOf.length() != 0 ? "Cannot convert the object to Integer: ".concat(valueOf) : new String("Cannot convert the object to Integer: "));
            }
        }
        if (obj instanceof Double) {
            return Integer.valueOf(((Double) obj).intValue());
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        String valueOf2 = String.valueOf(obj.toString());
        throw new RuntimeException(valueOf2.length() != 0 ? "Cannot convert the object to Integer: ".concat(valueOf2) : new String("Cannot convert the object to Integer: "));
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0248, code lost:
    
        r6 = (java.util.Map) r7.get(r5);
        r0 = (java.util.List) r6.get("products");
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0257, code lost:
    
        if (r0 == null) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0259, code lost:
    
        r7 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0261, code lost:
    
        if (r7.hasNext() == false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0269, code lost:
    
        ((java.util.ArrayList) r2.f9364f).add(e((java.util.Map) r7.next()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0275, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0276, code lost:
    
        r0 = java.lang.String.valueOf(r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0282, code lost:
    
        if (r0.length() != 0) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0284, code lost:
    
        r0 = "Failed to extract a product from event data. ".concat(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x028e, code lost:
    
        dc.AbstractC2931r0.t(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0289, code lost:
    
        r0 = new java.lang.String("Failed to extract a product from event data. ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0296, code lost:
    
        if (r6.containsKey("actionField") == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0298, code lost:
    
        r0 = (java.util.Map) r6.get("actionField");
        r3 = new Ih.g(r5);
        r4 = r0.get(io.sentry.protocol.User.JsonKeys.ID);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02a7, code lost:
    
        if (r4 == null) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02a9, code lost:
    
        r3.e("&ti", java.lang.String.valueOf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02b4, code lost:
    
        r4 = r0.get("affiliation");
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02ba, code lost:
    
        if (r4 == null) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02bc, code lost:
    
        r3.e("&ta", java.lang.String.valueOf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02c5, code lost:
    
        r4 = r0.get("coupon");
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02cb, code lost:
    
        if (r4 == null) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02cd, code lost:
    
        r3.e("&tcc", java.lang.String.valueOf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02d6, code lost:
    
        r4 = r0.get("list");
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02da, code lost:
    
        if (r4 == null) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02dc, code lost:
    
        r3.e("&pal", java.lang.String.valueOf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02e5, code lost:
    
        r4 = r0.get("option");
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02eb, code lost:
    
        if (r4 == null) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02ed, code lost:
    
        r3.e("&col", java.lang.String.valueOf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02f6, code lost:
    
        r4 = r0.get("revenue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02fc, code lost:
    
        if (r4 == null) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02fe, code lost:
    
        r3.e("&tr", java.lang.Double.toString(f(r4).doubleValue()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x030f, code lost:
    
        r4 = r0.get("tax");
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0315, code lost:
    
        if (r4 == null) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0317, code lost:
    
        r3.e("&tt", java.lang.Double.toString(f(r4).doubleValue()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0328, code lost:
    
        r4 = r0.get("shipping");
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x032e, code lost:
    
        if (r4 == null) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0330, code lost:
    
        r3.e("&ts", java.lang.Double.toString(f(r4).doubleValue()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0341, code lost:
    
        r0 = r0.get("step");
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0347, code lost:
    
        if (r0 == null) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0349, code lost:
    
        r3.e("&cos", java.lang.Integer.toString(g(r0).intValue()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0360, code lost:
    
        r2.f9361c = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x035b, code lost:
    
        r3 = new Ih.g(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x02b1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0363, code lost:
    
        r0 = java.lang.String.valueOf(r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0371, code lost:
    
        if (r0.length() != 0) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0373, code lost:
    
        r0 = "Failed to extract a product action from event data. ".concat(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x037d, code lost:
    
        dc.AbstractC2931r0.t(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0378, code lost:
    
        r0 = new java.lang.String("Failed to extract a product action from event data. ");
     */
    /* JADX WARN: Removed duplicated region for block: B:204:0x038a A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:6:0x001c, B:8:0x0031, B:9:0x003f, B:11:0x0043, B:12:0x004d, B:15:0x0053, B:16:0x0057, B:18:0x005b, B:19:0x005f, B:21:0x0063, B:22:0x006d, B:24:0x0071, B:25:0x007b, B:27:0x0081, B:28:0x0085, B:30:0x008a, B:31:0x0094, B:33:0x009b, B:37:0x00a3, B:39:0x00a8, B:43:0x00b0, B:45:0x00b5, B:49:0x00bd, B:52:0x00d8, B:54:0x00f3, B:55:0x0104, B:57:0x0108, B:59:0x0112, B:61:0x011c, B:62:0x011f, B:65:0x012d, B:66:0x0133, B:68:0x0139, B:70:0x013f, B:75:0x014e, B:77:0x015c, B:78:0x0166, B:80:0x0161, B:82:0x016a, B:85:0x0172, B:88:0x0197, B:89:0x019b, B:91:0x01a1, B:93:0x01a7, B:95:0x01bb, B:96:0x01c3, B:100:0x01cd, B:101:0x01d5, B:103:0x01df, B:104:0x01e4, B:106:0x01ee, B:107:0x01f3, B:112:0x01fe, B:114:0x020e, B:115:0x0218, B:117:0x0213, B:123:0x021c, B:126:0x0224, B:127:0x022b, B:128:0x0230, B:129:0x0236, B:131:0x023c, B:134:0x0248, B:136:0x0259, B:137:0x025d, B:139:0x0263, B:141:0x0269, B:146:0x0276, B:148:0x0284, B:149:0x028e, B:151:0x0289, B:153:0x0292, B:155:0x0298, B:157:0x02a9, B:158:0x02b4, B:160:0x02bc, B:161:0x02c5, B:163:0x02cd, B:164:0x02d6, B:166:0x02dc, B:167:0x02e5, B:169:0x02ed, B:170:0x02f6, B:172:0x02fe, B:173:0x030f, B:175:0x0317, B:176:0x0328, B:178:0x0330, B:179:0x0341, B:181:0x0349, B:182:0x0360, B:184:0x035b, B:187:0x0363, B:189:0x0373, B:190:0x037d, B:191:0x0378, B:194:0x017f, B:196:0x0185, B:198:0x0380, B:203:0x00fc, B:204:0x038a, B:206:0x0390, B:207:0x0398, B:209:0x039e, B:211:0x03aa, B:212:0x03b0, B:214:0x03b5, B:216:0x03c0, B:217:0x03ca, B:218:0x03d2, B:220:0x03d8, B:223:0x03ec, B:228:0x03f6, B:232:0x0428, B:233:0x042c, B:235:0x0432, B:254:0x043e, B:237:0x0445, B:239:0x0453, B:240:0x045a, B:241:0x0462, B:243:0x0468, B:246:0x0478, B:251:0x0486, B:252:0x0456, B:256:0x048a, B:258:0x0491, B:260:0x0405, B:262:0x0409, B:263:0x040f, B:265:0x0415, B:269:0x041e, B:270:0x0425, B:272:0x049d, B:273:0x04a4, B:274:0x03c6, B:277:0x04a5, B:278:0x04ac, B:282:0x008d, B:284:0x0074, B:285:0x0066, B:288:0x0046, B:289:0x0038), top: B:5:0x001c, inners: #0, #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b5 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:6:0x001c, B:8:0x0031, B:9:0x003f, B:11:0x0043, B:12:0x004d, B:15:0x0053, B:16:0x0057, B:18:0x005b, B:19:0x005f, B:21:0x0063, B:22:0x006d, B:24:0x0071, B:25:0x007b, B:27:0x0081, B:28:0x0085, B:30:0x008a, B:31:0x0094, B:33:0x009b, B:37:0x00a3, B:39:0x00a8, B:43:0x00b0, B:45:0x00b5, B:49:0x00bd, B:52:0x00d8, B:54:0x00f3, B:55:0x0104, B:57:0x0108, B:59:0x0112, B:61:0x011c, B:62:0x011f, B:65:0x012d, B:66:0x0133, B:68:0x0139, B:70:0x013f, B:75:0x014e, B:77:0x015c, B:78:0x0166, B:80:0x0161, B:82:0x016a, B:85:0x0172, B:88:0x0197, B:89:0x019b, B:91:0x01a1, B:93:0x01a7, B:95:0x01bb, B:96:0x01c3, B:100:0x01cd, B:101:0x01d5, B:103:0x01df, B:104:0x01e4, B:106:0x01ee, B:107:0x01f3, B:112:0x01fe, B:114:0x020e, B:115:0x0218, B:117:0x0213, B:123:0x021c, B:126:0x0224, B:127:0x022b, B:128:0x0230, B:129:0x0236, B:131:0x023c, B:134:0x0248, B:136:0x0259, B:137:0x025d, B:139:0x0263, B:141:0x0269, B:146:0x0276, B:148:0x0284, B:149:0x028e, B:151:0x0289, B:153:0x0292, B:155:0x0298, B:157:0x02a9, B:158:0x02b4, B:160:0x02bc, B:161:0x02c5, B:163:0x02cd, B:164:0x02d6, B:166:0x02dc, B:167:0x02e5, B:169:0x02ed, B:170:0x02f6, B:172:0x02fe, B:173:0x030f, B:175:0x0317, B:176:0x0328, B:178:0x0330, B:179:0x0341, B:181:0x0349, B:182:0x0360, B:184:0x035b, B:187:0x0363, B:189:0x0373, B:190:0x037d, B:191:0x0378, B:194:0x017f, B:196:0x0185, B:198:0x0380, B:203:0x00fc, B:204:0x038a, B:206:0x0390, B:207:0x0398, B:209:0x039e, B:211:0x03aa, B:212:0x03b0, B:214:0x03b5, B:216:0x03c0, B:217:0x03ca, B:218:0x03d2, B:220:0x03d8, B:223:0x03ec, B:228:0x03f6, B:232:0x0428, B:233:0x042c, B:235:0x0432, B:254:0x043e, B:237:0x0445, B:239:0x0453, B:240:0x045a, B:241:0x0462, B:243:0x0468, B:246:0x0478, B:251:0x0486, B:252:0x0456, B:256:0x048a, B:258:0x0491, B:260:0x0405, B:262:0x0409, B:263:0x040f, B:265:0x0415, B:269:0x041e, B:270:0x0425, B:272:0x049d, B:273:0x04a4, B:274:0x03c6, B:277:0x04a5, B:278:0x04ac, B:282:0x008d, B:284:0x0074, B:285:0x0066, B:288:0x0046, B:289:0x0038), top: B:5:0x001c, inners: #0, #1, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #2 {all -> 0x0034, blocks: (B:6:0x001c, B:8:0x0031, B:9:0x003f, B:11:0x0043, B:12:0x004d, B:15:0x0053, B:16:0x0057, B:18:0x005b, B:19:0x005f, B:21:0x0063, B:22:0x006d, B:24:0x0071, B:25:0x007b, B:27:0x0081, B:28:0x0085, B:30:0x008a, B:31:0x0094, B:33:0x009b, B:37:0x00a3, B:39:0x00a8, B:43:0x00b0, B:45:0x00b5, B:49:0x00bd, B:52:0x00d8, B:54:0x00f3, B:55:0x0104, B:57:0x0108, B:59:0x0112, B:61:0x011c, B:62:0x011f, B:65:0x012d, B:66:0x0133, B:68:0x0139, B:70:0x013f, B:75:0x014e, B:77:0x015c, B:78:0x0166, B:80:0x0161, B:82:0x016a, B:85:0x0172, B:88:0x0197, B:89:0x019b, B:91:0x01a1, B:93:0x01a7, B:95:0x01bb, B:96:0x01c3, B:100:0x01cd, B:101:0x01d5, B:103:0x01df, B:104:0x01e4, B:106:0x01ee, B:107:0x01f3, B:112:0x01fe, B:114:0x020e, B:115:0x0218, B:117:0x0213, B:123:0x021c, B:126:0x0224, B:127:0x022b, B:128:0x0230, B:129:0x0236, B:131:0x023c, B:134:0x0248, B:136:0x0259, B:137:0x025d, B:139:0x0263, B:141:0x0269, B:146:0x0276, B:148:0x0284, B:149:0x028e, B:151:0x0289, B:153:0x0292, B:155:0x0298, B:157:0x02a9, B:158:0x02b4, B:160:0x02bc, B:161:0x02c5, B:163:0x02cd, B:164:0x02d6, B:166:0x02dc, B:167:0x02e5, B:169:0x02ed, B:170:0x02f6, B:172:0x02fe, B:173:0x030f, B:175:0x0317, B:176:0x0328, B:178:0x0330, B:179:0x0341, B:181:0x0349, B:182:0x0360, B:184:0x035b, B:187:0x0363, B:189:0x0373, B:190:0x037d, B:191:0x0378, B:194:0x017f, B:196:0x0185, B:198:0x0380, B:203:0x00fc, B:204:0x038a, B:206:0x0390, B:207:0x0398, B:209:0x039e, B:211:0x03aa, B:212:0x03b0, B:214:0x03b5, B:216:0x03c0, B:217:0x03ca, B:218:0x03d2, B:220:0x03d8, B:223:0x03ec, B:228:0x03f6, B:232:0x0428, B:233:0x042c, B:235:0x0432, B:254:0x043e, B:237:0x0445, B:239:0x0453, B:240:0x045a, B:241:0x0462, B:243:0x0468, B:246:0x0478, B:251:0x0486, B:252:0x0456, B:256:0x048a, B:258:0x0491, B:260:0x0405, B:262:0x0409, B:263:0x040f, B:265:0x0415, B:269:0x041e, B:270:0x0425, B:272:0x049d, B:273:0x04a4, B:274:0x03c6, B:277:0x04a5, B:278:0x04ac, B:282:0x008d, B:284:0x0074, B:285:0x0066, B:288:0x0046, B:289:0x0038), top: B:5:0x001c, inners: #0, #1, #3, #5 }] */
    @Override // dc.AbstractC2947z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final dc.j1 b(com.google.android.recaptcha.internal.I7 r18, dc.j1... r19) {
        /*
            Method dump skipped, instructions count: 1209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.S0.b(com.google.android.recaptcha.internal.I7, dc.j1[]):dc.j1");
    }
}
