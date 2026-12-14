package b2;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class O extends k0 {

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f22685b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(Throwable finalException) {
        super(Integer.MAX_VALUE);
        Intrinsics.d(finalException, "finalException");
        this.f22685b = finalException;
    }
}
