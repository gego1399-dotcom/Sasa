package dc;

import android.os.RemoteException;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* renamed from: dc.J, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC2891J implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41944a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2890I f41945b;

    public /* synthetic */ RunnableC2891J(C2890I c2890i, int i10) {
        this.f41944a = i10;
        this.f41945b = c2890i;
    }

    public void a(C2898a1 c2898a1) {
        switch (this.f41944a) {
            case 3:
                C2890I c2890i = this.f41945b;
                ExecutorService executorService = c2890i.f41934g;
                if (c2898a1.f42048a != Status.RESULT_SUCCESS) {
                    executorService.execute(new RunnableC2891J(c2890i, 2));
                    break;
                } else {
                    executorService.execute(new md.K(29, c2890i, c2898a1, false));
                    break;
                }
            default:
                Status status = c2898a1.f42048a;
                Status status2 = Status.RESULT_SUCCESS;
                C2890I c2890i2 = this.f41945b;
                if (status != status2) {
                    C2890I.a(c2890i2, c2890i2.f41938k.a(600000L, 86400000L) + 3600000);
                    break;
                } else {
                    AbstractC1704b.h(Rh.C.f(47, c2890i2.f41929b), 2);
                    c2890i2.f41934g.execute(new md.K(29, c2890i2, c2898a1, false));
                    break;
                }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f41944a) {
            case 0:
                if (this.f41945b.m == 2) {
                    this.f41945b.f41939l.b();
                    break;
                }
                break;
            case 1:
                C2890I c2890i = this.f41945b;
                c2890i.f41934g.execute(new RunnableC2891J(c2890i, 4));
                break;
            case 2:
                this.f41945b.m = 3;
                String str = this.f41945b.f41929b;
                StringBuilder sb2 = new StringBuilder(Rh.C.f(26, str));
                sb2.append("Container ");
                sb2.append(str);
                sb2.append(" loading failed.");
                AbstractC2931r0.s(sb2.toString());
                ArrayList arrayList = this.f41945b.n;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C2894M c2894m = (C2894M) it.next();
                        if (c2894m.f41965f) {
                            try {
                                this.f41945b.f41936i.k("app", c2894m.f41961b, c2894m.f41960a, c2894m.f41962c.getTime());
                                new StringBuilder(String.valueOf(c2894m.f41961b).length() + 50);
                                AbstractC2931r0.c(2);
                            } catch (RemoteException e10) {
                                AbstractC2931r0.p("Error logging event with measurement proxy:", e10, this.f41945b.f41928a);
                            }
                        } else {
                            AbstractC1704b.h(Rh.C.f(45, c2894m.f41961b), 2);
                        }
                    }
                    this.f41945b.n = null;
                    break;
                }
                break;
            case 3:
                Preconditions.checkState(this.f41945b.m == 1);
                ArrayList arrayList2 = new ArrayList();
                this.f41945b.f41941p = false;
                C2904d0 b7 = C2904d0.b();
                String str2 = this.f41945b.f41929b;
                if (b7.f42066a == 2 && b7.f42067b.equals(str2)) {
                    arrayList2.add(0);
                } else {
                    C2890I c2890i2 = this.f41945b;
                    c2890i2.f41941p = Math.max(0L, c2890i2.f41938k.b().getLong("FORBIDDEN_COUNT", 0L)) > 0;
                    if (this.f41945b.f41941p) {
                        arrayList2.add(1);
                        arrayList2.add(0);
                    } else {
                        arrayList2.add(0);
                        arrayList2.add(1);
                    }
                    arrayList2.add(2);
                }
                C2890I c2890i3 = this.f41945b;
                c2890i3.f41933f.b(c2890i3.f41929b, c2890i3.f41931d, c2890i3.f41930c, arrayList2, this, c2890i3.f41938k);
                break;
            default:
                Preconditions.checkState(this.f41945b.m == 2);
                C2904d0 b8 = C2904d0.b();
                String str3 = this.f41945b.f41929b;
                if (b8.f42066a != 2 || !b8.f42067b.equals(str3)) {
                    new StringBuilder(Rh.C.f(24, this.f41945b.f41929b));
                    AbstractC2931r0.c(2);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(0);
                    C2890I c2890i4 = this.f41945b;
                    c2890i4.f41933f.b(c2890i4.f41929b, c2890i4.f41931d, c2890i4.f41930c, arrayList3, this, c2890i4.f41938k);
                    break;
                }
                break;
        }
    }
}
