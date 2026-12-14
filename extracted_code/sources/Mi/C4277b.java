package mi;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mi.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4277b extends WeakReference {

    /* renamed from: a, reason: collision with root package name */
    public final int f51990a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4277b(Object instance) {
        this(instance, null);
        Intrinsics.d(instance, "instance");
    }

    public final boolean equals(Object obj) {
        T t9 = get();
        return t9 != 0 ? (obj instanceof C4277b) && ((C4277b) obj).get() == t9 : obj == this;
    }

    public final int hashCode() {
        return this.f51990a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4277b(Object instance, ReferenceQueue referenceQueue) {
        super(instance, referenceQueue);
        Intrinsics.d(instance, "instance");
        this.f51990a = System.identityHashCode(instance);
    }
}
