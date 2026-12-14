package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.internal.Ref;

/* renamed from: gl.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3422I extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f45542j;

    /* renamed from: k, reason: collision with root package name */
    public C3419F f45543k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f45544l;
    public int m;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45544l = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return a0.l(null, this);
    }
}
