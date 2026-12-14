package hd;

import java.io.Serializable;

/* loaded from: classes3.dex */
public final class H implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f46224a;

    public H(Object[] objArr) {
        this.f46224a = objArr;
    }

    public Object readResolve() {
        return J.E(this.f46224a);
    }
}
