package com.braze.managers;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f24634a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f24635b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f24636c;

    public d(String placementId, WeakReference view, boolean z5) {
        Intrinsics.d(placementId, "placementId");
        Intrinsics.d(view, "view");
        this.f24634a = placementId;
        this.f24635b = view;
        this.f24636c = z5;
    }

    public final String a() {
        return this.f24634a;
    }
}
