package al;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f implements k {

    /* renamed from: a, reason: collision with root package name */
    public final k f20066a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f20067b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f20068c;

    public f(k kVar, boolean z5, Function1 predicate) {
        Intrinsics.d(predicate, "predicate");
        this.f20066a = kVar;
        this.f20067b = z5;
        this.f20068c = predicate;
    }

    @Override // al.k
    public final Iterator iterator() {
        return new e(this);
    }
}
