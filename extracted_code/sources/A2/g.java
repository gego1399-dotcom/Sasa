package A2;

import C2.J;
import C2.K;
import I2.Q;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import z2.C5379e;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final gd.s f534a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f535b;

    /* renamed from: c, reason: collision with root package name */
    public Q f536c;

    /* renamed from: d, reason: collision with root package name */
    public C5379e f537d;

    /* renamed from: f, reason: collision with root package name */
    public int f539f;

    /* renamed from: h, reason: collision with root package name */
    public i f541h;

    /* renamed from: g, reason: collision with root package name */
    public float f540g = 1.0f;

    /* renamed from: e, reason: collision with root package name */
    public int f538e = 0;

    public g(Context context, Looper looper, Q q5) {
        this.f534a = Vb.c.K(new f(context, 0));
        this.f536c = q5;
        this.f535b = new Handler(looper);
    }

    public final void a() {
        int i10 = this.f538e;
        if (i10 == 1 || i10 == 0 || this.f541h == null) {
            return;
        }
        ((AudioManager) this.f534a.get()).abandonAudioFocusRequest(this.f541h.b());
    }

    public final void b(int i10) {
        Q q5 = this.f536c;
        if (q5 != null) {
            K k10 = q5.f7084h;
            k10.getClass();
            J b7 = K.b();
            b7.f2279a = k10.f2281a.obtainMessage(33, i10, 0);
            b7.b();
        }
    }

    public final void c(int i10) {
        if (this.f538e == i10) {
            return;
        }
        this.f538e = i10;
        float f6 = i10 == 4 ? 0.2f : 1.0f;
        if (this.f540g == f6) {
            return;
        }
        this.f540g = f6;
        Q q5 = this.f536c;
        if (q5 != null) {
            q5.f7084h.e(34);
        }
    }

    public final int d(int i10, boolean z5) {
        int i11;
        boolean z6 = false;
        if (i10 == 1 || (i11 = this.f539f) != 1) {
            a();
            c(0);
            return 1;
        }
        if (!z5) {
            int i12 = this.f538e;
            if (i12 == 1) {
                return -1;
            }
            if (i12 == 3) {
                return 0;
            }
        } else if (this.f538e != 2) {
            i iVar = this.f541h;
            if (iVar == null) {
                h hVar = iVar == null ? new h(i11) : iVar.a();
                C5379e c5379e = this.f537d;
                if (c5379e != null && c5379e.f58881a == 1) {
                    z6 = true;
                }
                c5379e.getClass();
                hVar.b(c5379e);
                hVar.d(z6);
                hVar.c(new e(0, this), this.f535b);
                this.f541h = hVar.a();
            }
            if (((AudioManager) this.f534a.get()).requestAudioFocus(this.f541h.b()) == 1) {
                c(2);
                return 1;
            }
            c(1);
            return -1;
        }
        return 1;
    }
}
