package n8;

import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;

/* loaded from: classes3.dex */
public final class g implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final C4479d f52206a;

    /* renamed from: b, reason: collision with root package name */
    public final Function0 f52207b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f52208c;

    public g(C4479d selection, Function0 function0, Function1 function1) {
        Intrinsics.d(selection, "selection");
        this.f52206a = selection;
        this.f52207b = function0;
        this.f52208c = function1;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        if (!modelClass.isAssignableFrom(f.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        return new f(this.f52206a, this.f52207b, this.f52208c);
    }
}
