package D4;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* loaded from: classes3.dex */
public final class r implements WebMessageBoundaryInterface {

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f3325b = {"WEB_MESSAGE_ARRAY_BUFFER"};

    /* renamed from: a, reason: collision with root package name */
    public final C4.n f3326a;

    public r(C4.n nVar) {
        this.f3326a = nVar;
    }

    public static C4.n a(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        C4.o[] oVarArr = new C4.o[ports.length];
        for (int i10 = 0; i10 < ports.length; i10++) {
            oVarArr[i10] = new u(ports[i10]);
        }
        if (!z.f3362q.b()) {
            return new C4.n(webMessageBoundaryInterface.getData(), oVarArr);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) Zl.b.m(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new C4.n(webMessagePayloadBoundaryInterface.getAsString(), oVarArr);
        }
        if (type != 1) {
            return null;
        }
        return new C4.n(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), oVarArr);
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public final String getData() {
        C4.n nVar = this.f3326a;
        nVar.a(0);
        return nVar.f2558b;
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public final InvocationHandler getMessagePayload() {
        s sVar;
        C4.n nVar = this.f3326a;
        int i10 = nVar.f2560d;
        if (i10 == 0) {
            nVar.a(0);
            sVar = new s(nVar.f2558b);
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("Unknown web message payload type: " + i10);
            }
            nVar.a(1);
            byte[] bArr = nVar.f2559c;
            Objects.requireNonNull(bArr);
            sVar = new s(bArr);
        }
        return new Zl.a(sVar);
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public final InvocationHandler[] getPorts() {
        C4.o[] oVarArr = this.f3326a.f2557a;
        if (oVarArr == null) {
            return null;
        }
        InvocationHandler[] invocationHandlerArr = new InvocationHandler[oVarArr.length];
        for (int i10 = 0; i10 < oVarArr.length; i10++) {
            invocationHandlerArr[i10] = Proxy.getInvocationHandler(((u) oVarArr[i10]).c());
        }
        return invocationHandlerArr;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return f3325b;
    }
}
