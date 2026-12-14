package i4;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.functions.Function1;

/* renamed from: i4.D, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3679D extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public String f46850j;

    /* renamed from: k, reason: collision with root package name */
    public Function1 f46851k;

    /* renamed from: l, reason: collision with root package name */
    public C3689h f46852l;
    public /* synthetic */ Object m;
    public final /* synthetic */ C3680E n;

    /* renamed from: o, reason: collision with root package name */
    public int f46853o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3679D(C3680E c3680e, Cj.c cVar) {
        super(cVar);
        this.n = c3680e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f46853o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.b(null, null, this);
    }
}
