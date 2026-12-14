package com.google.android.gms.common.api.internal;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.common.api.internal.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2031c extends LifecycleCallback {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f28877a;

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStop() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = this.f28877a;
            this.f28877a = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
