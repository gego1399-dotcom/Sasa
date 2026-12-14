package B2;

import C2.P;
import android.os.Bundle;
import android.text.Spanned;

/* loaded from: classes3.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1464a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f1465b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f1466c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f1467d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f1468e;

    static {
        String str = P.f2293a;
        f1464a = Integer.toString(0, 36);
        f1465b = Integer.toString(1, 36);
        f1466c = Integer.toString(2, 36);
        f1467d = Integer.toString(3, 36);
        f1468e = Integer.toString(4, 36);
    }

    public static Bundle a(Spanned spanned, Object obj, int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f1464a, spanned.getSpanStart(obj));
        bundle2.putInt(f1465b, spanned.getSpanEnd(obj));
        bundle2.putInt(f1466c, spanned.getSpanFlags(obj));
        bundle2.putInt(f1467d, i10);
        if (bundle != null) {
            bundle2.putBundle(f1468e, bundle);
        }
        return bundle2;
    }
}
