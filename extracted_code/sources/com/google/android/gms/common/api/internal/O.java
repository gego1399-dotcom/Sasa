package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class O implements PendingResult.StatusListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f28848a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2032d f28849b;

    public O(C2032d c2032d, BasePendingResult basePendingResult) {
        this.f28848a = basePendingResult;
        Objects.requireNonNull(c2032d);
        this.f28849b = c2032d;
    }

    @Override // com.google.android.gms.common.api.PendingResult.StatusListener
    public final void onComplete(Status status) {
        this.f28849b.f28878a.remove(this.f28848a);
    }
}
