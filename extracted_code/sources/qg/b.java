package Qg;

import A2.k;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.Z;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b implements io.flutter.plugin.platform.h {

    /* renamed from: a, reason: collision with root package name */
    public final i f12916a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f12917b;

    /* renamed from: c, reason: collision with root package name */
    public double f12918c;

    /* renamed from: d, reason: collision with root package name */
    public final a f12919d;

    public b(Context context, i handler) {
        Intrinsics.d(context, "context");
        Intrinsics.d(handler, "handler");
        this.f12916a = handler;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f12917b = frameLayout;
        this.f12918c = -1.0d;
        a aVar = new a(0, this);
        this.f12919d = aVar;
        j jVar = handler.f12942h;
        if (jVar == null) {
            jVar = new j();
            if (!jVar.f12947d) {
                jVar.f12946c.b(null);
                jVar.f12947d = true;
            }
            jVar.f12944a.h(EnumC1343q.f21744e);
            handler.f12942h = jVar;
        }
        Z.f(frameLayout, jVar);
        Z.g(frameLayout, jVar);
        k.V(frameLayout, jVar);
        jVar.f12944a.h(EnumC1343q.f21744e);
        a();
        frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
    }

    public final void a() {
        i iVar = this.f12916a;
        FrameLayout parent = this.f12917b;
        iVar.getClass();
        Intrinsics.d(parent, "parent");
        View view = iVar.f12943i;
        if (view == null) {
            PaymentMethodComponent paymentMethodComponent = iVar.f12939e;
            if (paymentMethodComponent == null || (view = paymentMethodComponent.provideView(parent)) == null) {
                view = null;
            } else {
                iVar.f12943i = view;
            }
        }
        if (view == null) {
            return;
        }
        ViewParent parent2 = view.getParent();
        ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        this.f12917b.removeAllViews();
        this.f12917b.addView(view);
    }

    @Override // io.flutter.plugin.platform.h
    public final void dispose() {
        FrameLayout frameLayout = this.f12917b;
        if (frameLayout.getViewTreeObserver().isAlive()) {
            frameLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this.f12919d);
        }
        frameLayout.removeAllViews();
    }

    @Override // io.flutter.plugin.platform.h
    public final View getView() {
        FrameLayout frameLayout = this.f12917b;
        if (frameLayout.getChildCount() == 0) {
            a();
        }
        return frameLayout;
    }
}
