package com.google.android.recaptcha.internal;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: com.google.android.recaptcha.internal.a5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2379a5 extends AbstractSet {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32172a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2415e5 f32173b;

    public /* synthetic */ C2379a5(C2415e5 c2415e5, int i10) {
        this.f32172a = i10;
        this.f32173b = c2415e5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f32172a) {
            case 0:
                this.f32173b.clear();
                break;
            default:
                this.f32173b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f32172a) {
            case 0:
                C2415e5 c2415e5 = this.f32173b;
                Map d7 = c2415e5.d();
                if (d7 != null) {
                    return d7.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int h6 = c2415e5.h(entry.getKey());
                    if (h6 != -1 && Objects.equals(c2415e5.b()[h6], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f32173b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f32172a) {
            case 0:
                C2415e5 c2415e5 = this.f32173b;
                Map d7 = c2415e5.d();
                return d7 != null ? d7.entrySet().iterator() : new Z4(c2415e5, 1);
            default:
                C2415e5 c2415e52 = this.f32173b;
                Map d8 = c2415e52.d();
                return d8 != null ? d8.keySet().iterator() : new Z4(c2415e52, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f32172a) {
            case 0:
                C2415e5 c2415e5 = this.f32173b;
                Map d7 = c2415e5.d();
                if (d7 != null) {
                    return d7.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c2415e5.c()) {
                        int f6 = c2415e5.f();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c2415e5.f32285a;
                        Objects.requireNonNull(obj2);
                        int z5 = AbstractC2550t6.z(key, value, f6, obj2, c2415e5.j(), c2415e5.a(), c2415e5.b());
                        if (z5 != -1) {
                            c2415e5.e(z5, f6);
                            c2415e5.f32290f--;
                            c2415e5.f32289e += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                C2415e5 c2415e52 = this.f32173b;
                Map d8 = c2415e52.d();
                return d8 != null ? d8.keySet().remove(obj) : c2415e52.i(obj) != C2415e5.f32284j;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f32172a) {
        }
        return this.f32173b.size();
    }
}
