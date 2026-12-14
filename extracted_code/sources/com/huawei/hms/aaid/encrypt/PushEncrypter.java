package com.huawei.hms.aaid.encrypt;

import a.AbstractC1046a;
import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.opendevice.o;
import x8.AbstractC5192a;
import za.i;

/* loaded from: classes4.dex */
public class PushEncrypter {
    public static String decrypter(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String b7 = o.b(context);
        if (TextUtils.isEmpty(str)) {
            i.f("CBC", "decrypt 1 content is null");
            return "";
        }
        if (TextUtils.isEmpty(b7)) {
            i.f("CBC", "decrypt 1 key is null");
            return "";
        }
        byte[] C9 = AbstractC5192a.C(b7);
        if (C9.length >= 16) {
            return AbstractC1046a.r(str, C9);
        }
        i.f("CBC", "decrypt 1 key error: 1 key length less than 16 bytes.");
        return "";
    }

    public static String encrypter(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String b7 = o.b(context);
        if (TextUtils.isEmpty(str)) {
            i.f("CBC", "encrypt 1 content is null");
            return "";
        }
        if (TextUtils.isEmpty(b7)) {
            i.f("CBC", "encrypt 1 key is null");
            return "";
        }
        byte[] C9 = AbstractC5192a.C(b7);
        if (C9.length >= 16) {
            return AbstractC1046a.v(str, C9);
        }
        i.f("CBC", "encrypt 1 key error: 1 key length less than 16 bytes.");
        return "";
    }

    public static String encrypterOld(Context context, String str) {
        return TextUtils.isEmpty(str) ? "" : AbstractC1046a.v(str, o.a(context));
    }
}
