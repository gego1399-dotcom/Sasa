package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class Y extends AbstractC2649d implements Z, RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f33437b;

    static {
        new Y(10).f33442a = false;
    }

    public Y(int i10) {
        this(new ArrayList(i10));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        f();
        this.f33437b.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f33437b.size(), collection);
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        f();
        this.f33437b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Z
    public final List e() {
        return Collections.unmodifiableList(this.f33437b);
    }

    @Override // com.google.protobuf.Z
    public final Z g() {
        return this.f33442a ? new H0(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        ArrayList arrayList = this.f33437b;
        Object obj = arrayList.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC2663k) {
            AbstractC2663k abstractC2663k = (AbstractC2663k) obj;
            String B10 = abstractC2663k.B();
            if (abstractC2663k.w()) {
                arrayList.set(i10, B10);
            }
            return B10;
        }
        byte[] bArr = (byte[]) obj;
        String str = new String(bArr, V.f33406a);
        if (Q0.f33405a.Z(0, bArr.length, bArr) == 0) {
            arrayList.set(i10, str);
        }
        return str;
    }

    @Override // com.google.protobuf.U
    public final U i(int i10) {
        ArrayList arrayList = this.f33437b;
        if (i10 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i10);
        arrayList2.addAll(arrayList);
        return new Y(arrayList2);
    }

    @Override // com.google.protobuf.Z
    public final Object j(int i10) {
        return this.f33437b.get(i10);
    }

    @Override // com.google.protobuf.Z
    public final void p(AbstractC2663k abstractC2663k) {
        f();
        this.f33437b.add(abstractC2663k);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        Object remove = this.f33437b.remove(i10);
        ((AbstractList) this).modCount++;
        return remove instanceof String ? (String) remove : remove instanceof AbstractC2663k ? ((AbstractC2663k) remove).B() : new String((byte[]) remove, V.f33406a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        f();
        Object obj2 = this.f33437b.set(i10, (String) obj);
        return obj2 instanceof String ? (String) obj2 : obj2 instanceof AbstractC2663k ? ((AbstractC2663k) obj2).B() : new String((byte[]) obj2, V.f33406a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33437b.size();
    }

    public Y(ArrayList arrayList) {
        this.f33437b = arrayList;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        f();
        if (collection instanceof Z) {
            collection = ((Z) collection).e();
        }
        boolean addAll = this.f33437b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }
}
