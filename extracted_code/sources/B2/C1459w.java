package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.Serializable;
import kotlin.jvm.internal.Ref;

/* renamed from: b2.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1459w extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f22805j;

    /* renamed from: k, reason: collision with root package name */
    public Object f22806k;

    /* renamed from: l, reason: collision with root package name */
    public Serializable f22807l;
    public Ref.ObjectRef m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public int f22808o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f22809p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1432E f22810q;

    /* renamed from: r, reason: collision with root package name */
    public int f22811r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1459w(C1432E c1432e, Cj.c cVar) {
        super(cVar);
        this.f22810q = c1432e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22809p = obj;
        this.f22811r |= LinearLayoutManager.INVALID_OFFSET;
        return C1432E.f(this.f22810q, false, this);
    }
}
