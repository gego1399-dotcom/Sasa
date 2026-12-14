package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.FileOutputStream;

/* loaded from: classes.dex */
public final class M extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public FileOutputStream f22682j;

    /* renamed from: k, reason: collision with root package name */
    public FileOutputStream f22683k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f22684l;
    public final /* synthetic */ N m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(N n, Cj.c cVar) {
        super(cVar);
        this.m = n;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22684l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.b(null, this);
    }
}
