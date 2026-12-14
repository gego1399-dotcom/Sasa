package io.flutter.plugin.common;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MethodCall {

    /* renamed from: a, reason: collision with root package name */
    public final String f47337a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f47338b;

    public MethodCall(Object obj, String str) {
        this.f47337a = str;
        this.f47338b = obj;
    }

    public final Object a(String str) {
        Object obj = this.f47338b;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Map) {
            return ((Map) obj).get(str);
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).opt(str);
        }
        throw new ClassCastException();
    }

    public final boolean b(String str) {
        Object obj = this.f47338b;
        if (obj == null) {
            return false;
        }
        if (obj instanceof Map) {
            return ((Map) obj).containsKey(str);
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).has(str);
        }
        throw new ClassCastException();
    }
}
