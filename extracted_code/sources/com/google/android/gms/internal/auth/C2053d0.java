package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.auth.d0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2053d0 extends N implements RandomAccess, InterfaceC2055e0 {

    /* renamed from: b, reason: collision with root package name */
    public final List f29401b;

    static {
        new C2053d0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2053d0(int i10) {
        super(true);
        ArrayList arrayList = new ArrayList(i10);
        this.f29401b = arrayList;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2055e0
    public final List C() {
        return Collections.unmodifiableList(this.f29401b);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2055e0
    public final InterfaceC2055e0 a() {
        return this.f29371a ? new E0(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        f();
        this.f29401b.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.N, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        f();
        if (collection instanceof InterfaceC2055e0) {
            collection = ((InterfaceC2055e0) collection).C();
        }
        boolean addAll = this.f29401b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // com.google.android.gms.internal.auth.N, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        f();
        this.f29401b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.Z
    public final Z l(int i10) {
        List list = this.f29401b;
        if (i10 < list.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(list);
        return new C2053d0(arrayList);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final String get(int i10) {
        List list = this.f29401b;
        Object obj = list.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof T) {
            T t9 = (T) obj;
            String str = t9.r() == 0 ? "" : new String(t9.f29387b, 0, t9.r(), AbstractC2049b0.f29397a);
            byte[] bArr = t9.f29387b;
            int r5 = t9.r();
            K0.f29367a.getClass();
            if (J.a(0, r5, bArr)) {
                list.set(i10, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, AbstractC2049b0.f29397a);
        J j10 = K0.f29367a;
        int length = bArr2.length;
        j10.getClass();
        if (J.a(0, length, bArr2)) {
            list.set(i10, str2);
        }
        return str2;
    }

    @Override // com.google.android.gms.internal.auth.N, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        Object remove = this.f29401b.remove(i10);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof T)) {
            return new String((byte[]) remove, AbstractC2049b0.f29397a);
        }
        T t9 = (T) remove;
        return t9.r() == 0 ? "" : new String(t9.f29387b, 0, t9.r(), AbstractC2049b0.f29397a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        f();
        Object obj2 = this.f29401b.set(i10, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof T)) {
            return new String((byte[]) obj2, AbstractC2049b0.f29397a);
        }
        T t9 = (T) obj2;
        return t9.r() == 0 ? "" : new String(t9.f29387b, 0, t9.r(), AbstractC2049b0.f29397a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29401b.size();
    }

    public C2053d0(ArrayList arrayList) {
        super(true);
        this.f29401b = arrayList;
    }

    public C2053d0() {
        super(false);
        this.f29401b = Collections.EMPTY_LIST;
    }

    @Override // com.google.android.gms.internal.auth.N, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f29401b.size(), collection);
    }
}
