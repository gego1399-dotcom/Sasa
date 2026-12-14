package Vj;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class p extends o implements d {

    /* renamed from: g, reason: collision with root package name */
    public final Object f17080g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Method method, Object obj) {
        super(method, false, 4);
        Intrinsics.d(method, "method");
        this.f17080g = obj;
    }

    @Override // Vj.o, Vj.e
    public final Object call(Object[] args) {
        Intrinsics.d(args, "args");
        jc.g.i(this, args);
        return e(args, this.f17080g);
    }
}
