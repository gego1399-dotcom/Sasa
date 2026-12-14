package io.flutter.view;

import Hh.w;
import android.view.accessibility.AccessibilityManager;

/* loaded from: classes.dex */
public final class b implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccessibilityManager f47502a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f47503b;

    public b(f fVar, AccessibilityManager accessibilityManager) {
        this.f47503b = fVar;
        this.f47502a = accessibilityManager;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z5) {
        f fVar = this.f47503b;
        if (fVar.u) {
            return;
        }
        boolean z6 = false;
        if (!z5) {
            fVar.j(false);
            e eVar = fVar.f47596p;
            if (eVar != null) {
                fVar.h(eVar.f47560b, 256);
                fVar.f47596p = null;
            }
        }
        C3.c cVar = fVar.f47599s;
        if (cVar != null) {
            boolean isEnabled = this.f47502a.isEnabled();
            w wVar = (w) cVar.f2418a;
            if (wVar.f6625j.f8089b.f47321a.getIsSoftwareRenderingEnabled()) {
                wVar.setWillNotDraw(false);
                return;
            }
            if (!isEnabled && !z5) {
                z6 = true;
            }
            wVar.setWillNotDraw(z6);
        }
    }
}
