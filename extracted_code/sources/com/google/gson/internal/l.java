package com.google.gson.internal;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class l implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public m f33295a;

    /* renamed from: b, reason: collision with root package name */
    public m f33296b = null;

    /* renamed from: c, reason: collision with root package name */
    public int f33297c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedTreeMap f33298d;

    public l(LinkedTreeMap linkedTreeMap) {
        this.f33298d = linkedTreeMap;
        this.f33295a = linkedTreeMap.header.f33302d;
        this.f33297c = linkedTreeMap.modCount;
    }

    public final m a() {
        m mVar = this.f33295a;
        LinkedTreeMap linkedTreeMap = this.f33298d;
        if (mVar == linkedTreeMap.header) {
            throw new NoSuchElementException();
        }
        if (linkedTreeMap.modCount != this.f33297c) {
            throw new ConcurrentModificationException();
        }
        this.f33295a = mVar.f33302d;
        this.f33296b = mVar;
        return mVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f33295a != this.f33298d.header;
    }

    @Override // java.util.Iterator
    public Object next() {
        return a();
    }

    @Override // java.util.Iterator
    public final void remove() {
        m mVar = this.f33296b;
        if (mVar == null) {
            throw new IllegalStateException();
        }
        LinkedTreeMap linkedTreeMap = this.f33298d;
        linkedTreeMap.removeInternal(mVar, true);
        this.f33296b = null;
        this.f33297c = linkedTreeMap.modCount;
    }
}
