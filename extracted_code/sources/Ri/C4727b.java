package ri;

import androidx.recyclerview.widget.LinearLayoutManager;
import q1.AbstractC4630b;

/* renamed from: ri.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4727b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public f f54622j;

    /* renamed from: k, reason: collision with root package name */
    public Bi.d f54623k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f54624l;
    public int m;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f54624l = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return AbstractC4630b.d(null, null, this);
    }
}
