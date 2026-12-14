package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.internal.Ref;

/* renamed from: gl.M, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3426M extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f45554j;

    /* renamed from: k, reason: collision with root package name */
    public C3421H f45555k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f45556l;
    public int m;

    public C3426M(Cj.c cVar) {
        super(cVar);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45556l = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return a0.o(null, null, this);
    }
}
