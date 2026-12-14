package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.FileInputStream;
import java.nio.channels.FileLock;
import nl.C4452c;

/* loaded from: classes3.dex */
public final class W extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C4452c f22699j;

    /* renamed from: k, reason: collision with root package name */
    public FileInputStream f22700k;

    /* renamed from: l, reason: collision with root package name */
    public FileLock f22701l;
    public boolean m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ X f22702o;

    /* renamed from: p, reason: collision with root package name */
    public int f22703p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(X x10, Cj.c cVar) {
        super(cVar);
        this.f22702o = x10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f22703p |= LinearLayoutManager.INVALID_OFFSET;
        return this.f22702o.e(null, this);
    }
}
