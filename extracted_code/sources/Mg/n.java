package Mg;

import android.content.Context;
import com.deliveryhero.adtechsdk.JsSandboxProvider;
import dl.C3067t;
import dl.J;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class n implements JsSandboxProvider {

    /* renamed from: a, reason: collision with root package name */
    public final Context f10297a;

    /* renamed from: b, reason: collision with root package name */
    public final C3067t f10298b;

    public n(Context context, il.d scope) {
        Intrinsics.d(scope, "scope");
        this.f10297a = context;
        this.f10298b = J.a();
        J.x(scope, null, null, new k(this, null, 0), 3);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(2:18|(2:20|21)(5:22|23|(3:25|26|(3:28|29|(1:31)))|33|34))|11|12|13))|39|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x002e, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009a, code lost:
    
        android.util.Log.w("SafeJsSandboxProvider", "JavaScriptSandbox creation failed; Open Measurement will fall back to WebView", r11);
        r0.U(null);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(Mg.n r11, Cj.c r12) {
        /*
            dl.t r0 = r11.f10298b
            boolean r1 = r12 instanceof Mg.l
            if (r1 == 0) goto L15
            r1 = r12
            Mg.l r1 = (Mg.l) r1
            int r2 = r1.f10294l
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f10294l = r2
            goto L1a
        L15:
            Mg.l r1 = new Mg.l
            r1.<init>(r11, r12)
        L1a:
            java.lang.Object r12 = r1.f10292j
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.f10294l
            java.lang.String r4 = "SafeJsSandboxProvider"
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L38
            if (r3 != r5) goto L30
            kotlin.ResultKt.a(r12)     // Catch: java.lang.Exception -> L2e
            goto L94
        L2e:
            r11 = move-exception
            goto L9a
        L30:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L38:
            kotlin.ResultKt.a(r12)
            boolean r12 = o2.r.c()
            if (r12 != 0) goto L47
            r0.U(r6)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L47:
            android.content.pm.PackageInfo r12 = android.webkit.WebView.getCurrentWebViewPackage()     // Catch: java.lang.Throwable -> La5
            if (r12 == 0) goto Lab
            long r7 = za.f.W(r12)     // Catch: java.lang.Throwable -> La5
            r9 = 511200000(0x1e784b00, double:2.52566358E-315)
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 < 0) goto Lab
            Mg.p r12 = new Mg.p
            android.content.Context r3 = r11.f10297a
            r12.<init>(r3, r0)
            v1.m r12 = o2.r.a(r12)     // Catch: java.lang.Exception -> L2e
            r1.f10294l = r5     // Catch: java.lang.Exception -> L2e
            dl.n r3 = new dl.n     // Catch: java.lang.Exception -> L2e
            kotlin.coroutines.Continuation r1 = Bj.g.intercepted(r1)     // Catch: java.lang.Exception -> L2e
            r3.<init>(r5, r1)     // Catch: java.lang.Exception -> L2e
            r3.s()     // Catch: java.lang.Exception -> L2e
            Eb.h r1 = new Eb.h     // Catch: java.lang.Exception -> L2e
            r1.<init>(r3, r11, r12)     // Catch: java.lang.Exception -> L2e
            V2.w r11 = new V2.w     // Catch: java.lang.Exception -> L2e
            r5 = 0
            r11.<init>(r5)     // Catch: java.lang.Exception -> L2e
            v1.l r5 = r12.f56605b     // Catch: java.lang.Exception -> L2e
            r5.z(r1, r11)     // Catch: java.lang.Exception -> L2e
            Mg.m r11 = new Mg.m     // Catch: java.lang.Exception -> L2e
            r1 = 0
            r11.<init>(r1, r12)     // Catch: java.lang.Exception -> L2e
            r3.u(r11)     // Catch: java.lang.Exception -> L2e
            java.lang.Object r12 = r3.r()     // Catch: java.lang.Exception -> L2e
            Bj.h.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Exception -> L2e
            if (r12 != r2) goto L94
            return r2
        L94:
            o2.r r12 = (o2.r) r12     // Catch: java.lang.Exception -> L2e
            r0.U(r12)     // Catch: java.lang.Exception -> L2e
            goto La2
        L9a:
            java.lang.String r12 = "JavaScriptSandbox creation failed; Open Measurement will fall back to WebView"
            android.util.Log.w(r4, r12, r11)
            r0.U(r6)
        La2:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            goto Lb0
        La5:
            r11 = move-exception
            java.lang.String r12 = "Failed to check WebView version"
            android.util.Log.e(r4, r12, r11)
        Lab:
            r0.U(r6)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
        Lb0:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: Mg.n.a(Mg.n, Cj.c):java.lang.Object");
    }

    @Override // com.deliveryhero.adtechsdk.JsSandboxProvider
    public final Object getSandbox(Continuation continuation) {
        return this.f10298b.g(continuation);
    }
}
