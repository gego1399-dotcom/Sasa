package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* renamed from: com.google.android.gms.internal.measurement.v5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2329v5 {

    /* renamed from: a, reason: collision with root package name */
    public final y.U f30470a;

    public C2329v5(y.U u) {
        this.f30470a = u;
    }

    public final String a(Uri uri, String str) {
        y.U u = uri != null ? (y.U) this.f30470a.get(uri.toString()) : null;
        if (u == null) {
            return null;
        }
        return (String) u.get(str);
    }
}
