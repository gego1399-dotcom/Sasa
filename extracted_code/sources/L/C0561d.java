package L;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.internal.Ref;

/* renamed from: L.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0561d extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f9458j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f9459k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0562e f9460l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0561d(C0562e c0562e, Cj.c cVar) {
        super(cVar);
        this.f9460l = c0562e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9459k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f9460l.h(this);
    }
}
