package kotlin.jvm.internal;

import Rj.InterfaceC0847c;
import Rj.InterfaceC0851g;

/* loaded from: classes.dex */
public abstract class h extends AbstractC4081c implements g, InterfaceC0851g {
    private final int arity;

    public h(int i10) {
        this(i10, 0, null, AbstractC4081c.NO_RECEIVER, null, null);
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public InterfaceC0847c computeReflected() {
        return w.f50902a.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return getName().equals(hVar.getName()) && getSignature().equals(hVar.getSignature()) && Intrinsics.areEqual(getBoundReceiver(), hVar.getBoundReceiver()) && Intrinsics.areEqual(getOwner(), hVar.getOwner());
        }
        if (obj instanceof InterfaceC0851g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.g
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // Rj.InterfaceC0851g
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // Rj.InterfaceC0851g
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // Rj.InterfaceC0851g
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // Rj.InterfaceC0851g
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // Rj.InterfaceC0847c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC0847c compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public h(int i10, Object obj) {
        this(i10, 0, null, obj, null, null);
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public InterfaceC0851g getReflected() {
        InterfaceC0847c compute = compute();
        if (compute != this) {
            return (InterfaceC0851g) compute;
        }
        throw new Jj.a();
    }

    public h(int i10, int i11, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.arity = i10;
    }
}
