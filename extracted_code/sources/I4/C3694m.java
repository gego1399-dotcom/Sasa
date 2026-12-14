package i4;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.functions.Function1;

/* renamed from: i4.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3694m extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public String f46898j;

    /* renamed from: k, reason: collision with root package name */
    public Function1 f46899k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f46900l;
    public final /* synthetic */ C3697p m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3694m(C3697p c3697p, Cj.c cVar) {
        super(cVar);
        this.m = c3697p;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f46900l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.b(null, null, this);
    }
}
