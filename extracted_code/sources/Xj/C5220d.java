package xj;

import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xj.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5220d implements Map.Entry, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final C5222f f57665a;

    /* renamed from: b, reason: collision with root package name */
    public final int f57666b;

    /* renamed from: c, reason: collision with root package name */
    public final int f57667c;

    public C5220d(C5222f map, int i10) {
        Intrinsics.d(map, "map");
        this.f57665a = map;
        this.f57666b = i10;
        this.f57667c = map.f57675h;
    }

    public final void a() {
        if (this.f57665a.f57675h != this.f57667c) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Intrinsics.areEqual(entry.getKey(), getKey()) && Intrinsics.areEqual(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.f57665a.f57668a[this.f57666b];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.f57665a.f57669b;
        Intrinsics.checkNotNull(objArr);
        return objArr[this.f57666b];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int hashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return hashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        C5222f c5222f = this.f57665a;
        c5222f.c();
        Object[] objArr = c5222f.f57669b;
        if (objArr == null) {
            int length = c5222f.f57668a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            c5222f.f57669b = objArr;
        }
        int i10 = this.f57666b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getKey());
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}
