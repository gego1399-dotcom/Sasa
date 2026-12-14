package O4;

import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    public final UUID f11090a;

    /* renamed from: b, reason: collision with root package name */
    public final W4.o f11091b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f11092c;

    public N(UUID id2, W4.o workSpec, Set tags) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(workSpec, "workSpec");
        Intrinsics.d(tags, "tags");
        this.f11090a = id2;
        this.f11091b = workSpec;
        this.f11092c = tags;
    }
}
