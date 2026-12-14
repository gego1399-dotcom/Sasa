package hl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f46460j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ o f46461k;

    /* renamed from: l, reason: collision with root package name */
    public int f46462l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, Continuation continuation) {
        super(continuation);
        this.f46461k = oVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f46460j = obj;
        this.f46462l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f46461k.emit(null, this);
    }
}
