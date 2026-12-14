package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: V7.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1008m extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public String f16857j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f16858k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ W2.o f16859l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1008m(W2.o oVar, Continuation continuation) {
        super(continuation);
        this.f16859l = oVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16858k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f16859l.invoke(null, null, this);
    }
}
