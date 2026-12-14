package dl;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: dl.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3025B implements Aj.j {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f42925a;

    /* renamed from: b, reason: collision with root package name */
    public final Aj.j f42926b;

    public C3025B(Aj.j baseKey, Function1 function1) {
        Intrinsics.d(baseKey, "baseKey");
        this.f42925a = function1;
        this.f42926b = baseKey instanceof C3025B ? ((C3025B) baseKey).f42926b : baseKey;
    }
}
