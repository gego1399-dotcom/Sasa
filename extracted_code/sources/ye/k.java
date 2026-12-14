package Ye;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import cf.C1602a;
import ci.C1624g;
import ci.C1632k;
import com.google.firebase.messaging.ServiceStarter;
import com.google.maps.android.ui.RotationLayout;
import com.talabat.R;
import dc.C2914i0;
import de.C2959j;
import ef.C3210b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import lc.C4151b;

/* loaded from: classes3.dex */
public abstract class k implements a {

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f18778s = {10, 20, 50, 100, 200, ServiceStarter.ERROR_UNKNOWN, 1000};

    /* renamed from: t, reason: collision with root package name */
    public static final DecelerateInterpolator f18779t = new DecelerateInterpolator();

    /* renamed from: a, reason: collision with root package name */
    public final C2914i0 f18780a;

    /* renamed from: b, reason: collision with root package name */
    public final C2959j f18781b;

    /* renamed from: c, reason: collision with root package name */
    public final We.c f18782c;

    /* renamed from: g, reason: collision with root package name */
    public final ShapeDrawable f18786g;

    /* renamed from: l, reason: collision with root package name */
    public Set f18791l;
    public float n;

    /* renamed from: p, reason: collision with root package name */
    public C1624g f18793p;

    /* renamed from: q, reason: collision with root package name */
    public C1632k f18794q;

    /* renamed from: r, reason: collision with root package name */
    public C1632k f18795r;

    /* renamed from: f, reason: collision with root package name */
    public final ExecutorService f18785f = Executors.newSingleThreadExecutor();

    /* renamed from: h, reason: collision with root package name */
    public Set f18787h = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: i, reason: collision with root package name */
    public final SparseArray f18788i = new SparseArray();

    /* renamed from: j, reason: collision with root package name */
    public final f f18789j = new f(0);

    /* renamed from: k, reason: collision with root package name */
    public final int f18790k = 4;
    public final f m = new f(0);

    /* renamed from: o, reason: collision with root package name */
    public final j f18792o = new j(this, 0);

    /* renamed from: d, reason: collision with root package name */
    public final boolean f18783d = true;

    /* renamed from: e, reason: collision with root package name */
    public final long f18784e = 300;

    public k(Context context, C2914i0 c2914i0, We.c cVar) {
        this.f18780a = c2914i0;
        float f6 = context.getResources().getDisplayMetrics().density;
        C2959j c2959j = new C2959j(context);
        this.f18781b = c2959j;
        C3210b c3210b = new C3210b(context);
        c3210b.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        c3210b.setId(R.id.amu_text);
        int i10 = (int) (12.0f * f6);
        c3210b.setPadding(i10, i10, i10, i10);
        RotationLayout rotationLayout = (RotationLayout) c2959j.f42404c;
        rotationLayout.removeAllViews();
        rotationLayout.addView(c3210b);
        View findViewById = rotationLayout.findViewById(R.id.amu_text);
        TextView textView = findViewById instanceof TextView ? (TextView) findViewById : null;
        c2959j.f42405d = textView;
        if (textView != null) {
            textView.setTextAppearance(context, R.style.amu_ClusterIcon_TextAppearance);
        }
        this.f18786g = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-2130706433);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.f18786g});
        int i11 = (int) (f6 * 3.0f);
        layerDrawable.setLayerInset(1, i11, i11, i11, i11);
        c2959j.K(layerDrawable);
        this.f18782c = cVar;
    }

    public static C1602a g(k kVar, ArrayList arrayList, C1602a c1602a) {
        C1602a c1602a2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i10 = kVar.f18782c.f18009d.f18325b.f18321b.f18318b;
            double d7 = i10 * i10;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1602a c1602a3 = (C1602a) it.next();
                double d8 = c1602a3.f23730a - c1602a.f23730a;
                double d10 = c1602a3.f23731b - c1602a.f23731b;
                double d11 = (d10 * d10) + (d8 * d8);
                if (d11 < d7) {
                    c1602a2 = c1602a3;
                    d7 = d11;
                }
            }
        }
        return c1602a2;
    }

    @Override // Ye.a
    public final void a() {
        We.c cVar = this.f18782c;
        Ze.a aVar = cVar.f18007b;
        aVar.f19313e = new c(this);
        aVar.f19311c = new c(this);
        aVar.f19312d = new b(this);
        Ze.a aVar2 = cVar.f18008c;
        aVar2.f19313e = new b(this);
        aVar2.f19311c = new b(this);
        aVar2.f19312d = new b(this);
    }

    @Override // Ye.a
    public final void b(C1624g c1624g) {
        this.f18793p = c1624g;
    }

    @Override // Ye.a
    public final void c(C1632k c1632k) {
        this.f18795r = c1632k;
    }

    @Override // Ye.a
    public final void d() {
        We.c cVar = this.f18782c;
        Ze.a aVar = cVar.f18007b;
        aVar.f19313e = null;
        aVar.f19311c = null;
        aVar.f19312d = null;
        Ze.a aVar2 = cVar.f18008c;
        aVar2.f19313e = null;
        aVar2.f19311c = null;
        aVar2.f19312d = null;
    }

    @Override // Ye.a
    public final void e(Set set) {
        j jVar = this.f18792o;
        synchronized (jVar) {
            jVar.f18776c = new i((k) jVar.f18777d, set, 0);
        }
        jVar.sendEmptyMessage(0);
    }

    @Override // Ye.a
    public final void f(C1632k c1632k) {
        this.f18794q = c1632k;
    }

    public final C4151b h(We.a aVar) {
        String str;
        int size = aVar.getSize();
        int[] iArr = f18778s;
        if (size > iArr[0]) {
            int i10 = 0;
            while (true) {
                if (i10 >= 6) {
                    size = iArr[6];
                    break;
                }
                int i11 = i10 + 1;
                if (size < iArr[i11]) {
                    size = iArr[i10];
                    break;
                }
                i10 = i11;
            }
        }
        SparseArray sparseArray = this.f18788i;
        C4151b c4151b = (C4151b) sparseArray.get(size);
        if (c4151b != null) {
            return c4151b;
        }
        Paint paint = this.f18786g.getPaint();
        float min = 300.0f - Math.min(size, 300.0f);
        paint.setColor(Color.HSVToColor(new float[]{((min * min) / 90000.0f) * 220.0f, 1.0f, 0.6f}));
        C2959j c2959j = this.f18781b;
        Context context = (Context) c2959j.f42403b;
        TextView textView = (TextView) c2959j.f42405d;
        if (textView != null) {
            textView.setTextAppearance(context, R.style.amu_ClusterIcon_TextAppearance);
        }
        if (size < iArr[0]) {
            str = String.valueOf(size);
        } else {
            str = size + "+";
        }
        C4151b p10 = im.c.p(c2959j.F(str));
        sparseArray.put(size, p10);
        return p10;
    }
}
