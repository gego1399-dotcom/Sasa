package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes4.dex */
public abstract class e0 {
    private i a(int i10) {
        String str;
        if (i10 != 0) {
            str = f();
            if (!TextUtils.isEmpty(str)) {
                return new i(d0.UDID, str);
            }
        } else {
            str = "";
        }
        return new i(d0.EMPTY, str);
    }

    private i b(int i10) {
        String str;
        if ((i10 & 4) != 0) {
            str = f();
            if (!TextUtils.isEmpty(str)) {
                return new i(d0.UDID, str);
            }
        } else {
            str = "";
        }
        return new i(d0.EMPTY, str);
    }

    private boolean e() {
        g1 b7 = s.c().b();
        if (TextUtils.isEmpty(b7.l())) {
            b7.h(o.a());
        }
        return !TextUtils.isEmpty(b7.l());
    }

    private String f() {
        g1 b7 = s.c().b();
        if (TextUtils.isEmpty(b7.i())) {
            b7.e(x0.c());
        }
        return b7.i();
    }

    public abstract String a();

    public abstract String a(String str);

    public abstract String b();

    public abstract String c();

    public abstract int d();

    public i a(Context context) {
        String c2 = c();
        if (!TextUtils.isEmpty(c2)) {
            return new i(d0.UDID, c2);
        }
        String a2 = a();
        if (!TextUtils.isEmpty(a2)) {
            return new i(d0.IMEI, a2);
        }
        boolean e10 = e();
        String b7 = b();
        return !TextUtils.isEmpty(b7) ? e10 ? new i(d0.SN, b7) : new i(d0.UDID, a(b7)) : e10 ? a(d()) : b(d());
    }
}
