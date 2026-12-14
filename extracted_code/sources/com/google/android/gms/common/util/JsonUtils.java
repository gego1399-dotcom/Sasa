package com.google.android.gms.common.util;

import Sb.b;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class JsonUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f29256a = Pattern.compile("\\\\.");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f29257b = Pattern.compile("[\\\\\"/\b\f\n\r\t]");

    private JsonUtils() {
    }

    public static boolean areJsonValuesEquivalent(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
            JSONObject jSONObject = (JSONObject) obj;
            JSONObject jSONObject2 = (JSONObject) obj2;
            if (jSONObject.length() != jSONObject2.length()) {
                return false;
            }
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (jSONObject2.has(next)) {
                    try {
                        Preconditions.checkNotNull(next);
                        if (!areJsonValuesEquivalent(jSONObject.get(next), jSONObject2.get(next))) {
                        }
                    } catch (JSONException unused) {
                    }
                }
                return false;
            }
            return true;
        }
        if (!(obj instanceof JSONArray) || !(obj2 instanceof JSONArray)) {
            return obj.equals(obj2);
        }
        JSONArray jSONArray = (JSONArray) obj;
        JSONArray jSONArray2 = (JSONArray) obj2;
        if (jSONArray.length() != jSONArray2.length()) {
            return false;
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            if (!areJsonValuesEquivalent(jSONArray.get(i10), jSONArray2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static String escapeString(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Matcher matcher = f29257b.matcher(str);
        StringBuffer stringBuffer = null;
        while (matcher.find()) {
            if (stringBuffer == null) {
                stringBuffer = new StringBuffer();
            }
            char charAt = matcher.group().charAt(0);
            if (charAt == '\f') {
                matcher.appendReplacement(stringBuffer, "\\\\f");
            } else if (charAt == '\r') {
                matcher.appendReplacement(stringBuffer, "\\\\r");
            } else if (charAt == '\"') {
                matcher.appendReplacement(stringBuffer, "\\\\\\\"");
            } else if (charAt == '/') {
                matcher.appendReplacement(stringBuffer, "\\\\/");
            } else if (charAt != '\\') {
                switch (charAt) {
                    case '\b':
                        matcher.appendReplacement(stringBuffer, "\\\\b");
                        break;
                    case '\t':
                        matcher.appendReplacement(stringBuffer, "\\\\t");
                        break;
                    case '\n':
                        matcher.appendReplacement(stringBuffer, "\\\\n");
                        break;
                }
            } else {
                matcher.appendReplacement(stringBuffer, "\\\\\\\\");
            }
        }
        if (stringBuffer == null) {
            return str;
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static String unescapeString(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Pattern pattern = b.f15073a;
        StringBuffer stringBuffer = null;
        if (!TextUtils.isEmpty(str)) {
            Matcher matcher = b.f15073a.matcher(str);
            int i10 = 0;
            StringBuilder sb2 = null;
            while (matcher.find()) {
                if (sb2 == null) {
                    sb2 = new StringBuilder();
                }
                int start = matcher.start();
                int i11 = start;
                while (i11 >= 0 && str.charAt(i11) == '\\') {
                    i11--;
                }
                if ((start - i11) % 2 != 0) {
                    int parseInt = Integer.parseInt(matcher.group().substring(2), 16);
                    sb2.append((CharSequence) str, i10, matcher.start());
                    if (parseInt == 92) {
                        sb2.append("\\\\");
                    } else {
                        sb2.append(Character.toChars(parseInt));
                    }
                    i10 = matcher.end();
                }
            }
            if (sb2 != null) {
                if (i10 < matcher.regionEnd()) {
                    sb2.append((CharSequence) str, i10, matcher.regionEnd());
                }
                str = sb2.toString();
            }
        }
        Matcher matcher2 = f29256a.matcher(str);
        while (matcher2.find()) {
            if (stringBuffer == null) {
                stringBuffer = new StringBuffer();
            }
            char charAt = matcher2.group().charAt(1);
            if (charAt == '\"') {
                matcher2.appendReplacement(stringBuffer, "\"");
            } else if (charAt == '/') {
                matcher2.appendReplacement(stringBuffer, "/");
            } else if (charAt == '\\') {
                matcher2.appendReplacement(stringBuffer, "\\\\");
            } else if (charAt == 'b') {
                matcher2.appendReplacement(stringBuffer, "\b");
            } else if (charAt == 'f') {
                matcher2.appendReplacement(stringBuffer, "\f");
            } else if (charAt == 'n') {
                matcher2.appendReplacement(stringBuffer, "\n");
            } else if (charAt == 'r') {
                matcher2.appendReplacement(stringBuffer, "\r");
            } else {
                if (charAt != 't') {
                    throw new IllegalStateException("Found an escaped character that should never be.");
                }
                matcher2.appendReplacement(stringBuffer, "\t");
            }
        }
        if (stringBuffer == null) {
            return str;
        }
        matcher2.appendTail(stringBuffer);
        return stringBuffer.toString();
    }
}
