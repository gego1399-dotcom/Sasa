package com.fingerprintjs.android.fpjs_pro;

import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ f[] f26910a;

    static {
        f[] fVarArr = {new f(CheckoutConstants.DEFAULT_ACI_INSTANT_PAY_COUNTRY, 0, "https://api.fpjs.io"), new f("EU", 1, "https://eu.api.fpjs.io"), new f("AP", 2, "https://ap.api.fpjs.io")};
        f26910a = fVarArr;
        P4.y.P(fVarArr);
    }

    public f(String str, int i10, String str2) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f26910a.clone();
    }
}
