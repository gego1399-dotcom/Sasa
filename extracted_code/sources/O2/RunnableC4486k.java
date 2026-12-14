package o2;

import Bd.o;
import Rh.C;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Objects;
import mi.C4321x0;
import sb.C4797a;
import sb.InterfaceC4798b;

/* renamed from: o2.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC4486k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53363a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f53364b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f53365c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f53366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f53367e;

    public /* synthetic */ RunnableC4486k(Wd.d dVar, jb.i iVar, int i10, Runnable runnable) {
        this.f53365c = dVar;
        this.f53366d = iVar;
        this.f53364b = i10;
        this.f53367e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53363a) {
            case 0:
                BinderC4487l binderC4487l = (BinderC4487l) this.f53365c;
                String str = (String) this.f53366d;
                String str2 = (String) this.f53367e;
                int i10 = this.f53364b;
                if ((i10 & 31) == 0 || ((i10 - 1) & i10) != 0) {
                    throw new IllegalArgumentException(C.j(i10, "invalid console level ", " provided by isolate"));
                }
                Objects.requireNonNull(str);
                Objects.requireNonNull(str2);
                Object obj = binderC4487l.f53369b.f2728b;
                if (i10 == 4) {
                    com.bumptech.glide.c.f(2, null, str);
                    return;
                }
                if (i10 == 8) {
                    com.bumptech.glide.c.i(str);
                    return;
                } else if (i10 != 16) {
                    com.bumptech.glide.c.h(str);
                    return;
                } else {
                    com.bumptech.glide.c.l(str);
                    return;
                }
            default:
                final Wd.d dVar = (Wd.d) this.f53365c;
                final jb.i iVar = (jb.i) this.f53366d;
                final int i11 = this.f53364b;
                Runnable runnable = (Runnable) this.f53367e;
                sb.c cVar = (sb.c) dVar.f17991f;
                try {
                    try {
                        rb.d dVar2 = (rb.d) dVar.f17988c;
                        Objects.requireNonNull(dVar2);
                        ((rb.h) cVar).f(new C4321x0(6, dVar2));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) dVar.f17986a.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ((rb.h) cVar).f(new InterfaceC4798b() { // from class: qb.d
                                @Override // sb.InterfaceC4798b
                                public final Object A() {
                                    ((o) Wd.d.this.f17989d).R(iVar, i11 + 1, false);
                                    return null;
                                }
                            });
                        } else {
                            dVar.c(iVar, i11);
                        }
                    } catch (C4797a unused) {
                        ((Bd.o) dVar.f17989d).R(iVar, i11 + 1, false);
                    }
                    runnable.run();
                    return;
                } catch (Throwable th2) {
                    runnable.run();
                    throw th2;
                }
        }
    }

    public /* synthetic */ RunnableC4486k(BinderC4487l binderC4487l, int i10, String str, String str2, int i11, int i12, String str3) {
        this.f53365c = binderC4487l;
        this.f53364b = i10;
        this.f53366d = str;
        this.f53367e = str2;
    }
}
