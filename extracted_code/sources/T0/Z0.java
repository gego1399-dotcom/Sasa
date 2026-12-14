package T0;

import M0.C0585d;
import androidx.lifecycle.InterfaceC1349x;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class Z0 implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public static final Z0 f15345a = new Z0();

    @Override // T0.a1
    public final Function0 a(AbstractC0891a abstractC0891a) {
        if (!abstractC0891a.isAttachedToWindow()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Y0 y02 = new Y0(abstractC0891a, objectRef);
            abstractC0891a.addOnAttachStateChangeListener(y02);
            objectRef.f50892a = new C0585d(8, abstractC0891a, y02);
            return new X0(objectRef);
        }
        InterfaceC1349x c2 = androidx.lifecycle.Z.c(abstractC0891a);
        if (c2 != null) {
            return AbstractC0939y0.b(abstractC0891a, c2.getLifecycle());
        }
        P0.a.c("View tree for " + abstractC0891a + " has no ViewTreeLifecycleOwner");
        throw new KotlinNothingValueException();
    }
}
