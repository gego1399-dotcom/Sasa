package yl;

import androidx.appcompat.widget.C1216a;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public final class z extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public kotlin.b f58646j;

    /* renamed from: k, reason: collision with root package name */
    public C1216a f58647k;

    /* renamed from: l, reason: collision with root package name */
    public LinkedHashMap f58648l;
    public String m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1216a f58649o;

    /* renamed from: p, reason: collision with root package name */
    public int f58650p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(C1216a c1216a, Cj.a aVar) {
        super(aVar);
        this.f58649o = c1216a;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f58650p |= LinearLayoutManager.INVALID_OFFSET;
        return C1216a.b(this.f58649o, null, this);
    }
}
