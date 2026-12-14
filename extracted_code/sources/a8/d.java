package A8;

import F9.g;
import Gl.A;
import Gl.B;
import Gl.z;
import O9.q;
import P9.m;
import V9.f;
import V9.h;
import a4.C1123a;
import com.checkout.address.di.AddressButtonComponent;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.rememberme.data.AuthenticationApi;
import com.checkout.components.rememberme.data.ConsumerApi;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import l7.C4144a;
import rh.C4722a;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import y8.InterfaceC5325a;
import yl.k;
import z8.C5403a;

/* loaded from: classes3.dex */
public final class d implements InterfaceC4723b, AddressButtonComponent {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f702a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4725d f703b;

    public /* synthetic */ d(Object obj, InterfaceC4725d interfaceC4725d, int i10) {
        this.f702a = i10;
        this.f703b = interfaceC4725d;
    }

    @Override // com.checkout.address.di.AddressButtonComponent
    public PrimitiveStateFlowRepository errorMessageRepository() {
        return (PrimitiveStateFlowRepository) this.f703b.get();
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f702a) {
            case 0:
                InterfaceC5325a api = (InterfaceC5325a) this.f703b.get();
                Intrinsics.d(api, "api");
                return new C5403a(api);
            case 1:
                Ul.b loggingInterceptor = (Ul.b) this.f703b.get();
                Intrinsics.d(loggingInterceptor, "loggingInterceptor");
                z zVar = new z();
                zVar.a(new B8.a(0));
                zVar.a(loggingInterceptor);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                zVar.b(30L, timeUnit);
                zVar.d(30L, timeUnit);
                zVar.e(50L, timeUnit);
                zVar.c(CollectionsKt.f0(B.HTTP_1_1));
                return new A(zVar);
            case 2:
                C5403a insightRepository = (C5403a) this.f703b.get();
                Intrinsics.d(insightRepository, "insightRepository");
                return new E8.a(insightRepository);
            case 3:
                AuthenticationApi authenticationApi = (AuthenticationApi) this.f703b.get();
                Intrinsics.d(authenticationApi, "authenticationApi");
                return new k(authenticationApi);
            case 4:
                Ul.b loggingInterceptor2 = (Ul.b) this.f703b.get();
                Intrinsics.d(loggingInterceptor2, "loggingInterceptor");
                z zVar2 = new z();
                zVar2.a(new B8.a(1));
                zVar2.a(loggingInterceptor2);
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                zVar2.b(30L, timeUnit2);
                zVar2.d(30L, timeUnit2);
                zVar2.e(50L, timeUnit2);
                zVar2.c(CollectionsKt.f0(B.HTTP_1_1));
                return new A(zVar2);
            case 5:
                h textLabelMapper = (h) this.f703b.get();
                Intrinsics.d(textLabelMapper, "textLabelMapper");
                return new V9.a(textLabelMapper);
            case 6:
                V9.c imageMapper = (V9.c) this.f703b.get();
                Intrinsics.d(imageMapper, "imageMapper");
                return new f(imageMapper);
            case 7:
                g request = (g) this.f703b.get();
                Intrinsics.d(request, "request");
                return new q(request);
            case 8:
                Ul.b loggingInterceptor3 = (Ul.b) this.f703b.get();
                Intrinsics.d(loggingInterceptor3, "loggingInterceptor");
                z zVar3 = new z();
                zVar3.a(new B8.a(2));
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                zVar3.b(30L, timeUnit3);
                zVar3.d(30L, timeUnit3);
                zVar3.e(50L, timeUnit3);
                zVar3.c(CollectionsKt.f0(B.HTTP_1_1));
                zVar3.a(loggingInterceptor3);
                return new A(zVar3);
            case 9:
                Y7.a api2 = (Y7.a) this.f703b.get();
                Intrinsics.d(api2, "api");
                return new Z7.a(api2);
            default:
                return new k((ConsumerApi) this.f703b.get());
        }
    }

    @Override // com.checkout.address.di.AddressButtonComponent
    public L8.a inputFieldStateMapper() {
        return new f(new V9.c());
    }

    @Override // com.checkout.address.di.AddressButtonComponent
    public L8.a inputFieldStyleMapper() {
        return new V9.g(new m(2));
    }

    @Override // com.checkout.address.di.AddressButtonComponent
    public h textLabelStateMapper() {
        return new h();
    }

    @Override // com.checkout.address.di.AddressButtonComponent
    public L8.a textLabelViewStyleMapper() {
        return new m(2);
    }

    public d(C1123a c1123a) {
        this.f702a = 10;
        this.f703b = C4722a.a(new C4144a(c1123a, 1));
    }

    public d(InterfaceC4725d interfaceC4725d) {
        this.f702a = 11;
        this.f703b = interfaceC4725d;
    }
}
