package Ec;

import R1.W;
import Tc.f;
import Tc.g;
import Tc.j;
import Tc.u;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import com.talabat.R;
import java.util.WeakHashMap;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final MaterialButton f4205a;

    /* renamed from: b, reason: collision with root package name */
    public j f4206b;

    /* renamed from: c, reason: collision with root package name */
    public int f4207c;

    /* renamed from: d, reason: collision with root package name */
    public int f4208d;

    /* renamed from: e, reason: collision with root package name */
    public int f4209e;

    /* renamed from: f, reason: collision with root package name */
    public int f4210f;

    /* renamed from: g, reason: collision with root package name */
    public int f4211g;

    /* renamed from: h, reason: collision with root package name */
    public int f4212h;

    /* renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f4213i;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f4214j;

    /* renamed from: k, reason: collision with root package name */
    public ColorStateList f4215k;

    /* renamed from: l, reason: collision with root package name */
    public ColorStateList f4216l;
    public g m;

    /* renamed from: q, reason: collision with root package name */
    public boolean f4219q;

    /* renamed from: s, reason: collision with root package name */
    public RippleDrawable f4221s;

    /* renamed from: t, reason: collision with root package name */
    public int f4222t;
    public boolean n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f4217o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f4218p = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f4220r = true;

    public c(MaterialButton materialButton, j jVar) {
        this.f4205a = materialButton;
        this.f4206b = jVar;
    }

    public final u a() {
        RippleDrawable rippleDrawable = this.f4221s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f4221s.getNumberOfLayers() > 2 ? (u) this.f4221s.getDrawable(2) : (u) this.f4221s.getDrawable(1);
    }

    public final g b(boolean z5) {
        RippleDrawable rippleDrawable = this.f4221s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) ((LayerDrawable) ((InsetDrawable) this.f4221s.getDrawable(0)).getDrawable()).getDrawable(!z5 ? 1 : 0);
    }

    public final void c(j jVar) {
        this.f4206b = jVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(jVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(jVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(jVar);
        }
    }

    public final void d(int i10, int i11) {
        WeakHashMap weakHashMap = W.f13115a;
        MaterialButton materialButton = this.f4205a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i12 = this.f4209e;
        int i13 = this.f4210f;
        this.f4210f = i11;
        this.f4209e = i10;
        if (!this.f4217o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i10) - i12, paddingEnd, (paddingBottom + i11) - i13);
    }

    public final void e() {
        g gVar = new g(this.f4206b);
        MaterialButton materialButton = this.f4205a;
        gVar.i(materialButton.getContext());
        gVar.setTintList(this.f4214j);
        PorterDuff.Mode mode = this.f4213i;
        if (mode != null) {
            gVar.setTintMode(mode);
        }
        float f6 = this.f4212h;
        ColorStateList colorStateList = this.f4215k;
        gVar.f15743a.f15737j = f6;
        gVar.invalidateSelf();
        f fVar = gVar.f15743a;
        if (fVar.f15731d != colorStateList) {
            fVar.f15731d = colorStateList;
            gVar.onStateChange(gVar.getState());
        }
        g gVar2 = new g(this.f4206b);
        gVar2.setTint(0);
        float f10 = this.f4212h;
        int z5 = this.n ? AbstractC5192a.z(materialButton, R.attr.colorSurface) : 0;
        gVar2.f15743a.f15737j = f10;
        gVar2.invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(z5);
        f fVar2 = gVar2.f15743a;
        if (fVar2.f15731d != valueOf) {
            fVar2.f15731d = valueOf;
            gVar2.onStateChange(gVar2.getState());
        }
        g gVar3 = new g(this.f4206b);
        this.m = gVar3;
        gVar3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(Rc.a.a(this.f4216l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), this.f4207c, this.f4209e, this.f4208d, this.f4210f), this.m);
        this.f4221s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        g b7 = b(false);
        if (b7 != null) {
            b7.j(this.f4222t);
            b7.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        g b7 = b(false);
        g b8 = b(true);
        if (b7 != null) {
            float f6 = this.f4212h;
            ColorStateList colorStateList = this.f4215k;
            b7.f15743a.f15737j = f6;
            b7.invalidateSelf();
            f fVar = b7.f15743a;
            if (fVar.f15731d != colorStateList) {
                fVar.f15731d = colorStateList;
                b7.onStateChange(b7.getState());
            }
            if (b8 != null) {
                float f10 = this.f4212h;
                int z5 = this.n ? AbstractC5192a.z(this.f4205a, R.attr.colorSurface) : 0;
                b8.f15743a.f15737j = f10;
                b8.invalidateSelf();
                ColorStateList valueOf = ColorStateList.valueOf(z5);
                f fVar2 = b8.f15743a;
                if (fVar2.f15731d != valueOf) {
                    fVar2.f15731d = valueOf;
                    b8.onStateChange(b8.getState());
                }
            }
        }
    }
}
