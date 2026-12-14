package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Iterator;

/* renamed from: com.google.android.recaptcha.internal.p4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2513p4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Iterator f32587j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f32588k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.auth.api.signin.internal.i f32589l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2513p4(com.google.android.gms.auth.api.signin.internal.i iVar, Cj.c cVar) {
        super(cVar);
        this.f32589l = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f32588k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return com.google.android.gms.auth.api.signin.internal.i.V(this.f32589l, null, this);
    }
}
