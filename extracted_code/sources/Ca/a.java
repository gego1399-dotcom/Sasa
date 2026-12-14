package Ca;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public Da.c f2637a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f2638b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f2639c;

    /* renamed from: d, reason: collision with root package name */
    public View.OnClickListener f2640d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2641e;

    public final boolean a() {
        return this.f2641e;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intrinsics.d(view, "view");
        View.OnClickListener onClickListener = this.f2640d;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        View view2 = (View) this.f2639c.get();
        View view3 = (View) this.f2638b.get();
        if (view2 == null || view3 == null) {
            return;
        }
        jc.g.H(this.f2637a, view2, view3);
    }
}
