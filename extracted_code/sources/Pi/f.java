package Pi;

import dl.G;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class f implements G {

    /* renamed from: a, reason: collision with root package name */
    public final Object f12471a;

    public f(Object context) {
        Intrinsics.d(context, "context");
        this.f12471a = context;
    }

    public abstract Object a(Object obj, Cj.c cVar);

    public abstract Object b();

    public abstract Object c(Continuation continuation);

    public abstract Object d(Object obj, Continuation continuation);
}
