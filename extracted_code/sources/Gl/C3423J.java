package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.internal.Ref;

/* renamed from: gl.J, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3423J extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f45545j;

    /* renamed from: k, reason: collision with root package name */
    public C3421H f45546k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f45547l;
    public int m;

    public C3423J(Cj.c cVar) {
        super(cVar);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45547l = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return a0.m(null, null, this);
    }
}
