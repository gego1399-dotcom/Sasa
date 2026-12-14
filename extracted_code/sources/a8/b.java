package A8;

import B9.j;
import Gl.A;
import Gl.C;
import Gl.C0414k;
import Gl.I;
import Gl.u;
import Gl.v;
import Gl.z;
import Ll.f;
import android.content.Context;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.utils.extensions.Utils;
import da.C2880d;
import gl.InterfaceC3432T;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rh.C4724c;
import rh.InterfaceC4723b;
import w8.C5089b;
import z9.C5408e;

/* loaded from: classes3.dex */
public final class b implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f696a;

    /* renamed from: b, reason: collision with root package name */
    public final C4724c f697b;

    public /* synthetic */ b(Object obj, C4724c c4724c, int i10) {
        this.f696a = i10;
        this.f697b = c4724c;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f696a) {
            case 0:
                Environment environment = (Environment) this.f697b.f54621a;
                Intrinsics.d(environment, "environment");
                return new C5089b(environment);
            case 1:
                Context context = (Context) this.f697b.f54621a;
                Intrinsics.d(context, "context");
                return Boolean.valueOf(Utils.INSTANCE.isRtl(context));
            case 2:
                return (Function1) this.f697b.f54621a;
            case 3:
                Function1 onPayRememberMe = (Function1) this.f697b.f54621a;
                Intrinsics.d(onPayRememberMe, "onPayRememberMe");
                return onPayRememberMe;
            case 4:
                K8.c logger = (K8.c) this.f697b.f54621a;
                Intrinsics.d(logger, "logger");
                return new E9.a(logger);
            case 5:
                List supportedSchemes = (List) this.f697b.f54621a;
                Intrinsics.d(supportedSchemes, "supportedSchemes");
                return supportedSchemes;
            case 6:
                List supportedTypes = (List) this.f697b.f54621a;
                Intrinsics.d(supportedTypes, "supportedTypes");
                return supportedTypes;
            case 7:
                return new j((F9.c) this.f697b.f54621a);
            case 8:
                InterfaceC3432T paymentStateFlow = (InterfaceC3432T) this.f697b.f54621a;
                Intrinsics.d(paymentStateFlow, "paymentStateFlow");
                return new C5408e(paymentStateFlow);
            case 9:
                return new C2880d((DesignTokens) this.f697b.f54621a);
            case 10:
                return new C2880d((DesignTokens) this.f697b.f54621a);
            case 11:
                final String publicKey = (String) this.f697b.f54621a;
                Intrinsics.d(publicKey, "publicKey");
                z zVar = new z();
                List connectionSpecs = CollectionsKt.listOf(C0414k.f5938e, C0414k.f5940g);
                Intrinsics.d(connectionSpecs, "connectionSpecs");
                if (!Intrinsics.areEqual(connectionSpecs, zVar.f6022q)) {
                    zVar.f6007A = null;
                }
                zVar.f6022q = Hl.b.x(connectionSpecs);
                zVar.f6013f = true;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                zVar.b(10000L, timeUnit);
                zVar.f6026v = Hl.b.b(10000L, timeUnit);
                zVar.d(30000L, timeUnit);
                zVar.a(new v() { // from class: w7.a
                    @Override // Gl.v
                    public final I intercept(u uVar) {
                        f fVar = (f) uVar;
                        C b7 = fVar.f9903e.b();
                        b7.a("Authorization", "Bearer ".concat(publicKey));
                        b7.a("User-Agent", Q8.a.f12793b);
                        return fVar.b(b7.b());
                    }
                });
                return new A(zVar);
            default:
                U9.b supportedSchemesRepository = (U9.b) this.f697b.f54621a;
                Intrinsics.d(supportedSchemesRepository, "supportedSchemesRepository");
                return new C7.b(supportedSchemesRepository);
        }
    }

    public b(C4724c c4724c) {
        this.f696a = 10;
        this.f697b = c4724c;
    }
}
