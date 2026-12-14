package t0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: t0.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC4835p extends InterfaceC4837r {
    @Override // t0.InterfaceC4837r
    default Object a(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // t0.InterfaceC4837r
    default boolean b(Function1 function1) {
        return ((Boolean) function1.invoke(this)).booleanValue();
    }
}
