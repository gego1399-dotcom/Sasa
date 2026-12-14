package com.google.android.gms.internal.identity;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.RemoteCall;
import tc.C4874j;

/* renamed from: com.google.android.gms.internal.location.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2103i implements RemoteCall, x {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC2102h f29515a;

    /* renamed from: b, reason: collision with root package name */
    public ListenerHolder f29516b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f29517c = true;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2104j f29518d;

    public C2103i(C2104j c2104j, ListenerHolder listenerHolder, InterfaceC2102h interfaceC2102h) {
        this.f29518d = c2104j;
        this.f29516b = listenerHolder;
        this.f29515a = interfaceC2102h;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final /* bridge */ /* synthetic */ void accept(Object obj, Object obj2) {
        ListenerHolder.ListenerKey listenerKey;
        boolean z5;
        F f6 = (F) obj;
        C4874j c4874j = (C4874j) obj2;
        synchronized (this) {
            listenerKey = this.f29516b.getListenerKey();
            z5 = this.f29517c;
            this.f29516b.clear();
        }
        if (listenerKey == null) {
            c4874j.b(Boolean.FALSE);
        } else {
            this.f29515a.b(f6, listenerKey, z5, c4874j);
        }
    }

    @Override // com.google.android.gms.internal.identity.x
    public final synchronized ListenerHolder b() {
        return this.f29516b;
    }

    @Override // com.google.android.gms.internal.identity.x
    public final void c() {
        ListenerHolder.ListenerKey<?> listenerKey;
        synchronized (this) {
            this.f29517c = false;
            listenerKey = this.f29516b.getListenerKey();
        }
        if (listenerKey != null) {
            this.f29518d.doUnregisterEventListener(listenerKey, 2441);
        }
    }

    @Override // com.google.android.gms.internal.identity.x
    public final synchronized void e(ListenerHolder listenerHolder) {
        ListenerHolder listenerHolder2 = this.f29516b;
        if (listenerHolder2 != listenerHolder) {
            listenerHolder2.clear();
            this.f29516b = listenerHolder;
        }
    }
}
