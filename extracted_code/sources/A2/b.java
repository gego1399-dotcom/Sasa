package A2;

import I2.Q;
import I2.p0;
import android.os.HandlerThread;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.login.DeviceAuthDialog;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f521a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f522b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f521a = i10;
        this.f522b = obj;
    }

    private final void a() {
        B9.q qVar = (B9.q) this.f522b;
        Rf.a aVar = (Rf.a) qVar.f1758g;
        Qf.g gVar = (Qf.g) qVar.f1752a;
        o2.o oVar = (o2.o) aVar.f14437b;
        synchronized (oVar.f53371a) {
            oVar.f53374d.d(gVar);
        }
        if (((o2.r) ((P2.u) qVar.f1757f).f12196b).f53389i.contains("JS_FEATURE_CONSOLE_MESSAGING")) {
            o2.o oVar2 = (o2.o) ((Rf.a) qVar.f1758g).f14437b;
            synchronized (oVar2.f53371a) {
                oVar2.f53374d.e();
            }
        }
        ((Rf.a) qVar.f1758g).close();
        ((ExecutorService) qVar.f1753b).shutdown();
    }

    private final void b() {
        T2.f fVar = (T2.f) this.f522b;
        synchronized (fVar.f15525a) {
            try {
                if (fVar.m) {
                    return;
                }
                long j10 = fVar.f15536l - 1;
                fVar.f15536l = j10;
                if (j10 > 0) {
                    return;
                }
                if (j10 >= 0) {
                    fVar.a();
                    return;
                }
                IllegalStateException illegalStateException = new IllegalStateException();
                synchronized (fVar.f15525a) {
                    fVar.n = illegalStateException;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void c() {
        U1.e eVar = ((U1.g) this.f522b).f15998a;
        ViewParent parent = eVar.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(eVar);
        }
    }

    private final void d() {
        Dc.g gVar = (Dc.g) this.f522b;
        gVar.f3505c = false;
        SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) gVar.f3507e;
        Z1.d dVar = sideSheetBehavior.f31370i;
        if (dVar != null && dVar.f()) {
            gVar.k(gVar.f3504b);
        } else if (sideSheetBehavior.f31369h == 2) {
            sideSheetBehavior.x(gVar.f3504b);
        }
    }

    private final void e() {
        DeviceAuthDialog this$0 = (DeviceAuthDialog) this.f522b;
        Intrinsics.d(this$0, "this$0");
        this$0.k0();
    }

    private final void f() {
        ((Pf.a) this.f522b).a();
    }

    private final void g() {
        ((HandlerThread) this.f522b).quit();
    }

    private final void h() {
        ((Wc.d) this.f522b).s(true);
    }

    private final void i() {
        Wc.j jVar = (Wc.j) this.f522b;
        boolean isPopupShowing = jVar.f17882h.isPopupShowing();
        jVar.s(isPopupShowing);
        jVar.m = isPopupShowing;
    }

    private final void j() {
        ((TextInputLayout) this.f522b).f31427d.requestLayout();
    }

    private final void k() {
        Wg.a aVar = (Wg.a) this.f522b;
        Wg.a.a(aVar.f18023a, aVar.f18025c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:265:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0858 A[Catch: IOException -> 0x07fb, UnknownHostException -> 0x07fe, TRY_LEAVE, TryCatch #19 {UnknownHostException -> 0x07fe, IOException -> 0x07fb, blocks: (B:272:0x07c6, B:274:0x07d1, B:277:0x0801, B:279:0x080b, B:283:0x081b, B:285:0x0858, B:292:0x0875, B:300:0x087b, B:301:0x087e, B:302:0x087f, B:305:0x07df, B:306:0x07e5, B:308:0x07eb, B:310:0x08a8, B:311:0x08af), top: B:271:0x07c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:322:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x063a  */
    /* JADX WARN: Type inference failed for: r0v101, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v122, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r10v23, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [ya.A] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.Map] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 2406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A2.b.run():void");
    }

    public /* synthetic */ b(Q q5, int i10) {
        this.f521a = 6;
        this.f522b = q5;
    }

    public /* synthetic */ b(Q q5, p0 p0Var) {
        this.f521a = 7;
        this.f522b = p0Var;
    }
}
