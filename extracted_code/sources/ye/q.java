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
import ci.C1611G;
import ci.C1624g;
import ci.C1632k;
import com.google.android.gms.maps.model.MarkerOptions;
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
public class q implements a {

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f18813s = {10, 20, 50, 100, 200, ServiceStarter.ERROR_UNKNOWN, 1000};

    /* renamed from: t, reason: collision with root package name */
    public static final DecelerateInterpolator f18814t = new DecelerateInterpolator();

    /* renamed from: a, reason: collision with root package name */
    public final C2914i0 f18815a;

    /* renamed from: b, reason: collision with root package name */
    public final C2959j f18816b;

    /* renamed from: c, reason: collision with root package name */
    public final We.c f18817c;

    /* renamed from: g, reason: collision with root package name */
    public final ShapeDrawable f18821g;

    /* renamed from: l, reason: collision with root package name */
    public Set f18826l;
    public float n;

    /* renamed from: p, reason: collision with root package name */
    public C1624g f18828p;

    /* renamed from: q, reason: collision with root package name */
    public C1632k f18829q;

    /* renamed from: r, reason: collision with root package name */
    public C1632k f18830r;

    /* renamed from: f, reason: collision with root package name */
    public final ExecutorService f18820f = Executors.newSingleThreadExecutor();

    /* renamed from: h, reason: collision with root package name */
    public Set f18822h = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: i, reason: collision with root package name */
    public final SparseArray f18823i = new SparseArray();

    /* renamed from: j, reason: collision with root package name */
    public final Ve.a f18824j = new Ve.a(6);

    /* renamed from: k, reason: collision with root package name */
    public final int f18825k = 4;
    public final Ve.a m = new Ve.a(6);

    /* renamed from: o, reason: collision with root package name */
    public final j f18827o = new j(this, 1);

    /* renamed from: d, reason: collision with root package name */
    public final boolean f18818d = true;

    /* renamed from: e, reason: collision with root package name */
    public final long f18819e = 300;

    public q(Context context, C2914i0 c2914i0, We.c cVar) {
        this.f18815a = c2914i0;
        float f6 = context.getResources().getDisplayMetrics().density;
        C2959j c2959j = new C2959j(context);
        this.f18816b = c2959j;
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
        this.f18821g = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-2130706433);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.f18821g});
        int i11 = (int) (f6 * 3.0f);
        layerDrawable.setLayerInset(1, i11, i11, i11, i11);
        c2959j.K(layerDrawable);
        this.f18817c = cVar;
    }

    public static C1602a g(q qVar, ArrayList arrayList, C1602a c1602a) {
        C1602a c1602a2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i10 = qVar.f18817c.f18009d.f18325b.f18321b.f18318b;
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
        We.c cVar = this.f18817c;
        Ze.a aVar = cVar.f18007b;
        aVar.f19313e = new l(this, 0);
        aVar.f19311c = new l(this, 1);
        aVar.f19312d = new l(this, 2);
        Ze.a aVar2 = cVar.f18008c;
        aVar2.f19313e = new l(this, 3);
        aVar2.f19311c = new l(this, 4);
        aVar2.f19312d = new l(this, 2);
    }

    @Override // Ye.a
    public final void b(C1624g c1624g) {
        this.f18828p = c1624g;
    }

    @Override // Ye.a
    public final void c(C1632k c1632k) {
        this.f18830r = c1632k;
    }

    @Override // Ye.a
    public final void d() {
        We.c cVar = this.f18817c;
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
        j jVar = this.f18827o;
        synchronized (jVar) {
            jVar.f18776c = new i((q) jVar.f18777d, set, 1);
        }
        jVar.sendEmptyMessage(0);
    }

    @Override // Ye.a
    public final void f(C1632k c1632k) {
        this.f18829q = c1632k;
    }

    public final C4151b h(We.a aVar) {
        String str;
        int size = aVar.getSize();
        int[] iArr = f18813s;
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
        SparseArray sparseArray = this.f18823i;
        C4151b c4151b = (C4151b) sparseArray.get(size);
        if (c4151b != null) {
            return c4151b;
        }
        Paint paint = this.f18821g.getPaint();
        float min = 300.0f - Math.min(size, 300.0f);
        paint.setColor(Color.HSVToColor(new float[]{((min * min) / 90000.0f) * 220.0f, 1.0f, 0.6f}));
        C2959j c2959j = this.f18816b;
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

    public void i(C1611G c1611g, MarkerOptions markerOptions) {
        String str;
        MarkerOptions markerOptions2 = c1611g.f23779a;
        String str2 = markerOptions2.f30729b;
        if (str2 != null && (str = markerOptions2.f30730c) != null) {
            markerOptions.f30729b = str2;
            markerOptions.f30730c = str;
        } else if (str2 != null) {
            markerOptions.f30729b = str2;
        } else {
            String str3 = markerOptions2.f30730c;
            if (str3 != null) {
                markerOptions.f30729b = str3;
            }
        }
        c1611g.e();
        markerOptions.n = c1611g.e().floatValue();
    }

    public void j(C1611G c1611g, lc.f fVar) {
    }
}
