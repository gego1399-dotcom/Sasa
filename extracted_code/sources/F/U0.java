package F;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class U0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public kotlin.e f4608j;

    /* renamed from: k, reason: collision with root package name */
    public Function0 f4609k;

    /* renamed from: l, reason: collision with root package name */
    public float f4610l;
    public /* synthetic */ Object m;
    public final /* synthetic */ V0 n;

    /* renamed from: o, reason: collision with root package name */
    public int f4611o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0(V0 v02, Cj.c cVar) {
        super(cVar);
        this.n = v02;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f4611o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.a(null, null, this);
    }
}
