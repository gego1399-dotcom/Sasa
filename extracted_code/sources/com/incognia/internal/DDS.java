package com.incognia.internal;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class DDS {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReference f35308b = new AtomicReference(f0.f37187b);

    /* renamed from: W, reason: collision with root package name */
    public static final CopyOnWriteArraySet f35307W = new CopyOnWriteArraySet();

    public static void b(ow owVar) {
        f35308b.set(owVar);
        Iterator it = f35307W.iterator();
        while (it.hasNext()) {
            ((fX) it.next()).b(owVar);
        }
    }
}
