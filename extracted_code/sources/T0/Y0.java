package T0;

import android.view.View;
import androidx.lifecycle.InterfaceC1349x;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class Y0 implements View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0891a f15340a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f15341b;

    public Y0(AbstractC0891a abstractC0891a, Ref.ObjectRef objectRef) {
        this.f15340a = abstractC0891a;
        this.f15341b = objectRef;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AbstractC0891a abstractC0891a = this.f15340a;
        InterfaceC1349x c2 = androidx.lifecycle.Z.c(abstractC0891a);
        if (c2 != null) {
            this.f15341b.f50892a = AbstractC0939y0.b(abstractC0891a, c2.getLifecycle());
            abstractC0891a.removeOnAttachStateChangeListener(this);
        } else {
            P0.a.c("View tree for " + abstractC0891a + " has no ViewTreeLifecycleOwner");
            throw new KotlinNothingValueException();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
