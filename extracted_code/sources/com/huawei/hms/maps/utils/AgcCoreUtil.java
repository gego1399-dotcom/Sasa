package com.huawei.hms.maps.utils;

import android.content.Context;
import uf.c;
import uf.d;
import yf.C5347c;

/* loaded from: classes4.dex */
public class AgcCoreUtil {
    public static String getString(Context context, String str) {
        if (c.a() == null) {
            c.b(context);
        }
        if (c.a() == null) {
            LogM.e("AgcCoreUtil", "Agc instance is null.");
            return "";
        }
        d dVar = ((C5347c) c.a()).f58530a;
        return dVar != null ? dVar.getString(str, "") : "";
    }
}
