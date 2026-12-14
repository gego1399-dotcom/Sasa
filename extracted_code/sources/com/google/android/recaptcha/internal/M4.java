package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import nl.C4452c;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class M4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C4452c f31847j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f31848k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C5066c f31849l;
    public int m;
    public String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M4(C5066c c5066c, Cj.c cVar) {
        super(cVar);
        this.f31849l = c5066c;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f31848k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f31849l.I(null, this);
    }
}
