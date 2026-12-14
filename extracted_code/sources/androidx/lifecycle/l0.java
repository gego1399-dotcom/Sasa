package androidx.lifecycle;

import Rj.InterfaceC0848d;
import com.shakebugs.shake.internal.a5;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;
import t2.C4843a;

/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: b, reason: collision with root package name */
    public static final x5.f f21733b = new x5.f(9);

    /* renamed from: a, reason: collision with root package name */
    public final Em.X f21734a;

    public /* synthetic */ l0(m0 m0Var, a5 a5Var) {
        this(m0Var, a5Var, C4843a.f55088b);
    }

    public final f0 a(InterfaceC0848d modelClass, String str) {
        Intrinsics.d(modelClass, "modelClass");
        return this.f21734a.h(modelClass, str);
    }

    public final f0 b(Class cls) {
        InterfaceC0848d D10 = A2.k.D(cls);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return this.f21734a.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
    }

    public l0(m0 store, i0 factory, AbstractC4845c defaultCreationExtras) {
        Intrinsics.d(store, "store");
        Intrinsics.d(factory, "factory");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        this.f21734a = new Em.X(store, factory, defaultCreationExtras);
    }
}
