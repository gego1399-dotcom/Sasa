package al;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class x implements k {

    /* renamed from: a, reason: collision with root package name */
    public final k f20104a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f20105b;

    public x(k kVar, Function1 transformer) {
        Intrinsics.d(transformer, "transformer");
        this.f20104a = kVar;
        this.f20105b = transformer;
    }

    @Override // al.k
    public final Iterator iterator() {
        return new w(this);
    }
}
