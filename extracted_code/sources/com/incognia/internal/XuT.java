package com.incognia.internal;

import dg.C2972c;
import dg.C2975f;
import dg.C2979j;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class XuT {

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f36760b;

    /* renamed from: W, reason: collision with root package name */
    public final LinkedHashMap f36759W = new LinkedHashMap();

    /* renamed from: f9, reason: collision with root package name */
    public final LinkedHashMap f36761f9 = new LinkedHashMap();

    public XuT(pl2 pl2Var) {
        this.f36760b = pl2Var;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public static final void W(y6C y6c, L46 l46) {
        y6c.f38660f9.invoke(l46);
    }

    public static void b(y6C y6c, L46 l46) {
        y6c.f38658W.b(new C2972c(11, y6c, l46));
    }

    public final void W(Class cls, y6C y6c) {
        this.f36760b.b(new C2979j(this, cls, y6c, 4));
    }

    public final void b(L46 l46) {
        this.f36760b.b(new C2972c(10, l46, this));
    }

    public static final void W(XuT xuT, Class cls, y6C y6c) {
        Set set = (Set) xuT.f36759W.get(cls);
        if (set != null) {
            set.remove(y6c);
        }
        if (set == null || !set.isEmpty()) {
            return;
        }
        xuT.f36759W.remove(cls);
    }

    public static final void b(L46 l46, boolean z5, XuT xuT) {
        Class<?> cls = l46.getClass();
        if (z5) {
            xuT.f36761f9.put(cls, l46);
        }
        Set set = (Set) xuT.f36759W.get(cls);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                b((y6C) it.next(), l46);
            }
        }
    }

    public final void b(Class cls, y6C y6c) {
        this.f36760b.b(new C2975f(this, cls, y6c, 2));
    }

    public static final void b(XuT xuT, Class cls, y6C y6c) {
        Set set = (Set) xuT.f36759W.get(cls);
        if (set == null) {
            set = new LinkedHashSet();
            xuT.f36759W.put(cls, set);
        }
        set.add(y6c);
        Object obj = xuT.f36761f9.get(cls);
        L46 l46 = obj instanceof L46 ? (L46) obj : null;
        if (l46 != null) {
            b(y6c, l46);
        }
    }
}
