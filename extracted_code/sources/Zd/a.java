package Zd;

import T2.p;
import com.google.firebase.auth.internal.IdTokenListener;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.internal.InternalTokenResult;
import de.C2963n;
import java.util.concurrent.ExecutorService;
import ye.InterfaceC5343a;
import ye.InterfaceC5344b;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements InterfaceC5343a, IdTokenListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExecutorService f19296a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2963n f19297b;

    public /* synthetic */ a(ExecutorService executorService, C2963n c2963n) {
        this.f19296a = executorService;
        this.f19297b = c2963n;
    }

    @Override // ye.InterfaceC5343a
    public void b(InterfaceC5344b interfaceC5344b) {
        ((InternalAuthProvider) interfaceC5344b.get()).addIdTokenListener(new a(this.f19296a, this.f19297b));
    }

    @Override // com.google.firebase.auth.internal.IdTokenListener
    public void onIdTokenChanged(InternalTokenResult internalTokenResult) {
        this.f19296a.execute(new p(12, this.f19297b, internalTokenResult));
    }
}
