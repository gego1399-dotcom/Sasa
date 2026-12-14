package tc;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* renamed from: tc.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4878n implements InterfaceC4880p, OnSuccessListener, OnFailureListener, InterfaceC4869e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55159a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f55160b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4867c f55161c;

    /* renamed from: d, reason: collision with root package name */
    public final C4881q f55162d;

    public /* synthetic */ C4878n(Executor executor, InterfaceC4867c interfaceC4867c, C4881q c4881q, int i10) {
        this.f55159a = i10;
        this.f55160b = executor;
        this.f55161c = interfaceC4867c;
        this.f55162d = c4881q;
    }

    @Override // tc.InterfaceC4880p
    public final void a(Task task) {
        switch (this.f55159a) {
            case 0:
                this.f55160b.execute(new Eb.h(14, this, task, false));
                break;
            default:
                this.f55160b.execute(new Eb.h(15, this, task, false));
                break;
        }
    }

    @Override // tc.InterfaceC4869e
    public void b() {
        this.f55162d.s();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        this.f55162d.r(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        this.f55162d.p(obj);
    }
}
