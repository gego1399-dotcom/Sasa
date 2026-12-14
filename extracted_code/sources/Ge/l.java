package ge;

import A.B;
import Ig.J;
import de.C2957h;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;
import le.r;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f45332a = Pattern.compile("[\\[\\]\\.#$]");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f45333b = Pattern.compile("[\\[\\]\\.#\\$\\/\\u0000-\\u001F\\u007F]");

    public static TreeMap a(C2957h c2957h, Map map) {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry entry : map.entrySet()) {
            C2957h c2957h2 = new C2957h((String) entry.getKey());
            Object value = entry.getValue();
            new J(c2957h.n(c2957h2)).i(value);
            String str = !c2957h2.isEmpty() ? c2957h2.w().f51393a : "";
            if (str.equals(".sv") || str.equals(".value")) {
                throw new Yd.d("Path '" + c2957h2 + "' contains disallowed child name: " + str);
            }
            r J10 = str.equals(".priority") ? AbstractC5192a.J(c2957h2, value) : kotlin.jvm.internal.k.f(value, le.j.f51404e);
            e(value);
            treeMap.put(c2957h2, J10);
        }
        C2957h c2957h3 = null;
        for (C2957h c2957h4 : treeMap.keySet()) {
            k.c(c2957h3 == null || c2957h3.compareTo(c2957h4) < 0);
            if (c2957h3 != null && c2957h3.t(c2957h4)) {
                throw new Yd.d("Path '" + c2957h3 + "' is an ancestor of '" + c2957h4 + "' in an update.");
            }
            c2957h3 = c2957h4;
        }
        return treeMap;
    }

    public static void b(String str) {
        if (str != null && !str.equals(".info") && f45333b.matcher(str).find() && !str.equals("[MAX_KEY]") && !str.equals("[MIN_NAME]")) {
            throw new Yd.d(B.m("Invalid key: ", str, ". Keys must not contain '/', '.', '#', '$', '[', or ']'"));
        }
    }

    public static void c(String str) {
        if (f45332a.matcher(str).find()) {
            throw new Yd.d(B.m("Invalid Firebase Database path: ", str, ". Firebase Database paths must not contain '.', '#', '$', '[', or ']'"));
        }
    }

    public static void d(String str) {
        if (str.startsWith(".info")) {
            c(str.substring(5));
        } else if (str.startsWith("/.info")) {
            c(str.substring(6));
        } else {
            c(str);
        }
    }

    public static void e(Object obj) {
        if (!(obj instanceof Map)) {
            if (obj instanceof List) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    e(it.next());
                }
                return;
            } else {
                if ((obj instanceof Double) || (obj instanceof Float)) {
                    double doubleValue = ((Double) obj).doubleValue();
                    if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
                        throw new Yd.d("Invalid value: Value cannot be NaN, Inf or -Inf.");
                    }
                    return;
                }
                return;
            }
        }
        Map map = (Map) obj;
        if (map.containsKey(".sv")) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null || str.length() <= 0 || !(str.equals(".value") || str.equals(".priority") || (!str.startsWith(".") && !f45333b.matcher(str).find()))) {
                throw new Yd.d(B.m("Invalid key: ", str, ". Keys must not contain '/', '.', '#', '$', '[', or ']'"));
            }
            e(entry.getValue());
        }
    }

    public static void f(C2957h c2957h) {
        le.c x10 = c2957h.x();
        if (x10 == null || !x10.f51393a.startsWith(".")) {
            return;
        }
        throw new Yd.d("Invalid write location: " + c2957h.toString());
    }
}
