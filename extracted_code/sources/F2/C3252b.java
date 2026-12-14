package f2;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: f2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3252b extends AbstractC3257g {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f44407a;

    /* renamed from: b, reason: collision with root package name */
    public final Zg.a f44408b;

    public C3252b(LinkedHashMap linkedHashMap, boolean z5) {
        this.f44407a = linkedHashMap;
        this.f44408b = new Zg.a(z5);
    }

    @Override // f2.AbstractC3257g
    public final Map a() {
        int collectionSizeOrDefault;
        Pair pair;
        Set<Map.Entry> entrySet = this.f44407a.entrySet();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(entrySet, 10);
        int l10 = z.l(collectionSizeOrDefault);
        if (l10 < 16) {
            l10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.c(copyOf, "copyOf(this, size)");
                pair = new Pair(key, copyOf);
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.c(unmodifiableMap, "unmodifiableMap(map)");
        return unmodifiableMap;
    }

    @Override // f2.AbstractC3257g
    public final Object b(C3255e key) {
        Intrinsics.d(key, "key");
        Object obj = this.f44407a.get(key);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.c(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    public final void d() {
        if (((AtomicBoolean) this.f44408b.f19319b).get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void e(C3255e key) {
        Intrinsics.d(key, "key");
        d();
        this.f44407a.remove(key);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x002a->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof f2.C3252b
            r1 = 0
            if (r0 != 0) goto L6
            goto L60
        L6:
            f2.b r7 = (f2.C3252b) r7
            java.util.LinkedHashMap r7 = r7.f44407a
            java.util.LinkedHashMap r0 = r6.f44407a
            r2 = 1
            if (r7 != r0) goto L10
            goto L61
        L10:
            int r3 = r7.size()
            int r4 = r0.size()
            if (r3 == r4) goto L1b
            goto L60
        L1b:
            boolean r3 = r7.isEmpty()
            if (r3 == 0) goto L22
            goto L61
        L22:
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L2a:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L61
            java.lang.Object r3 = r7.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.Object r4 = r0.get(r4)
            if (r4 == 0) goto L5d
            java.lang.Object r3 = r3.getValue()
            boolean r5 = r3 instanceof byte[]
            if (r5 == 0) goto L58
            boolean r5 = r4 instanceof byte[]
            if (r5 == 0) goto L5d
            byte[] r3 = (byte[]) r3
            byte[] r4 = (byte[]) r4
            boolean r3 = java.util.Arrays.equals(r3, r4)
            if (r3 == 0) goto L5d
            r3 = r2
            goto L5e
        L58:
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            goto L5e
        L5d:
            r3 = r1
        L5e:
            if (r3 != 0) goto L2a
        L60:
            return r1
        L61:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.C3252b.equals(java.lang.Object):boolean");
    }

    public final void f(C3255e key, Object obj) {
        Intrinsics.d(key, "key");
        g(key, obj);
    }

    public final void g(C3255e key, Object obj) {
        Intrinsics.d(key, "key");
        d();
        if (obj == null) {
            e(key);
            return;
        }
        boolean z5 = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.f44407a;
        if (z5) {
            Set unmodifiableSet = Collections.unmodifiableSet(CollectionsKt.K0((Set) obj));
            Intrinsics.c(unmodifiableSet, "unmodifiableSet(set.toSet())");
            linkedHashMap.put(key, unmodifiableSet);
        } else {
            if (!(obj instanceof byte[])) {
                linkedHashMap.put(key, obj);
                return;
            }
            byte[] bArr = (byte[]) obj;
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            Intrinsics.c(copyOf, "copyOf(this, size)");
            linkedHashMap.put(key, copyOf);
        }
    }

    public final int hashCode() {
        Iterator it = this.f44407a.entrySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i10 += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i10;
    }

    public final String toString() {
        return CollectionsKt.T(this.f44407a.entrySet(), ",\n", "{\n", "\n}", C3251a.f44406c, 24);
    }

    public /* synthetic */ C3252b(boolean z5) {
        this(new LinkedHashMap(), z5);
    }
}
