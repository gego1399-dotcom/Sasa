package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;

/* renamed from: com.google.android.recaptcha.internal.q4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2522q4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public ArrayList f32599j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f32600k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.auth.api.signin.internal.i f32601l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2522q4(com.google.android.gms.auth.api.signin.internal.i iVar, Cj.c cVar) {
        super(cVar);
        this.f32601l = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f32600k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f32601l.W(null, this);
    }
}
