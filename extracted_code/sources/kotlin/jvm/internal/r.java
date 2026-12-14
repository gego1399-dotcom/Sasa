package kotlin.jvm.internal;

import Rj.InterfaceC0847c;

/* loaded from: classes.dex */
public abstract class r extends AbstractC4081c implements Rj.x {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f50897a;

    public r(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.f50897a = (i10 & 2) == 2;
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0847c compute() {
        return this.f50897a ? this : super.compute();
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Rj.x getReflected() {
        if (this.f50897a) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        InterfaceC0847c compute = compute();
        if (compute != this) {
            return (Rj.x) compute;
        }
        throw new Jj.a();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            return getOwner().equals(rVar.getOwner()) && getName().equals(rVar.getName()) && getSignature().equals(rVar.getSignature()) && Intrinsics.areEqual(getBoundReceiver(), rVar.getBoundReceiver());
        }
        if (obj instanceof Rj.x) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        InterfaceC0847c compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
