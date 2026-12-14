package Sc;

import android.graphics.Paint;
import android.graphics.Path;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f15074i = new int[3];

    /* renamed from: j, reason: collision with root package name */
    public static final float[] f15075j = {BitmapDescriptorFactory.HUE_RED, 0.5f, 1.0f};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f15076k = new int[4];

    /* renamed from: l, reason: collision with root package name */
    public static final float[] f15077l = {BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0.5f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public final Paint f15078a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f15079b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f15080c;

    /* renamed from: d, reason: collision with root package name */
    public int f15081d;

    /* renamed from: e, reason: collision with root package name */
    public int f15082e;

    /* renamed from: f, reason: collision with root package name */
    public int f15083f;

    /* renamed from: g, reason: collision with root package name */
    public final Path f15084g = new Path();

    /* renamed from: h, reason: collision with root package name */
    public final Paint f15085h;

    public a() {
        Paint paint = new Paint();
        this.f15085h = paint;
        this.f15078a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f15079b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f15080c = new Paint(paint2);
    }

    public final void a(int i10) {
        this.f15081d = I1.a.d(i10, 68);
        this.f15082e = I1.a.d(i10, 20);
        this.f15083f = I1.a.d(i10, 0);
        this.f15078a.setColor(this.f15081d);
    }
}
