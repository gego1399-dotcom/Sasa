package com.shakebugs.shake.internal;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class va {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f41287a = new ArrayList();

    public final void a(View... views) {
        Intrinsics.d(views, "views");
        for (View view : views) {
            if (!a(view)) {
                this.f41287a.add(new WeakReference(view));
            }
        }
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f41287a.iterator();
        while (it.hasNext()) {
            View view = (View) ((WeakReference) it.next()).get();
            if (view != null) {
                arrayList.add(view);
            }
        }
        return arrayList;
    }

    public final boolean a(View view) {
        Intrinsics.d(view, "view");
        Iterator it = this.f41287a.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == view) {
                return true;
            }
        }
        return false;
    }

    public final void b(View... views) {
        Intrinsics.d(views, "views");
        for (View view : views) {
            ListIterator listIterator = this.f41287a.listIterator();
            Intrinsics.c(listIterator, "this.views.listIterator()");
            while (listIterator.hasNext()) {
                if (((WeakReference) listIterator.next()).get() == view) {
                    listIterator.remove();
                }
            }
        }
    }

    public final void a() {
        this.f41287a.clear();
    }
}
