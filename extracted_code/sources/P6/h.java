package P6;

import C6.m;
import E6.l;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.n;
import com.bumptech.glide.p;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final B6.d f12381a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f12382b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f12383c;

    /* renamed from: d, reason: collision with root package name */
    public final p f12384d;

    /* renamed from: e, reason: collision with root package name */
    public final F6.a f12385e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f12386f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f12387g;

    /* renamed from: h, reason: collision with root package name */
    public n f12388h;

    /* renamed from: i, reason: collision with root package name */
    public e f12389i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f12390j;

    /* renamed from: k, reason: collision with root package name */
    public e f12391k;

    /* renamed from: l, reason: collision with root package name */
    public Bitmap f12392l;
    public e m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f12393o;

    /* renamed from: p, reason: collision with root package name */
    public int f12394p;

    public h(com.bumptech.glide.b bVar, B6.d dVar, int i10, int i11, Bitmap bitmap) {
        F6.a aVar = bVar.f25478a;
        com.bumptech.glide.e eVar = bVar.f25480c;
        p c2 = com.bumptech.glide.b.c(eVar.getBaseContext());
        n a2 = com.bumptech.glide.b.c(eVar.getBaseContext()).h().a(((U6.f) ((U6.f) ((U6.f) new U6.f().d(l.f4066b)).q()).n()).i(i10, i11));
        this.f12383c = new ArrayList();
        this.f12384d = c2;
        Handler handler = new Handler(Looper.getMainLooper(), new g(0, this));
        this.f12385e = aVar;
        this.f12382b = handler;
        this.f12388h = a2;
        this.f12381a = dVar;
        c(K6.c.f9089b, bitmap);
    }

    public final void a() {
        int i10;
        if (!this.f12386f || this.f12387g) {
            return;
        }
        e eVar = this.m;
        if (eVar != null) {
            this.m = null;
            b(eVar);
            return;
        }
        this.f12387g = true;
        B6.d dVar = this.f12381a;
        int i11 = dVar.f1657l.f1633c;
        long uptimeMillis = SystemClock.uptimeMillis() + ((i11 <= 0 || (i10 = dVar.f1656k) < 0) ? 0 : (i10 < 0 || i10 >= i11) ? -1 : ((B6.a) r3.f1635e.get(i10)).f1628i);
        int i12 = (dVar.f1656k + 1) % dVar.f1657l.f1633c;
        dVar.f1656k = i12;
        this.f12391k = new e(this.f12382b, i12, uptimeMillis);
        n y6 = this.f12388h.a((U6.f) new U6.f().m(new X6.b(Double.valueOf(Math.random())))).y(dVar);
        y6.w(this.f12391k, null, y6, Y6.g.f18674a);
    }

    public final void b(e eVar) {
        this.f12387g = false;
        boolean z5 = this.f12390j;
        Handler handler = this.f12382b;
        if (z5) {
            handler.obtainMessage(2, eVar).sendToTarget();
            return;
        }
        if (!this.f12386f) {
            this.m = eVar;
            return;
        }
        if (eVar.f12378g != null) {
            Bitmap bitmap = this.f12392l;
            if (bitmap != null) {
                this.f12385e.d(bitmap);
                this.f12392l = null;
            }
            e eVar2 = this.f12389i;
            this.f12389i = eVar;
            ArrayList arrayList = this.f12383c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                c cVar = (c) ((f) arrayList.get(size));
                Object callback = cVar.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    cVar.stop();
                    cVar.invalidateSelf();
                } else {
                    cVar.invalidateSelf();
                    e eVar3 = ((h) cVar.f12361a.f12360b).f12389i;
                    if ((eVar3 != null ? eVar3.f12376e : -1) == r5.f12381a.f1657l.f1633c - 1) {
                        cVar.f12366f++;
                    }
                    int i10 = cVar.f12367g;
                    if (i10 != -1 && cVar.f12366f >= i10) {
                        cVar.stop();
                    }
                }
            }
            if (eVar2 != null) {
                handler.obtainMessage(2, eVar2).sendToTarget();
            }
        }
        a();
    }

    public final void c(m mVar, Bitmap bitmap) {
        Y6.g.c(mVar, "Argument must not be null");
        Y6.g.c(bitmap, "Argument must not be null");
        this.f12392l = bitmap;
        this.f12388h = this.f12388h.a(new U6.f().o(mVar, true));
        this.n = Y6.m.c(bitmap);
        this.f12393o = bitmap.getWidth();
        this.f12394p = bitmap.getHeight();
    }
}
