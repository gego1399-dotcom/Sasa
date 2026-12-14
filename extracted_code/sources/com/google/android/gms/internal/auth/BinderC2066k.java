package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;

/* renamed from: com.google.android.gms.internal.auth.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC2066k extends AbstractBinderC2052d {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2068l f29413b;

    public BinderC2066k(C2068l c2068l) {
        this.f29413b = c2068l;
    }

    @Override // com.google.android.gms.internal.auth.AbstractBinderC2052d, com.google.android.gms.internal.auth.InterfaceC2056f
    public final void Y(String str) {
        C2068l c2068l = this.f29413b;
        if (str != null) {
            c2068l.setResult((C2068l) new C2074o(str));
        } else {
            c2068l.setResult((C2068l) new C2074o(new Status(3006, null, null, null)));
        }
    }
}
