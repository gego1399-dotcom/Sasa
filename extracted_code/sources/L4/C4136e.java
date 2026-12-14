package l4;

import A2.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.room.H;
import kotlin.jvm.functions.Function1;

/* renamed from: l4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4136e extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public H f51253j;

    /* renamed from: k, reason: collision with root package name */
    public Function1 f51254k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f51255l;
    public boolean m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public int f51256o;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f51256o |= LinearLayoutManager.INVALID_OFFSET;
        return k.P(null, false, false, null, this);
    }
}
