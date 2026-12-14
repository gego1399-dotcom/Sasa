package androidx.room;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class U extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public int[] f22394j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f22395k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ V f22396l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(V v10, Continuation continuation) {
        super(continuation);
        this.f22396l = v10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22395k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f22396l.emit(null, this);
    }
}
