package io.sentry.android.core;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1349x;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class F implements DefaultLifecycleObserver {

    /* renamed from: a, reason: collision with root package name */
    public final E f48149a = new E(this);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f48150b;

    public F(G g8) {
        this.f48150b = g8;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(InterfaceC1349x interfaceC1349x) {
        this.f48150b.f48167d = Boolean.FALSE;
        Iterator it = this.f48149a.iterator();
        while (it.hasNext()) {
            ((D) it.next()).e();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(InterfaceC1349x interfaceC1349x) {
        this.f48150b.f48167d = Boolean.TRUE;
        Iterator it = this.f48149a.iterator();
        while (it.hasNext()) {
            ((D) it.next()).f();
        }
    }
}
