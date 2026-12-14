package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;

/* loaded from: classes3.dex */
public final class b implements d {
    public static e o(c cVar) {
        return (e) ((a) cVar).f20634a;
    }

    @Override // androidx.cardview.widget.d
    public final void a(c cVar, float f6) {
        e o3 = o(cVar);
        if (f6 == o3.f20636a) {
            return;
        }
        o3.f20636a = f6;
        o3.b(null);
        o3.invalidateSelf();
    }

    @Override // androidx.cardview.widget.d
    public final float b(c cVar) {
        return o(cVar).f20636a;
    }

    @Override // androidx.cardview.widget.d
    public final void c(c cVar, float f6) {
        ((a) cVar).f20635b.setElevation(f6);
    }

    @Override // androidx.cardview.widget.d
    public final float d(c cVar) {
        return o(cVar).f20640e;
    }

    @Override // androidx.cardview.widget.d
    public final ColorStateList e(c cVar) {
        return o(cVar).f20643h;
    }

    @Override // androidx.cardview.widget.d
    public final float f(c cVar) {
        return o(cVar).f20636a * 2.0f;
    }

    @Override // androidx.cardview.widget.d
    public final void g(a aVar, Context context, ColorStateList colorStateList, float f6, float f10, float f11) {
        e eVar = new e(colorStateList, f6);
        aVar.f20634a = eVar;
        CardView cardView = aVar.f20635b;
        cardView.setBackgroundDrawable(eVar);
        cardView.setClipToOutline(true);
        cardView.setElevation(f10);
        n(aVar, f11);
    }

    @Override // androidx.cardview.widget.d
    public final void h(c cVar) {
        n(cVar, o(cVar).f20640e);
    }

    @Override // androidx.cardview.widget.d
    public final float i(c cVar) {
        return ((a) cVar).f20635b.getElevation();
    }

    @Override // androidx.cardview.widget.d
    public final void j(c cVar) {
        n(cVar, o(cVar).f20640e);
    }

    @Override // androidx.cardview.widget.d
    public final void k(c cVar) {
        a aVar = (a) cVar;
        if (!aVar.f20635b.getUseCompatPadding()) {
            aVar.a(0, 0, 0, 0);
            return;
        }
        float f6 = o(cVar).f20640e;
        float f10 = o(cVar).f20636a;
        CardView cardView = aVar.f20635b;
        int ceil = (int) Math.ceil(f.a(f6, f10, cardView.getPreventCornerOverlap()));
        int ceil2 = (int) Math.ceil(f.b(f6, f10, cardView.getPreventCornerOverlap()));
        aVar.a(ceil, ceil2, ceil, ceil2);
    }

    @Override // androidx.cardview.widget.d
    public final float l(c cVar) {
        return o(cVar).f20636a * 2.0f;
    }

    @Override // androidx.cardview.widget.d
    public final void m(c cVar, ColorStateList colorStateList) {
        e o3 = o(cVar);
        if (colorStateList == null) {
            o3.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        o3.f20643h = colorStateList;
        o3.f20637b.setColor(colorStateList.getColorForState(o3.getState(), o3.f20643h.getDefaultColor()));
        o3.invalidateSelf();
    }

    @Override // androidx.cardview.widget.d
    public final void n(c cVar, float f6) {
        e o3 = o(cVar);
        a aVar = (a) cVar;
        boolean useCompatPadding = aVar.f20635b.getUseCompatPadding();
        boolean preventCornerOverlap = aVar.f20635b.getPreventCornerOverlap();
        if (f6 != o3.f20640e || o3.f20641f != useCompatPadding || o3.f20642g != preventCornerOverlap) {
            o3.f20640e = f6;
            o3.f20641f = useCompatPadding;
            o3.f20642g = preventCornerOverlap;
            o3.b(null);
            o3.invalidateSelf();
        }
        k(cVar);
    }
}
