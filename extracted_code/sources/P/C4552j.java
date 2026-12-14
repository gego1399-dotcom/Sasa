package p;

import R1.C0748b0;
import R1.InterfaceC0750c0;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.j1;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: p.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4552j {

    /* renamed from: c, reason: collision with root package name */
    public Interpolator f53773c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC0750c0 f53774d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f53775e;

    /* renamed from: b, reason: collision with root package name */
    public long f53772b = -1;

    /* renamed from: f, reason: collision with root package name */
    public final j1 f53776f = new j1(this);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f53771a = new ArrayList();

    public final void a() {
        if (this.f53775e) {
            Iterator it = this.f53771a.iterator();
            while (it.hasNext()) {
                ((C0748b0) it.next()).b();
            }
            this.f53775e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f53775e) {
            return;
        }
        Iterator it = this.f53771a.iterator();
        while (it.hasNext()) {
            C0748b0 c0748b0 = (C0748b0) it.next();
            long j10 = this.f53772b;
            if (j10 >= 0) {
                c0748b0.c(j10);
            }
            Interpolator interpolator = this.f53773c;
            if (interpolator != null && (view = (View) c0748b0.f13133a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f53774d != null) {
                c0748b0.d(this.f53776f);
            }
            View view2 = (View) c0748b0.f13133a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f53775e = true;
    }
}
