package Vj;

import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class v extends x implements d {

    /* renamed from: d, reason: collision with root package name */
    public final Object f17090d;

    public v(Method method, Object obj) {
        super(method, CollectionsKt.emptyList());
        this.f17090d = obj;
    }

    @Override // Vj.e
    public final Object call(Object[] args) {
        Intrinsics.d(args, "args");
        jc.g.i(this, args);
        return this.f17091a.invoke(this.f17090d, Arrays.copyOf(args, args.length));
    }
}
