package xi;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.nio.charset.Charset;
import java.util.List;

/* loaded from: classes4.dex */
public final class u extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f57638j;

    /* renamed from: k, reason: collision with root package name */
    public Object f57639k;

    /* renamed from: l, reason: collision with root package name */
    public Charset f57640l;
    public List m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f57641o;

    /* renamed from: p, reason: collision with root package name */
    public int f57642p;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f57641o = obj;
        this.f57642p |= LinearLayoutManager.INVALID_OFFSET;
        return w.f(null, null, null, null, this);
    }
}
