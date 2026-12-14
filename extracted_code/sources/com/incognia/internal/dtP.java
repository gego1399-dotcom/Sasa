package com.incognia.internal;

import android.content.Context;
import java.util.Locale;

/* loaded from: classes.dex */
public final class dtP implements M1 {

    /* renamed from: W, reason: collision with root package name */
    public static final String f37127W;

    /* renamed from: b, reason: collision with root package name */
    public static final String f37128b;

    static {
        f37128b = (String) wGk.f38472U.getValue();
        f37127W = (String) wGk.f38441Mf.getValue();
    }

    @Override // com.incognia.internal.M1
    public final boolean W() {
        return true;
    }

    @Override // com.incognia.internal.M1
    public final int b() {
        return 2;
    }

    @Override // com.incognia.internal.M1
    public final void b(Context context) {
        Nk6 nk6 = QHn.sVU;
        String str = f37128b;
        String W5 = nk6.W(str);
        if (W5 != null) {
            String str2 = f37127W;
            if (kotlin.text.p.m1(W5, str2, false)) {
                nk6.b(str, kotlin.text.p.k1(W5, str2, "").toLowerCase(Locale.getDefault()));
            }
        }
    }
}
