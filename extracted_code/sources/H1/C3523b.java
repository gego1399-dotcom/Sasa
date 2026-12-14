package h1;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.List;

/* renamed from: h1.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3523b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public List f46030j;

    /* renamed from: k, reason: collision with root package name */
    public C3515A f46031k;

    /* renamed from: l, reason: collision with root package name */
    public int f46032l;
    public int m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C3524c f46033o;

    /* renamed from: p, reason: collision with root package name */
    public int f46034p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3523b(C3524c c3524c, Cj.c cVar) {
        super(cVar);
        this.f46033o = c3524c;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f46034p |= LinearLayoutManager.INVALID_OFFSET;
        return this.f46033o.c(this);
    }
}
