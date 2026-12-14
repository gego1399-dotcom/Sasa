package p0;

import h0.R0;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import m0.C4181b;
import m0.C4184e;
import m0.C4186g;
import m0.C4189j;
import o0.C4462a;
import o0.C4463b;

/* loaded from: classes3.dex */
public final class e extends kotlin.collections.i {

    /* renamed from: a, reason: collision with root package name */
    public C4463b f53785a = new C4463b();

    /* renamed from: b, reason: collision with root package name */
    public C4189j f53786b;

    /* renamed from: c, reason: collision with root package name */
    public Object f53787c;

    /* renamed from: d, reason: collision with root package name */
    public int f53788d;

    /* renamed from: e, reason: collision with root package name */
    public int f53789e;

    /* renamed from: f, reason: collision with root package name */
    public f f53790f;

    public e(f fVar) {
        this.f53786b = fVar.f51570a;
        this.f53789e = fVar.f51571b;
        this.f53790f = fVar;
    }

    @Override // kotlin.collections.i
    public final Set a() {
        return new C4184e(0, this);
    }

    @Override // kotlin.collections.i
    public final Set b() {
        return new C4184e(1, this);
    }

    @Override // kotlin.collections.i
    public final int c() {
        return this.f53789e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f53786b = C4189j.f51585e;
        i(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof androidx.compose.runtime.e) {
            return f((androidx.compose.runtime.e) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof R0) {
            return super.containsValue((R0) obj);
        }
        return false;
    }

    @Override // kotlin.collections.i
    public final Collection d() {
        return new C4186g(0, this);
    }

    public final f e() {
        C4189j c4189j = this.f53786b;
        f fVar = this.f53790f;
        if (c4189j != fVar.f51570a) {
            this.f53785a = new C4463b();
            fVar = new f(this.f53786b, c());
        }
        this.f53790f = fVar;
        return fVar;
    }

    public final boolean f(Object obj) {
        return this.f53786b.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final Object g(Object obj) {
        return this.f53786b.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof androidx.compose.runtime.e) {
            return (R0) g((androidx.compose.runtime.e) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof androidx.compose.runtime.e) ? obj2 : (R0) super.getOrDefault((androidx.compose.runtime.e) obj, (R0) obj2);
    }

    public final Object h(Object obj) {
        this.f53787c = null;
        C4189j n = this.f53786b.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (n == null) {
            n = C4189j.f51585e;
        }
        this.f53786b = n;
        return this.f53787c;
    }

    public final void i(int i10) {
        this.f53789e = i10;
        this.f53788d++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f53787c = null;
        this.f53786b = this.f53786b.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f53787c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [m0.b] */
    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        f fVar = null;
        f fVar2 = map instanceof C4181b ? (C4181b) map : null;
        if (fVar2 == null) {
            e eVar = map instanceof e ? (e) map : null;
            if (eVar != null) {
                fVar = eVar.e();
            }
        } else {
            fVar = fVar2;
        }
        if (fVar == null) {
            super.putAll(map);
            return;
        }
        C4462a c4462a = new C4462a();
        c4462a.f53317a = 0;
        int i10 = this.f53789e;
        C4189j c4189j = this.f53786b;
        C4189j c4189j2 = fVar.f51570a;
        Intrinsics.b(c4189j2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f53786b = c4189j.m(c4189j2, 0, c4462a, this);
        int i11 = (fVar.f51571b + i10) - c4462a.f53317a;
        if (i10 != i11) {
            i(i11);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int c2 = c();
        C4189j o3 = this.f53786b.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (o3 == null) {
            o3 = C4189j.f51585e;
        }
        this.f53786b = o3;
        return c2 != c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof androidx.compose.runtime.e) {
            return (R0) h((androidx.compose.runtime.e) obj);
        }
        return null;
    }
}
