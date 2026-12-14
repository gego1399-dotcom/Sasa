package dc;

import G0.C0398g;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.recaptcha.internal.I7;
import com.google.firebase.messaging.C2637g;
import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.SentryBaseEvent;
import java.io.PrintStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: dc.r0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2931r0 {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C2895N f42222a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile C2886E f42223b = new C2886E(1);

    /* renamed from: c, reason: collision with root package name */
    public static final Y0 f42224c = new Y0();

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f42225d;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f42226e;

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0168, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean A(dc.j1 r10, dc.j1 r11) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.AbstractC2931r0.A(dc.j1, dc.j1):boolean");
    }

    public static C2637g B(String str) {
        Object obj = new JSONObject(str).get("resource");
        if (!(obj instanceof JSONObject)) {
            throw new U0("Resource map not found");
        }
        JSONObject jSONObject = (JSONObject) obj;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        String optString = jSONObject.optString("version");
        JSONArray jSONArray = jSONObject.getJSONArray("macros");
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            arrayList2.add(jSONArray.getJSONObject(i11).getString("instance_name"));
        }
        ArrayList k10 = k(jSONObject.getJSONArray(SentryBaseEvent.JsonKeys.TAGS), arrayList2);
        ArrayList k11 = k(jSONObject.getJSONArray("predicates"), arrayList2);
        Iterator it = k(jSONObject.getJSONArray("macros"), arrayList2).iterator();
        while (it.hasNext()) {
            f1 f1Var = (f1) it.next();
            hashMap.put(((h1) f1Var.f42093a.get("instance_name")).toString(), f1Var);
        }
        JSONArray jSONArray2 = jSONObject.getJSONArray("rules");
        for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
            JSONArray jSONArray3 = jSONArray2.getJSONArray(i12);
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            int i13 = i10;
            while (i13 < jSONArray3.length()) {
                JSONArray jSONArray4 = jSONArray3.getJSONArray(i13);
                if (jSONArray4.getString(i10).equals("if")) {
                    for (int i14 = 1; i14 < jSONArray4.length(); i14++) {
                        arrayList3.add((f1) k11.get(jSONArray4.getInt(i14)));
                    }
                } else if (jSONArray4.getString(0).equals("unless")) {
                    for (int i15 = 1; i15 < jSONArray4.length(); i15++) {
                        arrayList4.add((f1) k11.get(jSONArray4.getInt(i15)));
                    }
                } else if (jSONArray4.getString(0).equals("add")) {
                    for (int i16 = 1; i16 < jSONArray4.length(); i16++) {
                        arrayList5.add((f1) k10.get(jSONArray4.getInt(i16)));
                    }
                } else {
                    if (!jSONArray4.getString(0).equals("block")) {
                        String valueOf = String.valueOf(jSONArray4.getString(0));
                        String concat = valueOf.length() != 0 ? "Unknown Rule property: ".concat(valueOf) : new String("Unknown Rule property: ");
                        t(concat);
                        throw new U0(concat);
                    }
                    for (int i17 = 1; i17 < jSONArray4.length(); i17++) {
                        arrayList6.add((f1) k10.get(jSONArray4.getInt(i17)));
                    }
                }
                i13++;
                i10 = 0;
            }
            arrayList.add(new g1(arrayList3, arrayList4, arrayList5, arrayList6));
        }
        return new C2637g(arrayList, hashMap, optString);
    }

    public static C0398g C(String str) {
        JSONObject jSONObject = new JSONObject(str);
        JSONArray optJSONArray = jSONObject.optJSONArray("runtime");
        if (optJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Object obj = jSONObject.get("resource");
        if (!(obj instanceof JSONObject)) {
            throw new U0("Resource map not found");
        }
        ((JSONObject) obj).optString("version");
        for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
            Object obj2 = optJSONArray.get(i10);
            if (!(obj2 instanceof JSONArray) || ((JSONArray) obj2).length() != 0) {
                arrayList.add(P(obj2));
            }
        }
        return new C0398g(6, arrayList);
    }

    public static String D(j1 j1Var) {
        String str;
        Preconditions.checkArgument(j1Var != null);
        o1 o1Var = o1.f42197h;
        if (j1Var == o1Var) {
            return "undefined";
        }
        o1 o1Var2 = o1.f42196g;
        if (j1Var == o1Var2) {
            return "null";
        }
        if (j1Var instanceof l1) {
            return ((l1) j1Var).f42160b.booleanValue() ? "true" : "false";
        }
        if (!(j1Var instanceof m1)) {
            if (j1Var instanceof n1) {
                InterfaceC2945y0 interfaceC2945y0 = ((n1) j1Var).f42188b;
                if (interfaceC2945y0 instanceof C2943x0) {
                    return ((C2943x0) interfaceC2945y0).f42292b;
                }
            } else {
                if (j1Var instanceof p1) {
                    ArrayList arrayList = new ArrayList();
                    for (j1 j1Var2 : ((p1) j1Var).f42209b) {
                        if (j1Var2 == o1Var2 || j1Var2 == o1Var) {
                            arrayList.add("");
                        } else {
                            arrayList.add(D(j1Var2));
                        }
                    }
                    return TextUtils.join(",", arrayList);
                }
                if (j1Var instanceof q1) {
                    return "[object Object]";
                }
                if (j1Var instanceof s1) {
                    return ((s1) j1Var).f42259b;
                }
            }
            if (J(j1Var)) {
                String a2 = j1Var.a();
                str = AbstractC1704b.g("Illegal type given to stringEquivalent: ", Rh.C.f(41, a2), a2, ".");
            } else {
                str = "Unknown type in stringEquivalent.";
            }
            throw new IllegalArgumentException(str);
        }
        String d7 = Double.toString(((m1) j1Var).f42179b.doubleValue());
        int indexOf = d7.indexOf("E");
        if (indexOf <= 0) {
            if (d7.endsWith(".0")) {
                d7 = A.B.i(2, 0, d7);
                if (d7.equals("-0")) {
                    return "0";
                }
            }
            return d7;
        }
        int parseInt = Integer.parseInt(d7.substring(indexOf + 1, d7.length()));
        if (parseInt >= 0) {
            if (parseInt >= 21) {
                return d7.replace("E", "e+");
            }
            String replace = d7.substring(0, indexOf).replace(".", "");
            int length = (parseInt + 1) - (replace.length() - (replace.startsWith("-") ? 1 : 0));
            StringBuilder sb2 = new StringBuilder();
            if (length < 0) {
                int length2 = replace.length() + length;
                sb2.append(replace.substring(0, length2));
                sb2.append(".");
                sb2.append(replace.substring(length2, replace.length()));
            } else {
                sb2.append(replace);
                while (length > 0) {
                    sb2.append("0");
                    length--;
                }
            }
            return sb2.toString();
        }
        if (parseInt <= -7) {
            return d7.replace("E", "e");
        }
        String replace2 = d7.substring(0, indexOf).replace(".", "");
        StringBuilder sb3 = new StringBuilder("0.");
        while (true) {
            parseInt++;
            if (parseInt >= 0) {
                sb3.append(replace2);
                return sb3.toString();
            }
            sb3.append("0");
        }
    }

    public static boolean E(j1 j1Var, j1 j1Var2) {
        Preconditions.checkArgument(j1Var != null);
        Preconditions.checkArgument(j1Var2 != null);
        if (J(j1Var)) {
            String a2 = j1Var.a();
            throw new IllegalArgumentException(AbstractC1704b.g("Illegal type given to strictEqualityCompare: ", Rh.C.f(46, a2), a2, "."));
        }
        if (J(j1Var2)) {
            String a10 = j1Var2.a();
            throw new IllegalArgumentException(AbstractC1704b.g("Illegal type given to strictEqualityCompare: ", Rh.C.f(46, a10), a10, "."));
        }
        String F5 = F(j1Var);
        if (!F5.equals(F(j1Var2))) {
            return false;
        }
        switch (F5) {
            case "Number":
                double doubleValue = ((m1) j1Var).f42179b.doubleValue();
                double doubleValue2 = ((m1) j1Var2).f42179b.doubleValue();
                return (Double.isNaN(doubleValue) || Double.isNaN(doubleValue2) || doubleValue != doubleValue2) ? false : true;
            case "String":
                return ((s1) j1Var).f42259b.equals(((s1) j1Var2).f42259b);
            case "Null":
            case "Undefined":
                return true;
            case "Boolean":
                return ((l1) j1Var).f42160b == ((l1) j1Var2).f42160b;
            default:
                return j1Var == j1Var2;
        }
    }

    public static String F(j1 j1Var) {
        return j1Var == o1.f42197h ? "Undefined" : j1Var == o1.f42196g ? "Null" : j1Var instanceof l1 ? "Boolean" : j1Var instanceof m1 ? "Number" : j1Var instanceof s1 ? "String" : "Object";
    }

    public static boolean G(Context context) {
        Preconditions.checkNotNull(context);
        Boolean bool = f42226e;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z5 = false;
        try {
            ServiceInfo serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsService"), 0);
            if (serviceInfo != null) {
                if (serviceInfo.enabled) {
                    z5 = true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        f42226e = Boolean.valueOf(z5);
        return z5;
    }

    public static ArrayList H(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof Bundle) {
                arrayList.add(l((Bundle) obj));
            } else if (obj instanceof List) {
                arrayList.add(H((List) obj));
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void I(String str, String str2) {
        String str3;
        C2944y c2944y = C2944y.f42299d;
        if (c2944y != null) {
            c2944y.X2(str2, str);
        } else if (f42223b.b() <= 3) {
            if (str2 != null) {
                str3 = AbstractC1704b.g(str, str2.length() + str.length() + 1, ":", str2);
            } else {
                str3 = str;
            }
            Log.e((String) AbstractC2932s.f42235b.f17009a, str3);
        }
        switch (f42223b.f41907a) {
            case 1:
                break;
            default:
                t(str);
                break;
        }
    }

    public static boolean J(j1 j1Var) {
        if (j1Var instanceof r1) {
            return true;
        }
        return (!(j1Var instanceof o1) || j1Var == o1.f42197h || j1Var == o1.f42196g) ? false : true;
    }

    public static Serializable K(j1 j1Var) {
        if (j1Var == null || j1Var == o1.f42196g) {
            return null;
        }
        if (j1Var instanceof l1) {
            return ((l1) j1Var).f42160b;
        }
        if (j1Var instanceof m1) {
            Double d7 = ((m1) j1Var).f42179b;
            double doubleValue = d7.doubleValue();
            return (Double.isInfinite(doubleValue) || doubleValue - Math.floor(doubleValue) >= 1.0E-5d) ? d7.toString() : Integer.valueOf((int) doubleValue);
        }
        if (j1Var instanceof s1) {
            return ((s1) j1Var).f42259b;
        }
        if (j1Var instanceof p1) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((p1) j1Var).f42209b.iterator();
            while (it.hasNext()) {
                j1 j1Var2 = (j1) it.next();
                Serializable K5 = K(j1Var2);
                if (K5 == null) {
                    t(String.format("Failure to convert a list element to object: %s (%s)", j1Var2, j1Var2.getClass().getCanonicalName()));
                    return null;
                }
                arrayList.add(K5);
            }
            return arrayList;
        }
        if (!(j1Var instanceof q1)) {
            String valueOf = String.valueOf(j1Var.getClass());
            StringBuilder sb2 = new StringBuilder(valueOf.length() + 49);
            sb2.append("Converting to Object from unknown abstract type: ");
            sb2.append(valueOf);
            t(sb2.toString());
            return null;
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : ((q1) j1Var).f42138a.entrySet()) {
            Serializable K9 = K((j1) entry.getValue());
            if (K9 == null) {
                t(String.format("Failure to convert a map's value to object: %s (%s)", entry.getValue(), ((j1) entry.getValue()).getClass().getCanonicalName()));
                return null;
            }
            hashMap.put((String) entry.getKey(), K9);
        }
        return hashMap;
    }

    public static Bundle L(Map map) {
        if (map == null) {
            return null;
        }
        Bundle bundle = new Bundle(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() instanceof s1) {
                bundle.putString((String) entry.getKey(), ((s1) entry.getValue()).f42259b);
            } else if (entry.getValue() instanceof l1) {
                bundle.putBoolean((String) entry.getKey(), ((l1) entry.getValue()).f42160b.booleanValue());
            } else if (entry.getValue() instanceof m1) {
                bundle.putDouble((String) entry.getKey(), ((m1) entry.getValue()).f42179b.doubleValue());
            } else {
                if (!(entry.getValue() instanceof q1)) {
                    throw new IllegalArgumentException(String.format("Invalid param type for key '%s'. Only boolean, double and string types and maps of thereof are supported.", entry.getKey()));
                }
                bundle.putBundle((String) entry.getKey(), L(((q1) entry.getValue()).f42138a));
            }
        }
        return bundle;
    }

    public static j1 M(j1 j1Var) {
        if (!(j1Var instanceof q1)) {
            return j1Var;
        }
        HashSet hashSet = new HashSet();
        Map map = ((q1) j1Var).f42138a;
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() == o1.f42197h) {
                hashSet.add((String) entry.getKey());
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            map.remove((String) it.next());
        }
        return j1Var;
    }

    public static boolean N(j1 j1Var) {
        return (j1Var instanceof l1) || (j1Var instanceof m1) || (j1Var instanceof s1) || j1Var == o1.f42196g || j1Var == o1.f42197h;
    }

    public static boolean O(j1 j1Var) {
        if (j1Var == o1.f42195f || j1Var == o1.f42194e) {
            return true;
        }
        return (j1Var instanceof o1) && ((o1) j1Var).f42199c;
    }

    public static C2943x0 P(Object obj) {
        String string;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            string = jSONObject.getString("name");
            jSONArray2 = jSONObject.getJSONArray("params");
            jSONArray = jSONObject.getJSONArray("instructions");
        } else {
            if (!(obj instanceof JSONArray)) {
                throw new IllegalArgumentException("invalid JSON in runtime section");
            }
            JSONArray jSONArray3 = (JSONArray) obj;
            Preconditions.checkArgument(jSONArray3.length() >= 3);
            string = jSONArray3.getString(1);
            JSONArray jSONArray4 = jSONArray3.getJSONArray(2);
            JSONArray jSONArray5 = new JSONArray();
            for (int i10 = 1; i10 < jSONArray4.length(); i10++) {
                Preconditions.checkArgument(jSONArray4.get(i10) instanceof String);
                jSONArray5.put(jSONArray4.get(i10));
            }
            JSONArray jSONArray6 = new JSONArray();
            for (int i11 = 3; i11 < jSONArray3.length(); i11++) {
                jSONArray6.put(jSONArray3.get(i11));
            }
            jSONArray = jSONArray6;
            jSONArray2 = jSONArray5;
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
            arrayList.add(jSONArray2.getString(i12));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i13 = 0; i13 < jSONArray.length(); i13++) {
            JSONArray jSONArray7 = jSONArray.getJSONArray(i13);
            if (jSONArray7.length() != 0) {
                arrayList2.add(i(jSONArray7));
            }
        }
        return new C2943x0(string, arrayList, arrayList2);
    }

    public static j1 Q(Object obj) {
        if (obj == null) {
            return o1.f42196g;
        }
        if (obj instanceof j1) {
            return (j1) obj;
        }
        if (obj instanceof Boolean) {
            return new l1((Boolean) obj);
        }
        if (obj instanceof Short) {
            return new m1(Double.valueOf(((Short) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new m1(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Long) {
            return new m1(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Float) {
            return new m1(Double.valueOf(((Float) obj).doubleValue()));
        }
        if (obj instanceof Double) {
            return new m1((Double) obj);
        }
        if (!(obj instanceof Byte) && !(obj instanceof Character)) {
            if (obj instanceof String) {
                return new s1((String) obj);
            }
            if (obj instanceof List) {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    arrayList.add(Q(it.next()));
                }
                return new p1(arrayList);
            }
            if (obj instanceof Map) {
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Preconditions.checkArgument(entry.getKey() instanceof String);
                    hashMap.put((String) entry.getKey(), Q(entry.getValue()));
                }
                return new q1(hashMap);
            }
            if (!(obj instanceof Bundle)) {
                String valueOf = String.valueOf(obj.getClass());
                StringBuilder sb2 = new StringBuilder(valueOf.length() + 20);
                sb2.append("Type not supported: ");
                sb2.append(valueOf);
                throw new UnsupportedOperationException(sb2.toString());
            }
            HashMap hashMap2 = new HashMap();
            Bundle bundle = (Bundle) obj;
            for (String str : bundle.keySet()) {
                hashMap2.put(str, Q(bundle.get(str)));
            }
            return new q1(hashMap2);
        }
        return new s1(obj.toString());
    }

    public static ExecutorService R(Context context) {
        if (f42222a == null) {
            synchronized (AbstractC2931r0.class) {
                try {
                    if (f42222a == null) {
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        f42222a = new C2895N(context, new LinkedBlockingQueue(), new ThreadFactoryC2933s0(0));
                    }
                } finally {
                }
            }
        }
        return f42222a;
    }

    public static byte[] a(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("purported base16 string has odd number of characters");
        }
        byte[] bArr = new byte[length / 2];
        for (int i10 = 0; i10 < length; i10 += 2) {
            int digit = Character.digit(str.charAt(i10), 16);
            int digit2 = Character.digit(str.charAt(i10 + 1), 16);
            if (digit == -1 || digit2 == -1) {
                throw new IllegalArgumentException("purported base16 string has illegal char");
            }
            bArr[i10 / 2] = (byte) ((digit << 4) + digit2);
        }
        return bArr;
    }

    public static String b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b7 : bArr) {
            if ((b7 & 240) == 0) {
                sb2.append("0");
            }
            sb2.append(Integer.toHexString(b7 & 255));
        }
        return sb2.toString().toUpperCase(Locale.ENGLISH);
    }

    public static boolean c(int i10) {
        return Log.isLoggable("GoogleTagManager", i10);
    }

    public static double d(j1 j1Var, j1 j1Var2) {
        Preconditions.checkArgument(j1Var != null);
        Preconditions.checkArgument(j1Var2 != null);
        double u = u(j1Var);
        double u6 = u(j1Var2);
        if (Double.isNaN(u) || Double.isNaN(u6)) {
            return Double.NaN;
        }
        if ((u == Double.POSITIVE_INFINITY && u6 == Double.NEGATIVE_INFINITY) || (u == Double.NEGATIVE_INFINITY && u6 == Double.POSITIVE_INFINITY)) {
            return Double.NaN;
        }
        return (!Double.isInfinite(u) || Double.isInfinite(u6)) ? (Double.isInfinite(u) || !Double.isInfinite(u6)) ? u + u6 : u6 : u;
    }

    public static C2914i0 e(Object obj, ArrayList arrayList) {
        int i10 = 1;
        if (!(obj instanceof JSONArray)) {
            if (obj instanceof Boolean) {
                return new C2914i0(8, obj);
            }
            if (obj instanceof Integer) {
                return new C2914i0(6, obj);
            }
            if (obj instanceof String) {
                return new C2914i0(1, obj);
            }
            String valueOf = String.valueOf(obj);
            StringBuilder sb2 = new StringBuilder(valueOf.length() + 20);
            sb2.append("Invalid value type: ");
            sb2.append(valueOf);
            String sb3 = sb2.toString();
            t(sb3);
            throw new U0(sb3);
        }
        JSONArray jSONArray = (JSONArray) obj;
        String string = jSONArray.getString(0);
        if (string.equals("escape")) {
            C2914i0 e10 = e(jSONArray.get(1), arrayList);
            for (int i11 = 2; i11 < jSONArray.length(); i11++) {
                ((ArrayList) e10.f42132d).add(Integer.valueOf(jSONArray.getInt(i11)));
            }
            return e10;
        }
        if (string.equals("list")) {
            ArrayList arrayList2 = new ArrayList();
            while (i10 < jSONArray.length()) {
                arrayList2.add(e(jSONArray.get(i10), arrayList).A());
                i10++;
            }
            return new C2914i0(2, arrayList2);
        }
        if (string.equals(Param.MAP)) {
            HashMap hashMap = new HashMap();
            while (i10 < jSONArray.length()) {
                hashMap.put(e(jSONArray.get(i10), arrayList).A(), e(jSONArray.get(i10 + 1), arrayList).A());
                i10 += 2;
            }
            return new C2914i0(3, hashMap);
        }
        if (string.equals("macro")) {
            return new C2914i0(4, arrayList.get(jSONArray.getInt(1)));
        }
        if (string.equals("template")) {
            ArrayList arrayList3 = new ArrayList();
            while (i10 < jSONArray.length()) {
                arrayList3.add(e(jSONArray.get(i10), arrayList).A());
                i10++;
            }
            return new C2914i0(7, arrayList3);
        }
        String valueOf2 = String.valueOf(obj);
        StringBuilder sb4 = new StringBuilder(valueOf2.length() + 20);
        sb4.append("Invalid value type: ");
        sb4.append(valueOf2);
        String sb5 = sb4.toString();
        t(sb5);
        throw new U0(sb5);
    }

    public static j1 f(I7 i72, j1 j1Var) {
        Preconditions.checkNotNull(j1Var);
        if (!N(j1Var) && !(j1Var instanceof n1) && !(j1Var instanceof p1) && !(j1Var instanceof q1)) {
            if (!(j1Var instanceof r1)) {
                throw new UnsupportedOperationException("Attempting to evaluate unknown type");
            }
            j1Var = g(i72, (r1) j1Var);
        }
        if (j1Var == null) {
            throw new IllegalArgumentException("AbstractType evaluated to Java null");
        }
        if (j1Var instanceof r1) {
            throw new IllegalArgumentException("AbstractType evaluated to illegal type Statement.");
        }
        return j1Var;
    }

    public static j1 g(I7 i72, r1 r1Var) {
        String str = r1Var.f42227b;
        ArrayList arrayList = r1Var.f42228c;
        j1 R5 = i72.R(str);
        if (R5 == null) {
            throw new UnsupportedOperationException(AbstractC1704b.g("Function '", Rh.C.f(28, str), str, "' is not supported"));
        }
        if (R5 instanceof n1) {
            return ((n1) R5).f42188b.a(i72, (j1[]) arrayList.toArray(new j1[arrayList.size()]));
        }
        throw new UnsupportedOperationException(AbstractC1704b.g("Function '", Rh.C.f(29, str), str, "' is not a function"));
    }

    public static o1 h(I7 i72, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            j1 j1Var = (j1) it.next();
            Preconditions.checkArgument(j1Var instanceof r1);
            j1 f6 = f(i72, j1Var);
            if (O(f6)) {
                return (o1) f6;
            }
        }
        return o1.f42197h;
    }

    public static r1 i(JSONArray jSONArray) {
        Preconditions.checkArgument(jSONArray.length() > 0);
        String string = jSONArray.getString(0);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 < jSONArray.length(); i10++) {
            Object obj = jSONArray.get(i10);
            if (obj instanceof JSONArray) {
                JSONArray jSONArray2 = (JSONArray) obj;
                if (jSONArray2.length() != 0) {
                    arrayList.add(i(jSONArray2));
                }
            } else if (obj == JSONObject.NULL) {
                arrayList.add(o1.f42196g);
            } else {
                arrayList.add(Q(obj));
            }
        }
        return new r1(string, arrayList);
    }

    public static String j(Locale locale) {
        if (locale == null) {
            return null;
        }
        String language = locale.getLanguage();
        if (TextUtils.isEmpty(language)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(language.toLowerCase(locale));
        if (!TextUtils.isEmpty(locale.getCountry())) {
            sb2.append("-");
            sb2.append(locale.getCountry().toLowerCase(locale));
        }
        return sb2.toString();
    }

    public static ArrayList k(JSONArray jSONArray, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            HashMap hashMap = new HashMap();
            Iterator<String> keys = jSONObject.keys();
            h1 h1Var = null;
            while (keys.hasNext()) {
                String next = keys.next();
                h1 A9 = e(jSONObject.get(next), arrayList).A();
                if ("push_after_evaluate".equals(next)) {
                    h1Var = A9;
                } else {
                    hashMap.put(next, A9);
                }
            }
            arrayList2.add(new f1(hashMap, h1Var));
        }
        return arrayList2;
    }

    public static HashMap l(Bundle bundle) {
        HashMap hashMap = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                hashMap.put(str, l((Bundle) obj));
            } else if (obj instanceof List) {
                hashMap.put(str, H((List) obj));
            } else {
                hashMap.put(str, obj);
            }
        }
        return hashMap;
    }

    public static void m(Context context, String str) {
        t(str);
        if (CrashUtils.addDynamiteErrorToDropBox(context, new RuntimeException(str))) {
            c(2);
        } else {
            c(2);
        }
    }

    public static void o(String str, Throwable th2) {
        if (c(6)) {
            Log.e("GoogleTagManager", str, th2);
        }
    }

    public static void p(String str, Throwable th2, Context context) {
        o(str, th2);
        if (CrashUtils.addDynamiteErrorToDropBox(context, th2)) {
            c(2);
        } else {
            c(2);
        }
    }

    public static boolean q(Context context, String str, boolean z5) {
        try {
            ActivityInfo receiverInfo = context.getPackageManager().getReceiverInfo(new ComponentName(context, str), 0);
            if (receiverInfo != null && receiverInfo.enabled) {
                if (!z5) {
                    return true;
                }
                if (receiverInfo.exported) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static boolean r(j1 j1Var) {
        Preconditions.checkArgument(j1Var != null);
        if (j1Var == o1.f42197h || j1Var == o1.f42196g) {
            return false;
        }
        if (j1Var instanceof l1) {
            return ((l1) j1Var).f42160b.booleanValue();
        }
        if (j1Var instanceof m1) {
            Double d7 = ((m1) j1Var).f42179b;
            if (d7.doubleValue() == 0.0d || d7.doubleValue() == -0.0d || Double.isNaN(d7.doubleValue())) {
                return false;
            }
        } else if (j1Var instanceof s1) {
            if (((s1) j1Var).f42259b.isEmpty()) {
                return false;
            }
        } else if (J(j1Var)) {
            String a2 = j1Var.a();
            throw new IllegalArgumentException(AbstractC1704b.g("Illegal type given to isTruthy: ", Rh.C.f(33, a2), a2, "."));
        }
        return true;
    }

    public static void s(String str) {
        if (c(5)) {
            Log.w("GoogleTagManager", str);
        }
    }

    public static void t(String str) {
        if (c(6)) {
            Log.e("GoogleTagManager", str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0074, code lost:
    
        if (J(r9) != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:
    
        return Double.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        r9 = r9.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
    
        throw new java.lang.IllegalArgumentException(com.fingerprintjs.android.fpjs_pro.AbstractC1704b.g("Illegal type given to numberEquivalent: ", Rh.C.f(41, r9), r9, "."));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static double u(dc.j1 r9) {
        /*
        L0:
            r0 = 0
            r1 = 1
            if (r9 == 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            com.google.android.gms.common.internal.Preconditions.checkArgument(r2)
            dc.o1 r2 = dc.o1.f42197h
            r3 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            if (r9 != r2) goto L11
            return r3
        L11:
            dc.o1 r2 = dc.o1.f42196g
            r5 = 0
            if (r9 != r2) goto L18
            return r5
        L18:
            boolean r2 = r9 instanceof dc.l1
            if (r2 == 0) goto L2a
            dc.l1 r9 = (dc.l1) r9
            java.lang.Boolean r9 = r9.f42160b
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L29
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            return r0
        L29:
            return r5
        L2a:
            boolean r2 = r9 instanceof dc.m1
            if (r2 == 0) goto L37
            dc.m1 r9 = (dc.m1) r9
            java.lang.Double r9 = r9.f42179b
            double r0 = r9.doubleValue()
            return r0
        L37:
            boolean r2 = r9 instanceof dc.p1
            if (r2 == 0) goto L5b
            r2 = r9
            dc.p1 r2 = (dc.p1) r2
            java.util.ArrayList r7 = r2.f42209b
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L47
            return r5
        L47:
            int r5 = r7.size()
            if (r5 != r1) goto L70
            dc.s1 r9 = new dc.s1
            dc.j1 r0 = r2.i(r0)
            java.lang.String r0 = D(r0)
            r9.<init>(r0)
            goto L0
        L5b:
            boolean r0 = r9 instanceof dc.s1
            if (r0 == 0) goto L70
            dc.s1 r9 = (dc.s1) r9
            java.lang.String r9 = r9.f42259b
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto L6a
            return r5
        L6a:
            double r0 = java.lang.Double.parseDouble(r9)     // Catch: java.lang.NumberFormatException -> L6f
            return r0
        L6f:
            return r3
        L70:
            boolean r0 = J(r9)
            if (r0 != 0) goto L77
            return r3
        L77:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.a()
            r1 = 41
            int r1 = Rh.C.f(r1, r9)
            java.lang.String r2 = "Illegal type given to numberEquivalent: "
            java.lang.String r3 = "."
            java.lang.String r9 = com.fingerprintjs.android.fpjs_pro.AbstractC1704b.g(r2, r1, r9, r3)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.AbstractC2931r0.u(dc.j1):double");
    }

    public static void v(Context context, String str) {
        s(str);
        if (CrashUtils.addDynamiteErrorToDropBox(context, new RuntimeException(str))) {
            c(2);
        } else {
            c(2);
        }
    }

    public static void w(String str, Exception exc) {
        if (c(5)) {
            Log.w("GoogleTagManager", str, exc);
        }
    }

    public static void x(String str, String str2, HashMap hashMap) {
        if (str2 == null || hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(str, str2);
    }

    public static boolean y(j1 j1Var, j1 j1Var2) {
        Preconditions.checkArgument(j1Var != null);
        Preconditions.checkArgument(j1Var2 != null);
        if (J(j1Var)) {
            String a2 = j1Var.a();
            throw new IllegalArgumentException(AbstractC1704b.g("Illegal type given to abstractRelationalCompare: ", Rh.C.f(50, a2), a2, "."));
        }
        if (J(j1Var2)) {
            String a10 = j1Var2.a();
            throw new IllegalArgumentException(AbstractC1704b.g("Illegal type given to abstractRelationalCompare: ", Rh.C.f(50, a10), a10, "."));
        }
        if ((j1Var instanceof q1) || (j1Var instanceof p1) || (j1Var instanceof n1)) {
            j1Var = new s1(D(j1Var));
        }
        if ((j1Var2 instanceof q1) || (j1Var2 instanceof p1) || (j1Var2 instanceof n1)) {
            j1Var2 = new s1(D(j1Var2));
        }
        if ((j1Var instanceof s1) && (j1Var2 instanceof s1)) {
            return ((s1) j1Var).f42259b.compareTo(((s1) j1Var2).f42259b) < 0;
        }
        double u = u(j1Var);
        double u6 = u(j1Var2);
        if (Double.isNaN(u) || Double.isNaN(u6) || ((u == 0.0d && u6 == -0.0d) || ((u == -0.0d && u6 == 0.0d) || u == Double.POSITIVE_INFINITY))) {
            return false;
        }
        if (u6 == Double.POSITIVE_INFINITY) {
            return true;
        }
        if (u6 == Double.NEGATIVE_INFINITY) {
            return false;
        }
        return u == Double.NEGATIVE_INFINITY || Double.compare(u, u6) < 0;
    }

    public static double z(j1 j1Var) {
        double u = u(j1Var);
        if (Double.isNaN(u)) {
            return 0.0d;
        }
        if (u == 0.0d || u == -0.0d || Double.isInfinite(u)) {
            return u;
        }
        return Math.floor(Math.abs(u)) * Math.signum(u);
    }

    public abstract void n(Exception exc, PrintStream printStream);
}
