package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Map;

/* loaded from: classes3.dex */
public final class E4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Map f31636j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f31637k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ G4 f31638l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4(G4 g42, Cj.c cVar) {
        super(cVar);
        this.f31638l = g42;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f31637k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f31638l.b(null, null, null, null, this);
    }
}
