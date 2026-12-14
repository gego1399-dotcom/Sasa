package Fl;

import A.B;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class a extends El.a {

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f5268e;

    public final void a(String str, String str2) {
        String str3 = str2.length() + "";
        if (str3.length() < 2) {
            str3 = "0".concat(str3);
        }
        this.f5268e.add(new String[]{str, str3, str2});
        StringBuilder sb2 = new StringBuilder();
        B.z(sb2, this.f4310b, str, "", str3);
        this.f4310b = B.q(sb2, "", str2);
        String str4 = this.f4310b.length() + "";
        if (str4.length() < 2) {
            str4 = "0".concat(str4);
        }
        this.f4312d = str4;
    }
}
