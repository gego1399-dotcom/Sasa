package dh;

import Rh.J;
import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: dh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2995a extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public String f42613j;

    /* renamed from: k, reason: collision with root package name */
    public String f42614k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f42615l;
    public final /* synthetic */ J m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2995a(J j10, Cj.c cVar) {
        super(cVar);
        this.m = j10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f42615l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.f0(this);
    }
}
