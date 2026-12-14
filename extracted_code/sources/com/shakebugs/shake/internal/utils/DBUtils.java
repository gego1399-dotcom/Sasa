package com.shakebugs.shake.internal.utils;

import com.google.gson.i;
import com.google.gson.reflect.TypeToken;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class DBUtils {
    public static Map a(i iVar, String str) {
        return (Map) iVar.d(str, new TypeToken<Map<String, String>>() { // from class: com.shakebugs.shake.internal.utils.DBUtils.1
        }.getType());
    }

    public static String a(i iVar, Map map) {
        return iVar.i(map, new TypeToken<Map<String, String>>() { // from class: com.shakebugs.shake.internal.utils.DBUtils.2
        }.getType());
    }
}
