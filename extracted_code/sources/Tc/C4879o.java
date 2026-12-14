package tc;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import oj.RunnableC4534e;

/* renamed from: tc.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4879o implements InterfaceC4880p, OnSuccessListener, OnFailureListener, InterfaceC4869e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55163a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f55164b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f55165c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f55166d;

    public C4879o(Executor executor, OnFailureListener onFailureListener) {
        this.f55163a = 2;
        this.f55165c = new Object();
        this.f55164b = executor;
        this.f55166d = onFailureListener;
    }

    @Override // tc.InterfaceC4880p
    public final void a(Task task) {
        switch (this.f55163a) {
            case 0:
                if (((C4881q) task).f55170d) {
                    synchronized (this.f55165c) {
                        try {
                            if (((InterfaceC4869e) this.f55166d) != null) {
                                this.f55164b.execute(new RunnableC4534e(5, this));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            case 1:
                synchronized (this.f55165c) {
                    try {
                        if (((InterfaceC4870f) this.f55166d) == null) {
                            return;
                        }
                        this.f55164b.execute(new Eb.h(16, this, task, false));
                        return;
                    } finally {
                    }
                }
            case 2:
                if (task.m() || ((C4881q) task).f55170d) {
                    return;
                }
                synchronized (this.f55165c) {
                    try {
                        if (((OnFailureListener) this.f55166d) != null) {
                            this.f55164b.execute(new Eb.h(17, this, task, false));
                        }
                    } finally {
                    }
                }
                return;
            case 3:
                if (task.m()) {
                    synchronized (this.f55165c) {
                        try {
                            if (((OnSuccessListener) this.f55166d) != null) {
                                this.f55164b.execute(new Eb.h(18, this, task, false));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            default:
                this.f55164b.execute(new Eb.h(19, this, task, false));
                return;
        }
    }

    @Override // tc.InterfaceC4869e
    public void b() {
        ((C4881q) this.f55166d).s();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        ((C4881q) this.f55166d).r(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((C4881q) this.f55166d).p(obj);
    }

    public C4879o(Executor executor, OnSuccessListener onSuccessListener) {
        this.f55163a = 3;
        this.f55165c = new Object();
        this.f55164b = executor;
        this.f55166d = onSuccessListener;
    }

    public C4879o(Executor executor, InterfaceC4869e interfaceC4869e) {
        this.f55163a = 0;
        this.f55165c = new Object();
        this.f55164b = executor;
        this.f55166d = interfaceC4869e;
    }

    public C4879o(Executor executor, InterfaceC4870f interfaceC4870f) {
        this.f55163a = 1;
        this.f55165c = new Object();
        this.f55164b = executor;
        this.f55166d = interfaceC4870f;
    }

    public C4879o(Executor executor, InterfaceC4873i interfaceC4873i, C4881q c4881q) {
        this.f55163a = 4;
        this.f55164b = executor;
        this.f55165c = interfaceC4873i;
        this.f55166d = c4881q;
    }
}
