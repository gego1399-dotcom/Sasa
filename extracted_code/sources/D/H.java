package D;

import C2.AbstractC0226t;
import F.EnumC0338i0;
import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2822a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2823b;

    /* renamed from: c, reason: collision with root package name */
    public long f2824c = 0;

    /* renamed from: d, reason: collision with root package name */
    public EdgeEffect f2825d;

    /* renamed from: e, reason: collision with root package name */
    public EdgeEffect f2826e;

    /* renamed from: f, reason: collision with root package name */
    public EdgeEffect f2827f;

    /* renamed from: g, reason: collision with root package name */
    public EdgeEffect f2828g;

    /* renamed from: h, reason: collision with root package name */
    public EdgeEffect f2829h;

    /* renamed from: i, reason: collision with root package name */
    public EdgeEffect f2830i;

    /* renamed from: j, reason: collision with root package name */
    public EdgeEffect f2831j;

    /* renamed from: k, reason: collision with root package name */
    public EdgeEffect f2832k;

    public H(Context context, int i10) {
        this.f2822a = context;
        this.f2823b = i10;
    }

    public static boolean f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    public static boolean g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !((Build.VERSION.SDK_INT >= 31 ? AbstractC0226t.d(edgeEffect) : 0.0f) == BitmapDescriptorFactory.HUE_RED);
    }

    public final EdgeEffect a(EnumC0338i0 enumC0338i0) {
        int i10 = Build.VERSION.SDK_INT;
        Context context = this.f2822a;
        EdgeEffect a2 = i10 >= 31 ? AbstractC0226t.a(context) : new M(context);
        a2.setColor(this.f2823b);
        if (!q1.r.a(this.f2824c, 0L)) {
            if (enumC0338i0 == EnumC0338i0.f4684a) {
                long j10 = this.f2824c;
                a2.setSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
                return a2;
            }
            long j11 = this.f2824c;
            a2.setSize((int) (j11 & 4294967295L), (int) (j11 >> 32));
        }
        return a2;
    }

    public final EdgeEffect b() {
        EdgeEffect edgeEffect = this.f2826e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect a2 = a(EnumC0338i0.f4684a);
        this.f2826e = a2;
        return a2;
    }

    public final EdgeEffect c() {
        EdgeEffect edgeEffect = this.f2827f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect a2 = a(EnumC0338i0.f4685b);
        this.f2827f = a2;
        return a2;
    }

    public final EdgeEffect d() {
        EdgeEffect edgeEffect = this.f2828g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect a2 = a(EnumC0338i0.f4685b);
        this.f2828g = a2;
        return a2;
    }

    public final EdgeEffect e() {
        EdgeEffect edgeEffect = this.f2825d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect a2 = a(EnumC0338i0.f4684a);
        this.f2825d = a2;
        return a2;
    }
}
