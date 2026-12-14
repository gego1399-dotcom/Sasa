package Em;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: Em.y, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0319y extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4474j;

    /* renamed from: k, reason: collision with root package name */
    public int f4475k;

    public C0319y(Continuation continuation) {
        super(continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f4474j = obj;
        this.f4475k |= LinearLayoutManager.INVALID_OFFSET;
        return e0.p(null, this);
    }
}
