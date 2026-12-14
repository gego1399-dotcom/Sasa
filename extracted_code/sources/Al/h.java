package al;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class h implements k {

    /* renamed from: a, reason: collision with root package name */
    public final k f20074a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f20075b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f20076c;

    public h(k kVar, Function1 transformer, Function1 function1) {
        Intrinsics.d(transformer, "transformer");
        this.f20074a = kVar;
        this.f20075b = transformer;
        this.f20076c = function1;
    }

    @Override // al.k
    public final Iterator iterator() {
        return new g(this);
    }
}
