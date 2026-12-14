package com.google.android.gms.common.api;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.internal.ClientSettings;
import java.util.ArrayList;
import java.util.HashSet;
import pc.C4579a;
import pc.b;
import pc.d;
import y.C5263f;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f28748a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final String f28749b;

    /* renamed from: c, reason: collision with root package name */
    public final String f28750c;

    /* renamed from: d, reason: collision with root package name */
    public final C5263f f28751d;

    /* renamed from: e, reason: collision with root package name */
    public final C5263f f28752e;

    public a(Context context) {
        new HashSet();
        this.f28751d = new C5263f(0);
        this.f28752e = new C5263f(0);
        GoogleApiAvailability.getInstance();
        b bVar = d.f53955a;
        new ArrayList();
        new ArrayList();
        context.getMainLooper();
        this.f28749b = context.getPackageName();
        this.f28750c = context.getClass().getName();
    }

    public final ClientSettings a() {
        Api api = d.f53956b;
        C5263f c5263f = this.f28752e;
        return new ClientSettings(null, this.f28748a, this.f28751d, 0, null, this.f28749b, this.f28750c, c5263f.containsKey(api) ? (C4579a) c5263f.get(api) : C4579a.f53954a, 0);
    }
}
