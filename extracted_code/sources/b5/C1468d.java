package b5;

import androidx.recyclerview.widget.LinearLayoutManager;
import nl.InterfaceC4454e;

/* renamed from: b5.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1468d extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f22825j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC4454e f22826k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f22827l;
    public final /* synthetic */ C1469e m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1468d(C1469e c1469e, Cj.c cVar) {
        super(cVar);
        this.m = c1469e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22827l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a(this);
    }
}
