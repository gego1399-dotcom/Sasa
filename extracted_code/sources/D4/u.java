package D4;

import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

/* loaded from: classes3.dex */
public final class u extends C4.o {

    /* renamed from: a, reason: collision with root package name */
    public WebMessagePort f3331a;

    /* renamed from: b, reason: collision with root package name */
    public WebMessagePortBoundaryInterface f3332b;

    public u(WebMessagePort webMessagePort) {
        this.f3331a = webMessagePort;
    }

    public static WebMessage b(C4.n nVar) {
        WebMessagePort[] webMessagePortArr;
        nVar.a(0);
        String str = nVar.f2558b;
        C4.o[] oVarArr = nVar.f2557a;
        if (oVarArr == null) {
            webMessagePortArr = null;
        } else {
            int length = oVarArr.length;
            WebMessagePort[] webMessagePortArr2 = new WebMessagePort[length];
            for (int i10 = 0; i10 < length; i10++) {
                webMessagePortArr2[i10] = ((u) oVarArr[i10]).d();
            }
            webMessagePortArr = webMessagePortArr2;
        }
        return new WebMessage(str, webMessagePortArr);
    }

    @Override // C4.o
    public final void a(C4.n nVar) {
        C0254b c0254b = z.f3361p;
        int i10 = nVar.f2560d;
        if (i10 == 0) {
            d().postMessage(b(nVar));
        } else {
            if (!c0254b.b() || (i10 != 0 && (i10 != 1 || !z.f3362q.b()))) {
                throw z.a();
            }
            c().postMessage(new Zl.a(new r(nVar)));
        }
    }

    public final WebMessagePortBoundaryInterface c() {
        if (this.f3332b == null) {
            H h6 = A.f3291a;
            this.f3332b = (WebMessagePortBoundaryInterface) Zl.b.m(WebMessagePortBoundaryInterface.class, h6.f3301a.convertWebMessagePort(this.f3331a));
        }
        return this.f3332b;
    }

    public final WebMessagePort d() {
        if (this.f3331a == null) {
            H h6 = A.f3291a;
            this.f3331a = (WebMessagePort) h6.f3301a.convertWebMessagePort(Proxy.getInvocationHandler(this.f3332b));
        }
        return this.f3331a;
    }

    public u(InvocationHandler invocationHandler) {
        this.f3332b = (WebMessagePortBoundaryInterface) Zl.b.m(WebMessagePortBoundaryInterface.class, invocationHandler);
    }
}
