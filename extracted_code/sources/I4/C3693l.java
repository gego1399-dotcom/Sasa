package i4;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: i4.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3693l extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public int f46895j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f46896k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3697p f46897l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3693l(C3697p c3697p, Cj.c cVar) {
        super(cVar);
        this.f46897l = c3697p;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f46896k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f46897l.e(null, null, this);
    }
}
