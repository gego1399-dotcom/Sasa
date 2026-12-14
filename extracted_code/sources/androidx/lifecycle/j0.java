package androidx.lifecycle;

import Rj.InterfaceC0848d;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* loaded from: classes.dex */
public class j0 implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public static j0 f21732a;

    @Override // androidx.lifecycle.i0
    public f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        return q1.j.e(modelClass);
    }

    @Override // androidx.lifecycle.i0
    public f0 create(Class cls, AbstractC4845c extras) {
        Intrinsics.d(extras, "extras");
        return create(cls);
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(InterfaceC0848d modelClass, AbstractC4845c abstractC4845c) {
        Intrinsics.d(modelClass, "modelClass");
        return create(A2.k.A(modelClass), abstractC4845c);
    }
}
