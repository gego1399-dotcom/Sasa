package tc;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.ExecutionException;

/* renamed from: tc.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4876l implements OnSuccessListener, OnFailureListener, InterfaceC4869e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f55150a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final int f55151b;

    /* renamed from: c, reason: collision with root package name */
    public final C4881q f55152c;

    /* renamed from: d, reason: collision with root package name */
    public int f55153d;

    /* renamed from: e, reason: collision with root package name */
    public int f55154e;

    /* renamed from: f, reason: collision with root package name */
    public int f55155f;

    /* renamed from: g, reason: collision with root package name */
    public Exception f55156g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f55157h;

    public C4876l(int i10, C4881q c4881q) {
        this.f55151b = i10;
        this.f55152c = c4881q;
    }

    public final void a() {
        int i10 = this.f55153d + this.f55154e + this.f55155f;
        int i11 = this.f55151b;
        if (i10 == i11) {
            Exception exc = this.f55156g;
            C4881q c4881q = this.f55152c;
            if (exc == null) {
                if (this.f55157h) {
                    c4881q.s();
                    return;
                } else {
                    c4881q.p(null);
                    return;
                }
            }
            int i12 = this.f55154e;
            int length = String.valueOf(i12).length();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + length + 8 + 24);
            sb2.append(i12);
            sb2.append(" out of ");
            sb2.append(i11);
            sb2.append(" underlying tasks failed");
            c4881q.r(new ExecutionException(sb2.toString(), this.f55156g));
        }
    }

    @Override // tc.InterfaceC4869e
    public final void b() {
        synchronized (this.f55150a) {
            this.f55155f++;
            this.f55157h = true;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        synchronized (this.f55150a) {
            this.f55154e++;
            this.f55156g = exc;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        synchronized (this.f55150a) {
            this.f55153d++;
            a();
        }
    }
}
