package com.braze.support;

import A.B;
import B5.C0182h;
import Rh.C;
import c6.C1591d;
import com.braze.enums.BrazeDateFormat;
import com.braze.support.BrazeLogger;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f25334a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final List f25335b = CollectionsKt.listOf("$add", "$remove", "$update", "$identifier_key", "$identifier_value", "$new_object");

    public static final boolean a(String str, Set blocklistedAttributes) {
        Intrinsics.d(blocklistedAttributes, "blocklistedAttributes");
        if (str == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f25334a, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new b6.l(29), 6, (Object) null);
            return false;
        }
        if (!blocklistedAttributes.contains(str)) {
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f25334a, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C0182h(str, 28), 6, (Object) null);
        return false;
    }

    public static final String b(String str) {
        return B.m("Custom attribute key cannot be blocklisted attribute: ", str, ".");
    }

    public static final String c() {
        return "Custom attribute key cannot be null.";
    }

    public static final String d() {
        return "Custom attribute value cannot be null.";
    }

    public static final boolean c(String str) {
        if (str != null) {
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f25334a, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C1591d(25), 6, (Object) null);
        return false;
    }

    public static final String d(Object obj) {
        return C.j(((JSONObject) obj).toString().length(), "JSON Object size (", " bytes) exceeds 76800");
    }

    public static final String c(Object obj) {
        return C.m(obj, "Error parsing date ");
    }

    public final JSONObject a(JSONObject jSONObject, int i10) {
        if (i10 > 50) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1591d(26), 7, (Object) null);
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> keys = jSONObject.keys();
        Intrinsics.c(keys, "keys(...)");
        while (keys.hasNext()) {
            String next = keys.next();
            String ensureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength(next);
            d dVar = f25334a;
            if ((StringsKt.G1(ensureBrazeFieldLength) | StringsKt.w1(ensureBrazeFieldLength, "$", false) | StringsKt.w1(ensureBrazeFieldLength, ".", false)) & (!f25335b.contains(ensureBrazeFieldLength))) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dVar, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new b6.m(next, 28), 6, (Object) null);
            }
            if (!StringsKt.G1(ensureBrazeFieldLength)) {
                if (jSONObject.isNull(next)) {
                    jSONObject2.put(next, JSONObject.NULL);
                } else {
                    Object obj = jSONObject.get(next);
                    Intrinsics.c(obj, "get(...)");
                    Object a2 = dVar.a(obj, i10);
                    if (a2 == null) {
                        return null;
                    }
                    jSONObject2.put(ensureBrazeFieldLength, a2);
                }
            }
        }
        return jSONObject2;
    }

    public static final String b() {
        return "JSON Object nested too deep (limit 50). Returning null.";
    }

    public static final String b(Object obj) {
        return C.m(obj, "Could not add unsupported custom attribute type with value: ");
    }

    public static final String a(String str) {
        return B.m("Nested Custom Attribute Key '", str, "' is invalid.");
    }

    public final JSONArray a(JSONArray jSONArray, int i10) {
        if (i10 > 50) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1591d(27), 7, (Object) null);
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            Object obj = jSONArray.get(i11);
            Intrinsics.c(obj, "get(...)");
            Object a2 = a(obj, i10);
            if (a2 == null) {
                return null;
            }
            jSONArray2.put(a2);
        }
        return jSONArray2;
    }

    public static final String a() {
        return "JSON Object nested too deep (limit 50). Returning null.";
    }

    public final Object a(Object value, int i10) {
        Intrinsics.d(value, "value");
        if ((value instanceof Boolean) || (value instanceof Integer) || (value instanceof Float) || (value instanceof Long) || (value instanceof Double)) {
            return value;
        }
        if (value instanceof String) {
            return ValidationUtils.ensureBrazeFieldLength((String) value);
        }
        if (value instanceof Date) {
            try {
                return DateTimeUtils.formatDate$default((Date) value, BrazeDateFormat.LONG, null, 2, null);
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new X5.b(1, value), 4, (Object) null);
                return null;
            }
        }
        if (value instanceof JSONObject) {
            if (i10 == 0 && ((JSONObject) value).toString().length() > 76800) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new X5.b(2, value), 6, (Object) null);
                return null;
            }
            return a((JSONObject) value, i10 + 1);
        }
        if (value instanceof JSONArray) {
            if (i10 == 0 && ((JSONArray) value).toString().length() > 76800) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new X5.b(3, value), 6, (Object) null);
                return null;
            }
            return a((JSONArray) value, i10 + 1);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new X5.b(4, value), 6, (Object) null);
        return null;
    }

    public static final String a(Object obj) {
        return C.j(((JSONArray) obj).toString().length(), "JSON Array size (", " bytes) exceeds 76800");
    }
}
