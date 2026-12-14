package h0;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: h0.e0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3481e0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Function1 f45789j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f45790k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ T0.Z f45791l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3481e0(T0.Z z5, Continuation continuation) {
        super(continuation);
        this.f45791l = z5;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45790k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45791l.k(null, this);
    }
}
