package androidx.recyclerview.widget;

import R1.C0747b;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* loaded from: classes3.dex */
public final class I0 extends C0747b {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f22004d;

    /* renamed from: e, reason: collision with root package name */
    public final H0 f22005e;

    public I0(RecyclerView recyclerView) {
        this.f22004d = recyclerView;
        H0 h02 = this.f22005e;
        if (h02 != null) {
            this.f22005e = h02;
        } else {
            this.f22005e = new H0(this);
        }
    }

    @Override // R1.C0747b
    public final void d(View view, AccessibilityEvent accessibilityEvent) {
        super.d(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f22004d.M()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // R1.C0747b
    public final void e(View view, S1.f fVar) {
        this.f13131a.onInitializeAccessibilityNodeInfo(view, fVar.f14924a);
        RecyclerView recyclerView = this.f22004d;
        if (recyclerView.M() || recyclerView.getLayoutManager() == null) {
            return;
        }
        recyclerView.getLayoutManager().onInitializeAccessibilityNodeInfo(fVar);
    }

    @Override // R1.C0747b
    public final boolean h(View view, int i10, Bundle bundle) {
        if (super.h(view, i10, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f22004d;
        if (recyclerView.M() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        return recyclerView.getLayoutManager().performAccessibilityAction(i10, bundle);
    }
}
