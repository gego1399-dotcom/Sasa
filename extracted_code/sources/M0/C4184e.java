package m0;

import G0.H;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: m0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4184e extends kotlin.collections.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51579a;

    /* renamed from: b, reason: collision with root package name */
    public final p0.e f51580b;

    public /* synthetic */ C4184e(int i10, p0.e eVar) {
        this.f51579a = i10;
        this.f51580b = eVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f51579a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f51579a) {
            case 0:
                this.f51580b.clear();
                break;
            default:
                this.f51580b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f51579a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!((entry instanceof Object ? entry : null) instanceof Map.Entry)) {
                    return false;
                }
                Object key = entry.getKey();
                p0.e eVar = this.f51580b;
                Object obj2 = eVar.get(key);
                return obj2 != null ? Intrinsics.areEqual(obj2, entry.getValue()) : entry.getValue() == null && eVar.containsKey(entry.getKey());
            default:
                return this.f51580b.containsKey(obj);
        }
    }

    @Override // kotlin.collections.j
    public final int f() {
        switch (this.f51579a) {
        }
        return this.f51580b.c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f51579a) {
            case 0:
                return new H(this.f51580b);
            default:
                AbstractC4190k[] abstractC4190kArr = new AbstractC4190k[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    abstractC4190kArr[i10] = new C4191l(1);
                }
                return new C4185f(this.f51580b, abstractC4190kArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f51579a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry instanceof Object ? entry : null) instanceof Map.Entry) {
                    return this.f51580b.remove(entry.getKey(), entry.getValue());
                }
                return false;
            default:
                p0.e eVar = this.f51580b;
                if (!eVar.containsKey(obj)) {
                    return false;
                }
                eVar.remove(obj);
                return true;
        }
    }
}
