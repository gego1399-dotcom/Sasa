package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.auth.o0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2075o0 {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f29421a;

    static {
        char[] cArr = new char[80];
        f29421a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb2, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        b(i10, sb2);
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i11 = 1; i11 < str.length(); i11++) {
                char charAt = str.charAt(i11);
                if (Character.isUpperCase(charAt)) {
                    sb3.append("_");
                }
                sb3.append(Character.toLowerCase(charAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(AbstractC2205j0.J(new T(((String) obj).getBytes(AbstractC2049b0.f29397a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof T) {
            sb2.append(": \"");
            sb2.append(AbstractC2205j0.J((T) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof Y) {
            sb2.append(" {");
            c((Y) obj, sb2, i10 + 2);
            sb2.append("\n");
            b(i10, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i12 = i10 + 2;
        a(sb2, i12, "key", entry.getKey());
        a(sb2, i12, AppMeasurementSdk.ConditionalUserProperty.VALUE, entry.getValue());
        sb2.append("\n");
        b(i10, sb2);
        sb2.append("}");
    }

    public static void b(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f29421a, 0, i11);
            i10 -= i11;
        }
    }

    public static void c(Y y6, StringBuilder sb2, int i10) {
        int i11;
        int i12;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = y6.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i13 = 0;
        while (true) {
            i11 = 3;
            if (i13 >= length) {
                break;
            }
            Method method3 = declaredMethods[i13];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i13++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i11);
            if (!substring.endsWith("List") || substring.endsWith("OrBuilderList") || substring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i12 = i11;
            } else {
                i12 = i11;
                if (method2.getReturnType().equals(List.class)) {
                    a(sb2, i10, substring.substring(0, substring.length() - 4), Y.c(method2, y6, new Object[0]));
                    i11 = i12;
                }
            }
            if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb2, i10, substring.substring(0, substring.length() - 3), Y.c(method, y6, new Object[0]));
            } else if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring.substring(0, substring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object c2 = Y.c(method4, y6, new Object[0]);
                    if (method5 != null) {
                        if (!((Boolean) Y.c(method5, y6, new Object[0])).booleanValue()) {
                        }
                        a(sb2, i10, substring, c2);
                    } else if (c2 instanceof Boolean) {
                        if (!((Boolean) c2).booleanValue()) {
                        }
                        a(sb2, i10, substring, c2);
                    } else if (c2 instanceof Integer) {
                        if (((Integer) c2).intValue() == 0) {
                        }
                        a(sb2, i10, substring, c2);
                    } else if (c2 instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) c2).floatValue()) == 0) {
                        }
                        a(sb2, i10, substring, c2);
                    } else if (c2 instanceof Double) {
                        if (Double.doubleToRawLongBits(((Double) c2).doubleValue()) == 0) {
                        }
                        a(sb2, i10, substring, c2);
                    } else {
                        if (c2 instanceof String) {
                            equals = c2.equals("");
                        } else if (c2 instanceof T) {
                            equals = c2.equals(T.f29385c);
                        } else if (c2 instanceof M) {
                            if (c2 == ((Y) ((Y) ((M) c2)).h(6))) {
                            }
                            a(sb2, i10, substring, c2);
                        } else {
                            if ((c2 instanceof Enum) && ((Enum) c2).ordinal() == 0) {
                            }
                            a(sb2, i10, substring, c2);
                        }
                        if (equals) {
                        }
                        a(sb2, i10, substring, c2);
                    }
                }
            }
            i11 = i12;
        }
        A0 a02 = y6.zzc;
        if (a02 != null) {
            for (int i14 = 0; i14 < a02.f29335a; i14++) {
                a(sb2, i10, String.valueOf(a02.f29336b[i14] >>> 3), a02.f29337c[i14]);
            }
        }
    }
}
