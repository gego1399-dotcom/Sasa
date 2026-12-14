package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3439a extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public hl.w f45584j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f45585k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S4.j f45586l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3439a(S4.j jVar, Continuation continuation) {
        super(continuation);
        this.f45586l = jVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45585k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45586l.collect(null, this);
    }
}
