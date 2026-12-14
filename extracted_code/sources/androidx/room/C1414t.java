package androidx.room;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: androidx.room.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1414t extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f22511j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1415u f22512k;

    /* renamed from: l, reason: collision with root package name */
    public int f22513l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1414t(C1415u c1415u, Cj.c cVar) {
        super(cVar);
        this.f22512k = c1415u;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22511j = obj;
        this.f22513l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f22512k.a(null, this);
    }
}
