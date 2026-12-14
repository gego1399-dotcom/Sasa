package com.huawei.hms.hatool;

import android.util.Log;

/* loaded from: classes4.dex */
public class m0 {

    /* renamed from: a, reason: collision with root package name */
    private boolean f34304a = false;

    /* renamed from: b, reason: collision with root package name */
    private int f34305b = 4;

    private static String a() {
        return "FormalHASDK_2.2.0.314" + p.a();
    }

    public void b(int i10, String str, String str2) {
        a(i10, "FormalHASDK", j0.f.i(str, "=> ", str2));
    }

    public void a(int i10) {
        System.lineSeparator();
        System.lineSeparator();
        a();
        System.lineSeparator();
        this.f34305b = i10;
        this.f34304a = true;
    }

    public void a(int i10, String str, String str2) {
        if (i10 != 3) {
            if (i10 == 5) {
                Log.w(str, str2);
            } else {
                if (i10 != 6) {
                    return;
                }
                Log.e(str, str2);
            }
        }
    }

    public boolean b(int i10) {
        return this.f34304a && i10 >= this.f34305b;
    }
}
