package Mc;

import android.content.Context;
import com.talabat.R;
import kc.d;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: f, reason: collision with root package name */
    public static final int f10243f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f10244a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10245b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10246c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10247d;

    /* renamed from: e, reason: collision with root package name */
    public final float f10248e;

    public a(Context context) {
        boolean J10 = d.J(context, R.attr.elevationOverlayEnabled, false);
        int y6 = AbstractC5192a.y(context, R.attr.elevationOverlayColor, 0);
        int y10 = AbstractC5192a.y(context, R.attr.elevationOverlayAccentColor, 0);
        int y11 = AbstractC5192a.y(context, R.attr.colorSurface, 0);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f10244a = J10;
        this.f10245b = y6;
        this.f10246c = y10;
        this.f10247d = y11;
        this.f10248e = f6;
    }
}
