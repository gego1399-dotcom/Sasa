package hd;

import java.io.Serializable;

/* loaded from: classes3.dex */
public final class D extends AbstractC3581m implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Object f46218a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f46219b;

    public D(Object obj, Object obj2) {
        this.f46218a = obj;
        this.f46219b = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f46218a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f46219b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
