package hd;

import java.io.Serializable;

/* loaded from: classes3.dex */
public final class Q implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f46241a;

    public Q(Object[] objArr) {
        this.f46241a = objArr;
    }

    public Object readResolve() {
        return S.B(this.f46241a);
    }
}
