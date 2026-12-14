package io.sentry.android.replay;

import Rd.A0;
import android.view.View;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;

/* loaded from: classes4.dex */
public final class s extends CopyOnWriteArrayList {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RootViewsSpy f48862a;

    public s(RootViewsSpy rootViewsSpy) {
        this.f48862a = rootViewsSpy;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        h hVar = (h) obj;
        RootViewsSpy rootViewsSpy = this.f48862a;
        AutoClosableReentrantLock autoClosableReentrantLock = rootViewsSpy.f48749b;
        autoClosableReentrantLock.a();
        try {
            Iterator it = rootViewsSpy.f48751d.iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                if (hVar != null) {
                    hVar.a(view, true);
                }
            }
            Unit unit = Unit.INSTANCE;
            A0.n(autoClosableReentrantLock, null);
            return super.add(hVar);
        } finally {
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof h) {
            return super.contains((h) obj);
        }
        return false;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof h) {
            return super.indexOf((h) obj);
        }
        return -1;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof h) {
            return super.lastIndexOf((h) obj);
        }
        return -1;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof h) {
            return super.remove((h) obj);
        }
        return false;
    }
}
