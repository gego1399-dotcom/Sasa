package bh;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: c, reason: collision with root package name */
    public static final Lazy f23152c = LazyKt.lazy(new b6.l(21));

    /* renamed from: a, reason: collision with root package name */
    public final Sh.f f23153a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23154b;

    public m(Sh.f binaryMessenger) {
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        this.f23153a = binaryMessenger;
        this.f23154b = "";
    }
}
