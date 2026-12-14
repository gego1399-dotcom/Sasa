package Tc;

import Rj.J;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import yc.AbstractC5339a;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public J f15764a = new i();

    /* renamed from: b, reason: collision with root package name */
    public J f15765b = new i();

    /* renamed from: c, reason: collision with root package name */
    public J f15766c = new i();

    /* renamed from: d, reason: collision with root package name */
    public J f15767d = new i();

    /* renamed from: e, reason: collision with root package name */
    public c f15768e = new a(BitmapDescriptorFactory.HUE_RED);

    /* renamed from: f, reason: collision with root package name */
    public c f15769f = new a(BitmapDescriptorFactory.HUE_RED);

    /* renamed from: g, reason: collision with root package name */
    public c f15770g = new a(BitmapDescriptorFactory.HUE_RED);

    /* renamed from: h, reason: collision with root package name */
    public c f15771h = new a(BitmapDescriptorFactory.HUE_RED);

    /* renamed from: i, reason: collision with root package name */
    public e f15772i;

    /* renamed from: j, reason: collision with root package name */
    public e f15773j;

    /* renamed from: k, reason: collision with root package name */
    public e f15774k;

    /* renamed from: l, reason: collision with root package name */
    public e f15775l;

    public j() {
        int i10 = 0;
        this.f15772i = new e(i10);
        this.f15773j = new e(i10);
        this.f15774k = new e(i10);
        this.f15775l = new e(i10);
    }

    public static Dl.c a(Context context, int i10, int i11, a aVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(AbstractC5339a.f58516z);
        try {
            int i12 = obtainStyledAttributes.getInt(0, 0);
            int i13 = obtainStyledAttributes.getInt(3, i12);
            int i14 = obtainStyledAttributes.getInt(4, i12);
            int i15 = obtainStyledAttributes.getInt(2, i12);
            int i16 = obtainStyledAttributes.getInt(1, i12);
            c c2 = c(obtainStyledAttributes, 5, aVar);
            c c4 = c(obtainStyledAttributes, 8, c2);
            c c10 = c(obtainStyledAttributes, 9, c2);
            c c11 = c(obtainStyledAttributes, 7, c2);
            c c12 = c(obtainStyledAttributes, 6, c2);
            Dl.c cVar = new Dl.c(1);
            cVar.f3583a = Zl.b.p(i13);
            cVar.f3587e = c4;
            cVar.f3584b = Zl.b.p(i14);
            cVar.f3588f = c10;
            cVar.f3585c = Zl.b.p(i15);
            cVar.f3589g = c11;
            cVar.f3586d = Zl.b.p(i16);
            cVar.f3590h = c12;
            return cVar;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static Dl.c b(Context context, AttributeSet attributeSet, int i10, int i11) {
        a aVar = new a(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5339a.f58511t, i10, i11);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, aVar);
    }

    public static c c(TypedArray typedArray, int i10, c cVar) {
        TypedValue peekValue = typedArray.peekValue(i10);
        if (peekValue != null) {
            int i11 = peekValue.type;
            if (i11 == 5) {
                return new a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new h(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public final boolean d(RectF rectF) {
        boolean z5 = this.f15775l.getClass().equals(e.class) && this.f15773j.getClass().equals(e.class) && this.f15772i.getClass().equals(e.class) && this.f15774k.getClass().equals(e.class);
        float a2 = this.f15768e.a(rectF);
        return z5 && ((this.f15769f.a(rectF) > a2 ? 1 : (this.f15769f.a(rectF) == a2 ? 0 : -1)) == 0 && (this.f15771h.a(rectF) > a2 ? 1 : (this.f15771h.a(rectF) == a2 ? 0 : -1)) == 0 && (this.f15770g.a(rectF) > a2 ? 1 : (this.f15770g.a(rectF) == a2 ? 0 : -1)) == 0) && ((this.f15765b instanceof i) && (this.f15764a instanceof i) && (this.f15766c instanceof i) && (this.f15767d instanceof i));
    }

    public final Dl.c e() {
        Dl.c cVar = new Dl.c();
        cVar.f3583a = this.f15764a;
        cVar.f3584b = this.f15765b;
        cVar.f3585c = this.f15766c;
        cVar.f3586d = this.f15767d;
        cVar.f3587e = this.f15768e;
        cVar.f3588f = this.f15769f;
        cVar.f3589g = this.f15770g;
        cVar.f3590h = this.f15771h;
        cVar.f3591i = this.f15772i;
        cVar.f3592j = this.f15773j;
        cVar.f3593k = this.f15774k;
        cVar.f3594l = this.f15775l;
        return cVar;
    }
}
