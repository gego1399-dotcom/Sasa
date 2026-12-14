package dc;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;

/* loaded from: classes3.dex */
public final class I0 implements InterfaceC2945y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41942a;

    /* renamed from: b, reason: collision with root package name */
    public final C2888G f41943b;

    public I0(Context context, int i10) {
        this.f41942a = i10;
        switch (i10) {
            case 1:
                this.f41943b = C2888G.b(context);
                break;
            default:
                this.f41943b = C2888G.b(context);
                break;
        }
    }

    @Override // dc.InterfaceC2945y0
    public final j1 a(I7 i72, j1... j1VarArr) {
        switch (this.f41942a) {
            case 0:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                C2888G c2888g = this.f41943b;
                if (c2888g.f41915d == null) {
                    synchronized (c2888g) {
                        try {
                            c2888g.a();
                            c2888g.wait(500L);
                        } catch (InterruptedException unused) {
                        }
                    }
                } else {
                    c2888g.a();
                }
                if (c2888g.f41919h.currentTimeMillis() - c2888g.f41917f > 3600000) {
                    c2888g.f41915d = null;
                }
                String id2 = c2888g.f41915d != null ? c2888g.f41915d.getId() : null;
                return id2 == null ? o1.f42197h : new s1(id2);
            default:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                C2888G c2888g2 = this.f41943b;
                if (c2888g2.f41915d == null) {
                    synchronized (c2888g2) {
                        try {
                            c2888g2.a();
                            c2888g2.wait(500L);
                        } catch (InterruptedException unused2) {
                        }
                    }
                } else {
                    c2888g2.a();
                }
                if (c2888g2.f41919h.currentTimeMillis() - c2888g2.f41917f > 3600000) {
                    c2888g2.f41915d = null;
                }
                return new l1(Boolean.valueOf(!(c2888g2.f41915d == null ? true : c2888g2.f41915d.isLimitAdTrackingEnabled())));
        }
    }
}
