package I;

import R1.AbstractC0752d0;
import R1.E0;
import R1.H0;
import R1.InterfaceC0779x;
import android.os.Build;
import android.view.View;
import java.util.List;

/* loaded from: classes3.dex */
public final class P extends AbstractC0752d0 implements Runnable, InterfaceC0779x, View.OnAttachStateChangeListener {

    /* renamed from: c, reason: collision with root package name */
    public final q0 f6754c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6755d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6756e;

    /* renamed from: f, reason: collision with root package name */
    public H0 f6757f;

    public P(q0 q0Var) {
        super(!q0Var.f6885s ? 1 : 0);
        this.f6754c = q0Var;
    }

    @Override // R1.InterfaceC0779x
    public final H0 C(H0 h02, View view) {
        this.f6757f = h02;
        q0 q0Var = this.f6754c;
        o0 o0Var = q0Var.f6883q;
        E0 e02 = h02.f13098a;
        o0Var.f(AbstractC0461d.i(e02.i(8)));
        if (this.f6755d) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f6756e) {
            q0Var.f6884r.f(AbstractC0461d.i(e02.i(8)));
            q0.a(q0Var, h02);
        }
        return q0Var.f6885s ? H0.f13097b : h02;
    }

    @Override // R1.AbstractC0752d0
    public final void d(R1.m0 m0Var) {
        this.f6755d = false;
        this.f6756e = false;
        H0 h02 = this.f6757f;
        if (m0Var.f13183a.b() > 0 && h02 != null) {
            E0 e02 = h02.f13098a;
            q0 q0Var = this.f6754c;
            q0Var.f6884r.f(AbstractC0461d.i(e02.i(8)));
            q0Var.f6883q.f(AbstractC0461d.i(e02.i(8)));
            q0.a(q0Var, h02);
        }
        this.f6757f = null;
    }

    @Override // R1.AbstractC0752d0
    public final void e(R1.m0 m0Var) {
        this.f6755d = true;
        this.f6756e = true;
    }

    @Override // R1.AbstractC0752d0
    public final H0 f(H0 h02, List list) {
        q0 q0Var = this.f6754c;
        q0.a(q0Var, h02);
        return q0Var.f6885s ? H0.f13097b : h02;
    }

    @Override // R1.AbstractC0752d0
    public final io.sentry.internal.debugmeta.b g(R1.m0 m0Var, io.sentry.internal.debugmeta.b bVar) {
        this.f6755d = false;
        return bVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6755d) {
            this.f6755d = false;
            this.f6756e = false;
            H0 h02 = this.f6757f;
            if (h02 != null) {
                q0 q0Var = this.f6754c;
                q0Var.f6884r.f(AbstractC0461d.i(h02.f13098a.i(8)));
                q0.a(q0Var, h02);
                this.f6757f = null;
            }
        }
    }
}
