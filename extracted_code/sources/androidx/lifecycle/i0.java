package androidx.lifecycle;

import Rj.InterfaceC0848d;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* loaded from: classes.dex */
public interface i0 {
    default f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default f0 create(Class modelClass, AbstractC4845c extras) {
        Intrinsics.d(modelClass, "modelClass");
        Intrinsics.d(extras, "extras");
        return create(modelClass);
    }

    default f0 create(InterfaceC0848d modelClass, AbstractC4845c extras) {
        Intrinsics.d(modelClass, "modelClass");
        Intrinsics.d(extras, "extras");
        return create(A2.k.A(modelClass), extras);
    }
}
