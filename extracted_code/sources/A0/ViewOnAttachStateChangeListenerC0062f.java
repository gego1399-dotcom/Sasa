package A0;

import R1.Z;
import T0.AbstractC0891a;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import com.shakebugs.shake.internal.ViewTreeObserverOnDrawListenerC2790s2;
import com.talabat.R;
import dl.E0;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import q.ViewOnKeyListenerC4613B;

/* renamed from: A0.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ViewOnAttachStateChangeListenerC0062f implements View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f292a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f293b;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0062f(int i10, Object obj) {
        this.f292a = i10;
        this.f293b = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        View view2;
        View view3;
        View view4;
        int i10 = this.f292a;
        Object obj = this.f293b;
        switch (i10) {
            case 0:
                C0063g c0063g = (C0063g) obj;
                Context context = view.getContext();
                if (!c0063g.f298d) {
                    context.getApplicationContext().registerComponentCallbacks(c0063g.f299e);
                    c0063g.f298d = true;
                    break;
                }
                break;
            case 1:
                T0.E e10 = (T0.E) obj;
                AccessibilityManager accessibilityManager = e10.f15229g;
                e10.f15233k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
                accessibilityManager.addAccessibilityStateChangeListener(e10.f15231i);
                accessibilityManager.addTouchExplorationStateChangeListener(e10.f15232j);
                break;
            case 4:
                Wc.m mVar = (Wc.m) obj;
                AccessibilityManager accessibilityManager2 = mVar.f17910t;
                if (mVar.u != null && accessibilityManager2 != null) {
                    WeakHashMap weakHashMap = R1.W.f13115a;
                    if (mVar.isAttachedToWindow()) {
                        accessibilityManager2.addTouchExplorationStateChangeListener(new S1.b(mVar.u));
                        break;
                    }
                }
                break;
            case 5:
                ViewTreeObserverOnDrawListenerC2790s2 viewTreeObserverOnDrawListenerC2790s2 = (ViewTreeObserverOnDrawListenerC2790s2) obj;
                view2 = viewTreeObserverOnDrawListenerC2790s2.f41081b;
                if (view2.getViewTreeObserver().isAlive()) {
                    view4 = viewTreeObserverOnDrawListenerC2790s2.f41081b;
                    view4.getViewTreeObserver().addOnDrawListener(viewTreeObserverOnDrawListenerC2790s2);
                }
                view3 = viewTreeObserverOnDrawListenerC2790s2.f41081b;
                view3.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z5;
        AccessibilityManager accessibilityManager;
        switch (this.f292a) {
            case 0:
                C0063g c0063g = (C0063g) this.f293b;
                Context context = view.getContext();
                if (c0063g.f298d) {
                    context.getApplicationContext().unregisterComponentCallbacks(c0063g.f299e);
                    c0063g.f298d = false;
                    break;
                }
                break;
            case 1:
                T0.E e10 = (T0.E) this.f293b;
                e10.f15234l.removeCallbacks(e10.f15223N);
                AccessibilityManager accessibilityManager2 = e10.f15229g;
                accessibilityManager2.removeAccessibilityStateChangeListener(e10.f15231i);
                accessibilityManager2.removeTouchExplorationStateChangeListener(e10.f15232j);
                break;
            case 2:
                AbstractC0891a abstractC0891a = (AbstractC0891a) this.f293b;
                Iterator it = al.m.k2(Z.f13125a, abstractC0891a.getParent()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            Intrinsics.d(view2, "<this>");
                            Object tag = view2.getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z5 = true;
                            }
                        }
                    }
                }
                if (!z5) {
                    abstractC0891a.d();
                    break;
                }
                break;
            case 3:
                view.removeOnAttachStateChangeListener(this);
                ((E0) this.f293b).b(null);
                break;
            case 4:
                Wc.m mVar = (Wc.m) this.f293b;
                Va.j jVar = mVar.u;
                if (jVar != null && (accessibilityManager = mVar.f17910t) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(new S1.b(jVar));
                    break;
                }
                break;
            case 5:
                break;
            case 6:
                q.e eVar = (q.e) this.f293b;
                ViewTreeObserver viewTreeObserver = eVar.f54124x;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        eVar.f54124x = view.getViewTreeObserver();
                    }
                    eVar.f54124x.removeGlobalOnLayoutListener(eVar.f54112i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                ViewOnKeyListenerC4613B viewOnKeyListenerC4613B = (ViewOnKeyListenerC4613B) this.f293b;
                ViewTreeObserver viewTreeObserver2 = viewOnKeyListenerC4613B.f54078o;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        viewOnKeyListenerC4613B.f54078o = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC4613B.f54078o.removeGlobalOnLayoutListener(viewOnKeyListenerC4613B.f54074i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }
}
