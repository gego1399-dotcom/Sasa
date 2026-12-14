package j5;

import android.view.View;
import androidx.lifecycle.InterfaceC1348w;
import dl.E0;
import io.flutter.plugin.platform.y;
import l5.C4142a;

/* loaded from: classes3.dex */
public final class t implements View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final View f49930a;

    /* renamed from: b, reason: collision with root package name */
    public y f49931b;

    /* renamed from: c, reason: collision with root package name */
    public E0 f49932c;

    /* renamed from: d, reason: collision with root package name */
    public s f49933d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f49934e;

    public t(View view) {
        this.f49930a = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        s sVar = this.f49933d;
        if (sVar == null) {
            return;
        }
        this.f49934e = true;
        sVar.f49925a.b(sVar.f49926b);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        s sVar = this.f49933d;
        if (sVar == null) {
            return;
        }
        androidx.lifecycle.r rVar = sVar.f49928d;
        sVar.f49929e.b(null);
        C4142a c4142a = sVar.f49927c;
        if (c4142a instanceof InterfaceC1348w) {
            rVar.c(c4142a);
        }
        rVar.c(sVar);
    }
}
