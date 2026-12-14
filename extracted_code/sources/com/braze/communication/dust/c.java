package com.braze.communication.dust;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class c extends Cj.c {

    /* renamed from: a, reason: collision with root package name */
    public i f24325a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f24326b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f24327c;

    /* renamed from: d, reason: collision with root package name */
    public int f24328d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar, Cj.c cVar) {
        super(cVar);
        this.f24327c = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f24326b = obj;
        this.f24328d |= LinearLayoutManager.INVALID_OFFSET;
        return this.f24327c.a(this);
    }
}
