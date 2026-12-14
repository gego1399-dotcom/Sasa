package androidx.swiperefreshlayout.widget;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final RectF f22535a = new RectF();

    /* renamed from: b, reason: collision with root package name */
    public final Paint f22536b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f22537c;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f22538d;

    /* renamed from: e, reason: collision with root package name */
    public float f22539e;

    /* renamed from: f, reason: collision with root package name */
    public float f22540f;

    /* renamed from: g, reason: collision with root package name */
    public float f22541g;

    /* renamed from: h, reason: collision with root package name */
    public float f22542h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f22543i;

    /* renamed from: j, reason: collision with root package name */
    public int f22544j;

    /* renamed from: k, reason: collision with root package name */
    public float f22545k;

    /* renamed from: l, reason: collision with root package name */
    public float f22546l;
    public float m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public Path f22547o;

    /* renamed from: p, reason: collision with root package name */
    public float f22548p;

    /* renamed from: q, reason: collision with root package name */
    public float f22549q;

    /* renamed from: r, reason: collision with root package name */
    public int f22550r;

    /* renamed from: s, reason: collision with root package name */
    public int f22551s;

    /* renamed from: t, reason: collision with root package name */
    public int f22552t;
    public int u;

    public d() {
        Paint paint = new Paint();
        this.f22536b = paint;
        Paint paint2 = new Paint();
        this.f22537c = paint2;
        Paint paint3 = new Paint();
        this.f22538d = paint3;
        this.f22539e = BitmapDescriptorFactory.HUE_RED;
        this.f22540f = BitmapDescriptorFactory.HUE_RED;
        this.f22541g = BitmapDescriptorFactory.HUE_RED;
        this.f22542h = 5.0f;
        this.f22548p = 1.0f;
        this.f22552t = 255;
        paint.setStrokeCap(Paint.Cap.SQUARE);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint3.setColor(0);
    }

    public final void a(int i10) {
        this.f22544j = i10;
        this.u = this.f22543i[i10];
    }
}
