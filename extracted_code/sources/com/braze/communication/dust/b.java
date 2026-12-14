package com.braze.communication.dust;

import androidx.recyclerview.widget.LinearLayoutManager;
import dl.G;
import fl.y;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class b extends Cj.c {

    /* renamed from: a, reason: collision with root package name */
    public i f24316a;

    /* renamed from: b, reason: collision with root package name */
    public G f24317b;

    /* renamed from: c, reason: collision with root package name */
    public y f24318c;

    /* renamed from: d, reason: collision with root package name */
    public Function1 f24319d;

    /* renamed from: e, reason: collision with root package name */
    public Ref.ObjectRef f24320e;

    /* renamed from: f, reason: collision with root package name */
    public Ref.ObjectRef f24321f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f24322g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f24323h;

    /* renamed from: i, reason: collision with root package name */
    public int f24324i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i iVar, Cj.c cVar) {
        super(cVar);
        this.f24323h = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f24322g = obj;
        this.f24324i |= LinearLayoutManager.INVALID_OFFSET;
        return this.f24323h.a(null, null, null, this);
    }
}
