package io.sentry.android.replay;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class r extends ArrayList {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RootViewsSpy f48861a;

    public r(RootViewsSpy rootViewsSpy) {
        this.f48861a = rootViewsSpy;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        View element = (View) obj;
        Intrinsics.d(element, "element");
        Iterator it = this.f48861a.f48750c.iterator();
        while (it.hasNext()) {
            ((h) it.next()).a(element, true);
        }
        return super.add(element);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        Iterator it = this.f48861a.f48750c.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            Iterator it2 = elements.iterator();
            while (it2.hasNext()) {
                hVar.a((View) it2.next(), true);
            }
        }
        return super.addAll(elements);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof View) {
            return super.contains((View) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof View) {
            return super.indexOf((View) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof View) {
            return super.lastIndexOf((View) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof View) {
            return super.remove((View) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        Object remove = super.remove(i10);
        Intrinsics.c(remove, "removeAt(...)");
        View view = (View) remove;
        Iterator it = this.f48861a.f48750c.iterator();
        while (it.hasNext()) {
            ((h) it.next()).a(view, false);
        }
        return view;
    }
}
