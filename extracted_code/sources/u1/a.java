package U1;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import yb.C5336e;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f15968a;

    /* renamed from: b, reason: collision with root package name */
    public final b f15969b;

    /* renamed from: c, reason: collision with root package name */
    public I1.b f15970c;

    /* renamed from: d, reason: collision with root package name */
    public I1.b f15971d;

    /* renamed from: e, reason: collision with root package name */
    public c f15972e;

    /* renamed from: f, reason: collision with root package name */
    public final ColorDrawable f15973f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f15974g;

    /* renamed from: h, reason: collision with root package name */
    public int f15975h;

    static {
        new PathInterpolator(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f);
        new PathInterpolator(0.6f, BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f);
        new PathInterpolator(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0.2f, 1.0f);
        new PathInterpolator(0.4f, BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f);
    }

    public a(int i10, int i11) {
        b bVar = new b();
        bVar.f15976a = -1;
        bVar.f15977b = -1;
        I1.b bVar2 = I1.b.f6916e;
        bVar.f15978c = bVar2;
        bVar.f15979d = false;
        bVar.f15980e = null;
        bVar.f15981f = BitmapDescriptorFactory.HUE_RED;
        bVar.f15982g = BitmapDescriptorFactory.HUE_RED;
        bVar.f15983h = 1.0f;
        this.f15969b = bVar;
        this.f15970c = bVar2;
        this.f15971d = bVar2;
        this.f15972e = null;
        if (i10 != 1 && i10 != 2 && i10 != 4 && i10 != 8) {
            throw new IllegalArgumentException(j0.f.f(i10, "Unexpected side: "));
        }
        this.f15968a = i10;
        ColorDrawable colorDrawable = new ColorDrawable();
        this.f15973f = colorDrawable;
        this.f15975h = 0;
        this.f15974g = true;
        if (i11 != 0) {
            this.f15975h = i11;
            colorDrawable.setColor(i11);
            bVar.f15980e = colorDrawable;
            C5336e c5336e = bVar.f15984i;
            if (c5336e != null) {
                ((View) c5336e.f58484b).setBackground(colorDrawable);
            }
        }
    }

    public final void a(float f6) {
        float f10 = f6 * 1.0f;
        b bVar = this.f15969b;
        if (bVar.f15983h != f10) {
            bVar.f15983h = f10;
            C5336e c5336e = bVar.f15984i;
            if (c5336e != null) {
                ((View) c5336e.f58484b).setAlpha(f10);
            }
        }
    }

    public final void b(float f6) {
        float f10 = f6 * 1.0f;
        b bVar = this.f15969b;
        int i10 = this.f15968a;
        if (i10 == 1) {
            float f11 = (-(1.0f - f10)) * bVar.f15976a;
            if (bVar.f15981f != f11) {
                bVar.f15981f = f11;
                C5336e c5336e = bVar.f15984i;
                if (c5336e != null) {
                    ((View) c5336e.f58484b).setTranslationX(f11);
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 2) {
            float f12 = (-(1.0f - f10)) * bVar.f15977b;
            if (bVar.f15982g != f12) {
                bVar.f15982g = f12;
                C5336e c5336e2 = bVar.f15984i;
                if (c5336e2 != null) {
                    ((View) c5336e2.f58484b).setTranslationY(f12);
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 4) {
            float f13 = (1.0f - f10) * bVar.f15976a;
            if (bVar.f15981f != f13) {
                bVar.f15981f = f13;
                C5336e c5336e3 = bVar.f15984i;
                if (c5336e3 != null) {
                    ((View) c5336e3.f58484b).setTranslationX(f13);
                    return;
                }
                return;
            }
            return;
        }
        if (i10 != 8) {
            return;
        }
        float f14 = (1.0f - f10) * bVar.f15977b;
        if (bVar.f15982g != f14) {
            bVar.f15982g = f14;
            C5336e c5336e4 = bVar.f15984i;
            if (c5336e4 != null) {
                ((View) c5336e4.f58484b).setTranslationY(f14);
            }
        }
    }
}
