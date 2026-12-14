package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.functions.Function0;

/* renamed from: v9.C, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5035C extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public String f56694j;

    /* renamed from: k, reason: collision with root package name */
    public String f56695k;

    /* renamed from: l, reason: collision with root package name */
    public Function0 f56696l;
    public F9.g m;
    public String n;

    /* renamed from: o, reason: collision with root package name */
    public String f56697o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f56698p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ O9.q f56699q;

    /* renamed from: r, reason: collision with root package name */
    public int f56700r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5035C(O9.q qVar, Cj.c cVar) {
        super(cVar);
        this.f56699q = qVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56698p = obj;
        this.f56700r |= LinearLayoutManager.INVALID_OFFSET;
        return this.f56699q.b(null, null, null, null, null, null, this);
    }
}
