package Ca;

import android.view.View;
import android.widget.AdapterView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public Da.c f2642a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f2643b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f2644c;

    /* renamed from: d, reason: collision with root package name */
    public AdapterView.OnItemClickListener f2645d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2646e;

    public final boolean a() {
        return this.f2646e;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        Intrinsics.d(view, "view");
        AdapterView.OnItemClickListener onItemClickListener = this.f2645d;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(adapterView, view, i10, j10);
        }
        View view2 = (View) this.f2644c.get();
        AdapterView adapterView2 = (AdapterView) this.f2643b.get();
        if (view2 == null || adapterView2 == null) {
            return;
        }
        jc.g.H(this.f2642a, view2, adapterView2);
    }
}
