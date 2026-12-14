package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class H extends AbstractC2607b implements I, RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f32883b;

    static {
        new H(10).f32914a = false;
    }

    public H(int i10) {
        this(new ArrayList(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final void A0(C2613h c2613h) {
        f();
        this.f32883b.add(c2613h);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        f();
        this.f32883b.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2607b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f32883b.size(), collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2607b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        f();
        this.f32883b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final List e() {
        return Collections.unmodifiableList(this.f32883b);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final I g() {
        return this.f32914a ? new k0(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        String str;
        ArrayList arrayList = this.f32883b;
        Object obj = arrayList.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof AbstractC2615j)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, E.f32870b);
            if (t0.f32975a.n0(0, bArr.length, bArr)) {
                arrayList.set(i10, str2);
            }
            return str2;
        }
        AbstractC2615j abstractC2615j = (AbstractC2615j) obj;
        Charset charset = E.f32870b;
        if (abstractC2615j.size() == 0) {
            str = "";
        } else {
            C2613h c2613h = (C2613h) abstractC2615j;
            str = new String(c2613h.f32933d, c2613h.x(), c2613h.size(), charset);
        }
        C2613h c2613h2 = (C2613h) abstractC2615j;
        int x10 = c2613h2.x();
        byte[] bArr2 = c2613h2.f32933d;
        if (t0.f32975a.n0(x10, c2613h2.size() + x10, bArr2)) {
            arrayList.set(i10, str);
        }
        return str;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.D
    public final D i(int i10) {
        ArrayList arrayList = this.f32883b;
        if (i10 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i10);
        arrayList2.addAll(arrayList);
        return new H(arrayList2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final Object j(int i10) {
        return this.f32883b.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2607b, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        Object remove = this.f32883b.remove(i10);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof AbstractC2615j)) {
            return new String((byte[]) remove, E.f32870b);
        }
        AbstractC2615j abstractC2615j = (AbstractC2615j) remove;
        Charset charset = E.f32870b;
        if (abstractC2615j.size() == 0) {
            return "";
        }
        C2613h c2613h = (C2613h) abstractC2615j;
        return new String(c2613h.f32933d, c2613h.x(), c2613h.size(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        f();
        Object obj2 = this.f32883b.set(i10, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof AbstractC2615j)) {
            return new String((byte[]) obj2, E.f32870b);
        }
        AbstractC2615j abstractC2615j = (AbstractC2615j) obj2;
        Charset charset = E.f32870b;
        if (abstractC2615j.size() == 0) {
            return "";
        }
        C2613h c2613h = (C2613h) abstractC2615j;
        return new String(c2613h.f32933d, c2613h.x(), c2613h.size(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32883b.size();
    }

    public H(ArrayList arrayList) {
        this.f32883b = arrayList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2607b, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        f();
        if (collection instanceof I) {
            collection = ((I) collection).e();
        }
        boolean addAll = this.f32883b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }
}
