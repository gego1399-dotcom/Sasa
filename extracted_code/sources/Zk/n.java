package Zk;

import G0.H;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.G;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class n extends AbstractSet {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f19411c = 0;

    /* renamed from: a, reason: collision with root package name */
    public Object f19412a;

    /* renamed from: b, reason: collision with root package name */
    public int f19413b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.AbstractCollection, java.util.LinkedHashSet] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Object[] objArr;
        int i10 = this.f19413b;
        if (i10 == 0) {
            this.f19412a = obj;
        } else if (i10 == 1) {
            if (Intrinsics.areEqual(this.f19412a, obj)) {
                return false;
            }
            this.f19412a = new Object[]{this.f19412a, obj};
        } else if (i10 < 5) {
            Object obj2 = this.f19412a;
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr2 = (Object[]) obj2;
            if (ArraysKt.s(objArr2, obj)) {
                return false;
            }
            int i11 = this.f19413b;
            if (i11 == 4) {
                ?? m = G.m(Arrays.copyOf(objArr2, objArr2.length));
                m.add(obj);
                objArr = m;
            } else {
                Object[] copyOf = Arrays.copyOf(objArr2, i11 + 1);
                Intrinsics.c(copyOf, "copyOf(this, newSize)");
                copyOf[copyOf.length - 1] = obj;
                objArr = copyOf;
            }
            this.f19412a = objArr;
        } else {
            Object obj3 = this.f19412a;
            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!A.d(obj3).add(obj)) {
                return false;
            }
        }
        this.f19413b++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19412a = null;
        this.f19413b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i10 = this.f19413b;
        if (i10 == 0) {
            return false;
        }
        if (i10 == 1) {
            return Intrinsics.areEqual(this.f19412a, obj);
        }
        if (i10 < 5) {
            Object obj2 = this.f19412a;
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return ArraysKt.s((Object[]) obj2, obj);
        }
        Object obj3 = this.f19412a;
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i10 = this.f19413b;
        if (i10 == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (i10 == 1) {
            return new m(0, this.f19412a);
        }
        if (i10 < 5) {
            Object obj = this.f19412a;
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new H((Object[]) obj);
        }
        Object obj2 = this.f19412a;
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return A.d(obj2).iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19413b;
    }
}
