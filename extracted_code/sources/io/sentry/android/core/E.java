package io.sentry.android.core;

import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class E extends CopyOnWriteArrayList {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F f48142a;

    public E(F f6) {
        this.f48142a = f6;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        D d7 = (D) obj;
        boolean add = super.add(d7);
        if (Boolean.FALSE.equals(this.f48142a.f48150b.f48167d)) {
            d7.e();
            return add;
        }
        if (Boolean.TRUE.equals(this.f48142a.f48150b.f48167d)) {
            d7.f();
        }
        return add;
    }
}
