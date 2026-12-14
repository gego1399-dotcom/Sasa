package g2;

import I.C0463f;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import com.google.android.gms.internal.identity.C2111q;
import com.google.firebase.messaging.C2637g;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import y4.C5306A;
import y4.r;

/* renamed from: g2.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3350c {

    /* renamed from: d, reason: collision with root package name */
    public final C2111q f45115d;

    /* renamed from: a, reason: collision with root package name */
    public float f45112a = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: b, reason: collision with root package name */
    public float f45113b = Float.MAX_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public boolean f45114c = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f45116e = false;

    /* renamed from: f, reason: collision with root package name */
    public float f45117f = Float.MAX_VALUE;

    /* renamed from: g, reason: collision with root package name */
    public float f45118g = -3.4028235E38f;

    /* renamed from: h, reason: collision with root package name */
    public long f45119h = 0;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f45121j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f45122k = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public float f45120i = 1.0f;

    /* renamed from: l, reason: collision with root package name */
    public C3351d f45123l = null;
    public float m = Float.MAX_VALUE;

    public C3350c(C0463f c0463f) {
        this.f45115d = new C2111q(17, c0463f);
    }

    public final void a(float f6) {
        if (this.f45116e) {
            this.m = f6;
            return;
        }
        if (this.f45123l == null) {
            this.f45123l = new C3351d(f6);
        }
        C3351d c3351d = this.f45123l;
        double d7 = f6;
        c3351d.f45132i = d7;
        double d8 = (float) d7;
        if (d8 > this.f45117f) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d8 < this.f45118g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double abs = Math.abs(this.f45120i * 0.75f);
        c3351d.f45127d = abs;
        c3351d.f45128e = abs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z5 = this.f45116e;
        if (z5 || z5) {
            return;
        }
        this.f45116e = true;
        if (!this.f45114c) {
            this.f45113b = ((C0463f) this.f45115d.f29522b).f6809b;
        }
        float f10 = this.f45113b;
        if (f10 > this.f45117f || f10 < this.f45118g) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        ThreadLocal threadLocal = C3349b.f45106f;
        if (threadLocal.get() == null) {
            threadLocal.set(new C3349b());
        }
        C3349b c3349b = (C3349b) threadLocal.get();
        ArrayList arrayList = c3349b.f45108b;
        if (arrayList.size() == 0) {
            if (c3349b.f45110d == null) {
                c3349b.f45110d = new C2637g(c3349b.f45109c);
            }
            C2637g c2637g = c3349b.f45110d;
            ((Choreographer) c2637g.f33119c).postFrameCallback((ChoreographerFrameCallbackC3348a) c2637g.f33120d);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public final void b(float f6) {
        ArrayList arrayList;
        ((C0463f) this.f45115d.f29522b).f6809b = f6;
        int i10 = 0;
        while (true) {
            arrayList = this.f45122k;
            if (i10 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i10) != null) {
                r rVar = (r) arrayList.get(i10);
                float f10 = this.f45113b;
                C5306A c5306a = rVar.f58313g;
                long max = Math.max(-1L, Math.min(c5306a.f58343x + 1, Math.round(f10)));
                c5306a.F(max, rVar.f58307a);
                rVar.f58307a = max;
            }
            i10++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }
}
