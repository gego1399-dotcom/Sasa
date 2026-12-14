package s0;

import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;

/* renamed from: s0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4760c {
    public static final boolean a(Throwable th2, Function0 function0) {
        List o3;
        Object invoke;
        Intrinsics.d(th2, "<this>");
        Integer num = Fj.a.f5266a;
        C4763f c4763f = null;
        if (num == null || num.intValue() >= 19) {
            Throwable[] suppressed = th2.getSuppressed();
            Intrinsics.c(suppressed, "getSuppressed(...)");
            o3 = ArraysKt.o(suppressed);
        } else {
            Method method = Ej.a.f4293b;
            o3 = (method == null || (invoke = method.invoke(th2, null)) == null) ? CollectionsKt.emptyList() : ArraysKt.o((Throwable[]) invoke);
        }
        List list = o3;
        boolean z5 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Throwable) it.next()) instanceof C4763f) {
                    return false;
                }
            }
        }
        try {
            List list2 = (List) function0.invoke();
            boolean isEmpty = list2.isEmpty();
            z5 = !isEmpty;
            if (!isEmpty) {
                c4763f = new C4763f(list2);
            }
        } catch (Throwable th3) {
            c4763f = th3;
        }
        if (c4763f != null) {
            k.i(th2, c4763f);
        }
        return z5;
    }
}
