package B9;

import Em.X;
import Gl.A;
import Ig.M;
import a4.C1123a;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.rememberme.data.ConsumerApi;
import da.C2877a;
import da.C2878b;
import da.C2880d;
import kotlin.jvm.internal.Intrinsics;
import rh.C4724c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;

/* loaded from: classes3.dex */
public final class d implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1719a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final C4724c f1720b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4725d f1721c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC4725d f1722d;

    public d(Tc.e eVar, C4724c c4724c, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2) {
        this.f1720b = c4724c;
        this.f1721c = interfaceC4725d;
        this.f1722d = interfaceC4725d2;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f1719a) {
            case 0:
                A httpClient = (A) this.f1721c.get();
                M moshi = (M) this.f1722d.get();
                Environment environment = (Environment) this.f1720b.f54621a;
                Intrinsics.d(httpClient, "httpClient");
                Intrinsics.d(moshi, "moshi");
                Intrinsics.d(environment, "environment");
                X x10 = new X(0);
                x10.e(com.bumptech.glide.d.j(environment));
                x10.a(new Gm.a(moshi));
                x10.f4418b = httpClient;
                Object b7 = x10.f().b(ConsumerApi.class);
                Intrinsics.c(b7, "create(...)");
                return (ConsumerApi) b7;
            case 1:
                DesignTokens designTokens = (DesignTokens) this.f1720b.f54621a;
                C2877a resourceProvider = (C2877a) this.f1721c.get();
                C2880d screenHeaderStyleUtils = (C2880d) this.f1722d.get();
                Intrinsics.d(resourceProvider, "resourceProvider");
                Intrinsics.d(screenHeaderStyleUtils, "screenHeaderStyleUtils");
                return new C2878b(resourceProvider, designTokens, screenHeaderStyleUtils);
            default:
                C2877a resourceProvider2 = (C2877a) this.f1721c.get();
                DesignTokens designTokens2 = (DesignTokens) this.f1720b.f54621a;
                C2880d screenHeaderStyleUtils2 = (C2880d) this.f1722d.get();
                Intrinsics.d(resourceProvider2, "resourceProvider");
                Intrinsics.d(screenHeaderStyleUtils2, "screenHeaderStyleUtils");
                return new C2878b(resourceProvider2, designTokens2, screenHeaderStyleUtils2);
        }
    }

    public d(Tc.e eVar, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2, C4724c c4724c) {
        this.f1721c = interfaceC4725d;
        this.f1722d = interfaceC4725d2;
        this.f1720b = c4724c;
    }

    public d(C1123a c1123a, InterfaceC4725d interfaceC4725d, C4724c c4724c, InterfaceC4725d interfaceC4725d2) {
        this.f1721c = interfaceC4725d;
        this.f1720b = c4724c;
        this.f1722d = interfaceC4725d2;
    }
}
