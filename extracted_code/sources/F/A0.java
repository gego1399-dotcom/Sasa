package F;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class A0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public kotlin.jvm.internal.v f4480j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f4481k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ F0 f4482l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A0(F0 f02, Cj.c cVar) {
        super(cVar);
        this.f4482l = f02;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f4481k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f4482l.a(0L, this);
    }
}
