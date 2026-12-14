package Ie;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Iterator;
import java.util.Map;
import nl.C4452c;

/* loaded from: classes.dex */
public final class b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Map f7927j;

    /* renamed from: k, reason: collision with root package name */
    public Iterator f7928k;

    /* renamed from: l, reason: collision with root package name */
    public d f7929l;
    public C4452c m;
    public Map n;

    /* renamed from: o, reason: collision with root package name */
    public Object f7930o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f7931p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c f7932q;

    /* renamed from: r, reason: collision with root package name */
    public int f7933r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Cj.c cVar2) {
        super(cVar2);
        this.f7932q = cVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f7931p = obj;
        this.f7933r |= LinearLayoutManager.INVALID_OFFSET;
        return this.f7932q.b(this);
    }
}
