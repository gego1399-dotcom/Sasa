package f;

import A2.k;
import T0.C0929t0;
import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Z;
import e.n;
import p0.C4557b;

/* renamed from: f.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3225a {

    /* renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f44250a = new ViewGroup.LayoutParams(-2, -2);

    public static void a(n nVar, C4557b c4557b) {
        View childAt = ((ViewGroup) nVar.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        C0929t0 c0929t0 = childAt instanceof C0929t0 ? (C0929t0) childAt : null;
        if (c0929t0 != null) {
            c0929t0.setParentCompositionContext(null);
            c0929t0.setContent(c4557b);
            return;
        }
        C0929t0 c0929t02 = new C0929t0(nVar);
        c0929t02.setParentCompositionContext(null);
        c0929t02.setContent(c4557b);
        View decorView = nVar.getWindow().getDecorView();
        if (Z.c(decorView) == null) {
            Z.f(decorView, nVar);
        }
        if (Z.d(decorView) == null) {
            Z.g(decorView, nVar);
        }
        if (k.q(decorView) == null) {
            k.V(decorView, nVar);
        }
        nVar.setContentView(c0929t02, f44250a);
    }
}
