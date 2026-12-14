package hd;

import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final class U implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Comparator f46245a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f46246b;

    public U(Comparator comparator, Object[] objArr) {
        this.f46245a = comparator;
        this.f46246b = objArr;
    }

    public Object readResolve() {
        T t9 = new T(this.f46245a);
        t9.c(this.f46246b);
        return t9.i();
    }
}
