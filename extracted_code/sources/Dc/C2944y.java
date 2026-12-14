package dc;

import android.content.Context;
import android.util.DisplayMetrics;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: dc.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2944y extends AbstractC2903d {

    /* renamed from: d, reason: collision with root package name */
    public static C2944y f42299d;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f42300c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2944y(C2907f c2907f, int i10) {
        super(c2907f);
        this.f42300c = i10;
    }

    private final void g3() {
    }

    private final void h3() {
    }

    public static String i3(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (!(obj instanceof Long)) {
            return obj instanceof Boolean ? String.valueOf(obj) : obj instanceof Throwable ? obj.getClass().getCanonicalName() : "-";
        }
        Long l10 = (Long) obj;
        if (Math.abs(l10.longValue()) < 100) {
            return String.valueOf(obj);
        }
        String str = String.valueOf(obj).charAt(0) != '-' ? "" : "-";
        String valueOf = String.valueOf(Math.abs(l10.longValue()));
        StringBuilder m = j0.f.m(str);
        m.append(Math.round(Math.pow(10.0d, valueOf.length() - 1)));
        m.append("...");
        m.append(str);
        m.append(Math.round(Math.pow(10.0d, valueOf.length()) - 1.0d));
        return m.toString();
    }

    @Override // dc.AbstractC2903d
    public final void c3() {
        switch (this.f42300c) {
            case 0:
                synchronized (C2944y.class) {
                    f42299d = this;
                }
                return;
            case 1:
            default:
                return;
        }
    }

    public void e3(C2938v c2938v, String str) {
        W2(str.length() != 0 ? "Discarding hit. ".concat(str) : new String("Discarding hit. "), c2938v != null ? c2938v.toString() : "no hit data");
    }

    public void f3(String str, HashMap hashMap) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append(',');
            }
            sb2.append((String) entry.getKey());
            sb2.append('=');
            sb2.append((String) entry.getValue());
        }
        W2(str.length() != 0 ? "Discarding hit. ".concat(str) : new String("Discarding hit. "), sb2.toString());
    }

    public z1 j3() {
        d3();
        DisplayMetrics displayMetrics = ((Context) T2().f56995a).getResources().getDisplayMetrics();
        z1 z1Var = new z1();
        z1Var.f42315a = AbstractC2931r0.j(Locale.getDefault());
        z1Var.f42316b = displayMetrics.widthPixels;
        z1Var.f42317c = displayMetrics.heightPixels;
        return z1Var;
    }
}
