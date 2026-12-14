package androidx.recyclerview.widget;

import R1.C0747b;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class H0 extends C0747b {

    /* renamed from: d, reason: collision with root package name */
    public final I0 f22001d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakHashMap f22002e = new WeakHashMap();

    public H0(I0 i02) {
        this.f22001d = i02;
    }

    @Override // R1.C0747b
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        C0747b c0747b = (C0747b) this.f22002e.get(view);
        return c0747b != null ? c0747b.a(view, accessibilityEvent) : this.f13131a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // R1.C0747b
    public final P2.u b(View view) {
        C0747b c0747b = (C0747b) this.f22002e.get(view);
        return c0747b != null ? c0747b.b(view) : super.b(view);
    }

    @Override // R1.C0747b
    public final void d(View view, AccessibilityEvent accessibilityEvent) {
        C0747b c0747b = (C0747b) this.f22002e.get(view);
        if (c0747b != null) {
            c0747b.d(view, accessibilityEvent);
        } else {
            super.d(view, accessibilityEvent);
        }
    }

    @Override // R1.C0747b
    public final void e(View view, S1.f fVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f14924a;
        I0 i02 = this.f22001d;
        RecyclerView recyclerView = i02.f22004d;
        RecyclerView recyclerView2 = i02.f22004d;
        boolean M8 = recyclerView.M();
        View.AccessibilityDelegate accessibilityDelegate = this.f13131a;
        if (M8 || recyclerView2.getLayoutManager() == null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            return;
        }
        recyclerView2.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, fVar);
        C0747b c0747b = (C0747b) this.f22002e.get(view);
        if (c0747b != null) {
            c0747b.e(view, fVar);
        } else {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    @Override // R1.C0747b
    public final void f(View view, AccessibilityEvent accessibilityEvent) {
        C0747b c0747b = (C0747b) this.f22002e.get(view);
        if (c0747b != null) {
            c0747b.f(view, accessibilityEvent);
        } else {
            super.f(view, accessibilityEvent);
        }
    }

    @Override // R1.C0747b
    public final boolean g(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C0747b c0747b = (C0747b) this.f22002e.get(viewGroup);
        return c0747b != null ? c0747b.g(viewGroup, view, accessibilityEvent) : this.f13131a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // R1.C0747b
    public final boolean h(View view, int i10, Bundle bundle) {
        I0 i02 = this.f22001d;
        RecyclerView recyclerView = i02.f22004d;
        RecyclerView recyclerView2 = i02.f22004d;
        if (recyclerView.M() || recyclerView2.getLayoutManager() == null) {
            return super.h(view, i10, bundle);
        }
        C0747b c0747b = (C0747b) this.f22002e.get(view);
        if (c0747b != null) {
            if (c0747b.h(view, i10, bundle)) {
                return true;
            }
        } else if (super.h(view, i10, bundle)) {
            return true;
        }
        return recyclerView2.getLayoutManager().performAccessibilityActionForItem(view, i10, bundle);
    }

    @Override // R1.C0747b
    public final void i(View view, int i10) {
        C0747b c0747b = (C0747b) this.f22002e.get(view);
        if (c0747b != null) {
            c0747b.i(view, i10);
        } else {
            super.i(view, i10);
        }
    }

    @Override // R1.C0747b
    public final void j(View view, AccessibilityEvent accessibilityEvent) {
        C0747b c0747b = (C0747b) this.f22002e.get(view);
        if (c0747b != null) {
            c0747b.j(view, accessibilityEvent);
        } else {
            super.j(view, accessibilityEvent);
        }
    }
}
