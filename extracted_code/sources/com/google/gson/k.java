package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class k extends l implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f33341a = new ArrayList();

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof k) && ((k) obj).f33341a.equals(this.f33341a);
        }
        return true;
    }

    public final void f(l lVar) {
        this.f33341a.add(lVar);
    }

    public final int hashCode() {
        return this.f33341a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f33341a.iterator();
    }
}
