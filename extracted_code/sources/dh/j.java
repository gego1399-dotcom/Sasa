package dh;

import Rh.J;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class j extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public g f42641j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f42642k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ J f42643l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(J j10, Cj.c cVar) {
        super(cVar);
        this.f42643l = j10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f42642k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f42643l.j0(null, this);
    }
}
