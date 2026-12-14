package i4;

import androidx.recyclerview.widget.LinearLayoutManager;
import de.C2960k;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref;

/* renamed from: i4.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3685d extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public boolean f46864j;

    /* renamed from: k, reason: collision with root package name */
    public Object f46865k;

    /* renamed from: l, reason: collision with root package name */
    public Object f46866l;
    public Ref.ObjectRef m;
    public Aj.k n;

    /* renamed from: o, reason: collision with root package name */
    public Ref.ObjectRef f46867o;

    /* renamed from: p, reason: collision with root package name */
    public C2960k f46868p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f46869q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C3687f f46870r;

    /* renamed from: s, reason: collision with root package name */
    public int f46871s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3685d(C3687f c3687f, Continuation continuation) {
        super(continuation);
        this.f46870r = c3687f;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f46869q = obj;
        this.f46871s |= LinearLayoutManager.INVALID_OFFSET;
        return this.f46870r.V(false, null, this);
    }
}
