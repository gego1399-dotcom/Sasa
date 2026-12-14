package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* renamed from: androidx.recyclerview.widget.j0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1371j0 {

    /* renamed from: a, reason: collision with root package name */
    public C1357c0 f22244a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f22245b;

    /* renamed from: c, reason: collision with root package name */
    public long f22246c;

    /* renamed from: d, reason: collision with root package name */
    public long f22247d;

    /* renamed from: e, reason: collision with root package name */
    public long f22248e;

    /* renamed from: f, reason: collision with root package name */
    public long f22249f;

    public static void b(G0 g02) {
        int i10 = g02.mFlags;
        if (!g02.isInvalid() && (i10 & 4) == 0) {
            g02.getOldPosition();
            g02.getAbsoluteAdapterPosition();
        }
    }

    public abstract boolean a(G0 g02, G0 g03, Hi.g gVar, Hi.g gVar2);

    public final void c(G0 g02) {
        C1357c0 c1357c0 = this.f22244a;
        if (c1357c0 != null) {
            RecyclerView recyclerView = c1357c0.f22220a;
            boolean z5 = true;
            g02.setIsRecyclable(true);
            if (g02.mShadowedHolder != null && g02.mShadowingHolder == null) {
                g02.mShadowedHolder = null;
            }
            g02.mShadowingHolder = null;
            if (g02.shouldBeKeptAsChild()) {
                return;
            }
            View view = g02.itemView;
            v0 v0Var = recyclerView.f22128c;
            recyclerView.i0();
            C1368i c1368i = recyclerView.f22134f;
            F.S0 s02 = c1368i.f22239b;
            C1357c0 c1357c02 = c1368i.f22238a;
            int indexOfChild = c1357c02.f22220a.indexOfChild(view);
            if (indexOfChild == -1) {
                c1368i.k(view);
            } else if (s02.I(indexOfChild)) {
                s02.N(indexOfChild);
                c1368i.k(view);
                c1357c02.h(indexOfChild);
            } else {
                z5 = false;
            }
            if (z5) {
                G0 K5 = RecyclerView.K(view);
                v0Var.l(K5);
                v0Var.i(K5);
            }
            recyclerView.j0(!z5);
            if (z5 || !g02.isTmpDetached()) {
                return;
            }
            recyclerView.removeDetachedView(g02.itemView, false);
        }
    }

    public abstract void d(G0 g02);

    public abstract void e();

    public abstract boolean f();
}
