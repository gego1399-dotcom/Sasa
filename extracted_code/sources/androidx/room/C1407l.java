package androidx.room;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: androidx.room.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1407l extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f22481j;

    /* renamed from: k, reason: collision with root package name */
    public int f22482k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ G.f f22483l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1407l(G.f fVar, Continuation continuation) {
        super(continuation);
        this.f22483l = fVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22481j = obj;
        this.f22482k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f22483l.emit(null, this);
    }
}
