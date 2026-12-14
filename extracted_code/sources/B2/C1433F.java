package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.FileInputStream;

/* renamed from: b2.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1433F extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f22655j;

    /* renamed from: k, reason: collision with root package name */
    public FileInputStream f22656k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f22657l;
    public final /* synthetic */ C1434G m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1433F(C1434G c1434g, Cj.c cVar) {
        super(cVar);
        this.m = c1434g;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22657l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return C1434G.a(this.m, this);
    }
}
