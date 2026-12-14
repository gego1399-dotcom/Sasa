package Na;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Na.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0609e {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f10658a;

    static {
        HashMap hashMap = new HashMap();
        f10658a = hashMap;
        hashMap.put(Boolean.class, new C0608d(0));
        hashMap.put(Integer.class, new C0608d(1));
        hashMap.put(Long.class, new C0608d(2));
        hashMap.put(Double.class, new C0608d(3));
        hashMap.put(String.class, new C0608d(4));
        hashMap.put(String[].class, new C0608d(5));
        hashMap.put(JSONArray.class, new C0608d(6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Bundle a(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            Object obj = jSONObject.get(key);
            if (obj != JSONObject.NULL) {
                if (obj instanceof JSONObject) {
                    bundle.putBundle(key, a((JSONObject) obj));
                } else {
                    C0608d c0608d = (C0608d) f10658a.get(obj.getClass());
                    if (c0608d == null) {
                        throw new IllegalArgumentException(Intrinsics.j(obj.getClass(), "Unsupported type: "));
                    }
                    Intrinsics.c(key, "key");
                    switch (c0608d.f10657a) {
                        case 0:
                            bundle.putBoolean(key, ((Boolean) obj).booleanValue());
                            break;
                        case 1:
                            bundle.putInt(key, ((Integer) obj).intValue());
                            break;
                        case 2:
                            bundle.putLong(key, ((Long) obj).longValue());
                            break;
                        case 3:
                            bundle.putDouble(key, ((Double) obj).doubleValue());
                            break;
                        case 4:
                            bundle.putString(key, (String) obj);
                            break;
                        case 5:
                            throw new IllegalArgumentException("Unexpected type from JSON");
                        default:
                            JSONArray jSONArray = (JSONArray) obj;
                            ArrayList arrayList = new ArrayList();
                            if (jSONArray.length() != 0) {
                                int length = jSONArray.length();
                                if (length > 0) {
                                    int i10 = 0;
                                    while (true) {
                                        int i11 = i10 + 1;
                                        Object obj2 = jSONArray.get(i10);
                                        if (!(obj2 instanceof String)) {
                                            throw new IllegalArgumentException(Intrinsics.j(obj2.getClass(), "Unexpected type in an array: "));
                                        }
                                        arrayList.add(obj2);
                                        if (i11 < length) {
                                            i10 = i11;
                                        }
                                    }
                                }
                                bundle.putStringArrayList(key, arrayList);
                                break;
                            } else {
                                bundle.putStringArrayList(key, arrayList);
                                break;
                            }
                    }
                }
            }
        }
        return bundle;
    }
}
