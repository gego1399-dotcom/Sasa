package com.google.android.gms.common.internal;

import Fb.k;
import com.google.android.gms.common.internal.PendingResultUtil;

/* loaded from: classes3.dex */
public final class d implements PendingResultUtil.ResultConverter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fb.j f29091a;

    public d(Fb.j jVar) {
        this.f29091a = jVar;
    }

    @Override // com.google.android.gms.common.internal.PendingResultUtil.ResultConverter
    public final Object convert(k kVar) {
        Fb.j jVar = this.f29091a;
        jVar.f5106a = kVar;
        return jVar;
    }
}
