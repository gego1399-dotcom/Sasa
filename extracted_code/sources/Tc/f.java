package Tc;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public class f extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public j f15728a;

    /* renamed from: b, reason: collision with root package name */
    public Mc.a f15729b;

    /* renamed from: c, reason: collision with root package name */
    public ColorStateList f15730c;

    /* renamed from: d, reason: collision with root package name */
    public ColorStateList f15731d;

    /* renamed from: e, reason: collision with root package name */
    public ColorStateList f15732e;

    /* renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f15733f;

    /* renamed from: g, reason: collision with root package name */
    public Rect f15734g;

    /* renamed from: h, reason: collision with root package name */
    public final float f15735h;

    /* renamed from: i, reason: collision with root package name */
    public float f15736i;

    /* renamed from: j, reason: collision with root package name */
    public float f15737j;

    /* renamed from: k, reason: collision with root package name */
    public int f15738k;

    /* renamed from: l, reason: collision with root package name */
    public float f15739l;
    public float m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f15740o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint.Style f15741p;

    public f(j jVar) {
        this.f15730c = null;
        this.f15731d = null;
        this.f15732e = null;
        this.f15733f = PorterDuff.Mode.SRC_IN;
        this.f15734g = null;
        this.f15735h = 1.0f;
        this.f15736i = 1.0f;
        this.f15738k = 255;
        this.f15739l = BitmapDescriptorFactory.HUE_RED;
        this.m = BitmapDescriptorFactory.HUE_RED;
        this.n = 0;
        this.f15740o = 0;
        this.f15741p = Paint.Style.FILL_AND_STROKE;
        this.f15728a = jVar;
        this.f15729b = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        g gVar = new g(this);
        gVar.f15747e = true;
        return gVar;
    }

    public f(f fVar) {
        this.f15730c = null;
        this.f15731d = null;
        this.f15732e = null;
        this.f15733f = PorterDuff.Mode.SRC_IN;
        this.f15734g = null;
        this.f15735h = 1.0f;
        this.f15736i = 1.0f;
        this.f15738k = 255;
        this.f15739l = BitmapDescriptorFactory.HUE_RED;
        this.m = BitmapDescriptorFactory.HUE_RED;
        this.n = 0;
        this.f15740o = 0;
        this.f15741p = Paint.Style.FILL_AND_STROKE;
        this.f15728a = fVar.f15728a;
        this.f15729b = fVar.f15729b;
        this.f15737j = fVar.f15737j;
        this.f15730c = fVar.f15730c;
        this.f15731d = fVar.f15731d;
        this.f15733f = fVar.f15733f;
        this.f15732e = fVar.f15732e;
        this.f15738k = fVar.f15738k;
        this.f15735h = fVar.f15735h;
        this.f15740o = fVar.f15740o;
        this.f15736i = fVar.f15736i;
        this.f15739l = fVar.f15739l;
        this.m = fVar.m;
        this.n = fVar.n;
        this.f15741p = fVar.f15741p;
        if (fVar.f15734g != null) {
            this.f15734g = new Rect(fVar.f15734g);
        }
    }
}
