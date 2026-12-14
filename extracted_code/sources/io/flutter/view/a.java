package io.flutter.view;

import Hh.w;
import android.view.accessibility.AccessibilityManager;
import io.flutter.embedding.engine.FlutterJNI;

/* loaded from: classes.dex */
public final class a implements AccessibilityManager.AccessibilityStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f47501a;

    public a(f fVar) {
        this.f47501a = fVar;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z5) {
        f fVar = this.f47501a;
        Bd.o oVar = fVar.f47584b;
        if (fVar.u) {
            return;
        }
        if (z5) {
            ((FlutterJNI) oVar.f1974c).setSemanticsEnabled(true);
        } else {
            fVar.j(false);
            ((FlutterJNI) oVar.f1974c).setSemanticsEnabled(false);
        }
        C3.c cVar = fVar.f47599s;
        if (cVar != null) {
            boolean isTouchExplorationEnabled = fVar.f47585c.isTouchExplorationEnabled();
            w wVar = (w) cVar.f2418a;
            if (wVar.f6625j.f8089b.f47321a.getIsSoftwareRenderingEnabled()) {
                wVar.setWillNotDraw(false);
            } else {
                wVar.setWillNotDraw((z5 || isTouchExplorationEnabled) ? false : true);
            }
        }
    }
}
