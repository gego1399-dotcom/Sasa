package V3;

import B.E0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.O0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: V3.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0986p extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16690c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f16691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f16692e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f16693f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f16694g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f16695h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0986p(kotlin.jvm.internal.s sVar, kotlin.jvm.internal.s sVar2, AbstractC0990u abstractC0990u, boolean z5, kotlin.collections.m mVar) {
        super(1);
        this.f16692e = sVar;
        this.f16693f = sVar2;
        this.f16694g = abstractC0990u;
        this.f16691d = z5;
        this.f16695h = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f16690c) {
            case 0:
                C0983m entry = (C0983m) obj;
                Intrinsics.d(entry, "entry");
                ((kotlin.jvm.internal.s) this.f16692e).f50898a = true;
                ((kotlin.jvm.internal.s) this.f16693f).f50898a = true;
                ((AbstractC0990u) this.f16694g).n(entry, this.f16691d, (kotlin.collections.m) this.f16695h);
                break;
            default:
                A0.N n = (A0.N) obj;
                O0 o02 = (O0) this.f16694g;
                InterfaceC3475b0 interfaceC3475b0 = ((B.S) this.f16692e).f1069c;
                float f6 = 0.8f;
                float f10 = 1.0f;
                boolean z5 = this.f16691d;
                n.f(!z5 ? ((Number) o02.getValue()).floatValue() : ((Boolean) ((H0) interfaceC3475b0).getValue()).booleanValue() ? 1.0f : 0.8f);
                if (!z5) {
                    f6 = ((Number) o02.getValue()).floatValue();
                } else if (((Boolean) ((H0) interfaceC3475b0).getValue()).booleanValue()) {
                    f6 = 1.0f;
                }
                n.g(f6);
                if (!z5) {
                    f10 = ((Number) ((O0) this.f16695h).getValue()).floatValue();
                } else if (!((Boolean) ((H0) interfaceC3475b0).getValue()).booleanValue()) {
                    f10 = BitmapDescriptorFactory.HUE_RED;
                }
                n.a(f10);
                n.q(((A0.W) ((InterfaceC3475b0) this.f16693f).getValue()).f285a);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0986p(boolean z5, B.S s6, InterfaceC3475b0 interfaceC3475b0, E0 e02, E0 e03) {
        super(1);
        this.f16691d = z5;
        this.f16692e = s6;
        this.f16693f = interfaceC3475b0;
        this.f16694g = e02;
        this.f16695h = e03;
    }
}
