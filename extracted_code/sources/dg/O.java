package dg;

import com.google.android.gms.tasks.OnFailureListener;
import com.incognia.internal.APn;
import com.incognia.internal.JMS;
import com.incognia.internal.cQM;
import com.incognia.internal.e7L;
import com.incognia.internal.ipc;
import com.incognia.internal.k8E;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class O implements APn, e7L, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f42521a;

    @Override // com.incognia.internal.e7L
    public void b(cQM cqm) {
        ipc.b(this.f42521a, cqm);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        k8E.b(this.f42521a, exc);
    }

    @Override // com.incognia.internal.APn
    public void onSuccess(Object obj) {
        ipc.b(this.f42521a, (JMS) obj);
    }
}
