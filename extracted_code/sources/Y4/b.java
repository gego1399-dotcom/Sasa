package Y4;

import Em.ExecutorC0296a;
import X4.k;
import android.os.Handler;
import android.os.Looper;
import dl.AbstractC3026C;
import dl.J;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final k f18632a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC3026C f18633b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f18634c = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    public final ExecutorC0296a f18635d = new ExecutorC0296a(1, this);

    public b(ExecutorService executorService) {
        k kVar = new k(executorService, 0);
        this.f18632a = kVar;
        this.f18633b = J.n(kVar);
    }
}
