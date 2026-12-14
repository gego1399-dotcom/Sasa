package G6;

import Fi.N;
import L6.E;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class g implements Of.d {

    /* renamed from: e, reason: collision with root package name */
    public static g f5568e;

    /* renamed from: a, reason: collision with root package name */
    public float f5569a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5570b;

    /* renamed from: c, reason: collision with root package name */
    public Object f5571c;

    /* renamed from: d, reason: collision with root package name */
    public Object f5572d;

    public g(E e10, E e11) {
        this.f5569a = BitmapDescriptorFactory.HUE_RED;
        this.f5570b = e11;
    }

    public static g b() {
        if (f5568e == null) {
            f5568e = new g(new E(6), new E(5));
        }
        return f5568e;
    }

    @Override // Of.d
    public void a(boolean z5) {
        if (z5) {
            Xf.a.f18328g.getClass();
            Xf.a.b();
            return;
        }
        Xf.a.f18328g.getClass();
        Handler handler = Xf.a.f18330i;
        if (handler != null) {
            handler.removeCallbacks(Xf.a.f18332k);
            Xf.a.f18330i = null;
        }
    }

    public g(Context context) {
        this.f5569a = 1;
        this.f5570b = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f5571c = activityManager;
        this.f5572d = new N(2, context.getResources().getDisplayMetrics());
        if (activityManager.isLowRamDevice()) {
            this.f5569a = BitmapDescriptorFactory.HUE_RED;
        }
    }
}
