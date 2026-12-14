package Mk;

import Qk.AbstractC0744z;
import ak.InterfaceC1191j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import uk.G;

/* loaded from: classes4.dex */
public final class q extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10409c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f10410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ G f10411e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ok.r f10412f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(s sVar, G g8, Ok.r rVar, int i10) {
        super(0);
        this.f10409c = i10;
        this.f10410d = sVar;
        this.f10411e = g8;
        this.f10412f = rVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f10409c) {
            case 0:
                s sVar = this.f10410d;
                B9.g gVar = sVar.f10419a;
                v a2 = sVar.a((InterfaceC1191j) gVar.f1730d);
                Intrinsics.checkNotNull(a2);
                InterfaceC0601a interfaceC0601a = ((i) gVar.f1728b).f10376e;
                AbstractC0744z returnType = this.f10412f.getReturnType();
                Intrinsics.c(returnType, "property.returnType");
                return (Ek.g) interfaceC0601a.w(a2, this.f10411e, returnType);
            case 1:
                s sVar2 = this.f10410d;
                Pk.l lVar = ((i) sVar2.f10419a.f1728b).f10372a;
                q qVar = new q(sVar2, this.f10411e, this.f10412f, 0);
                lVar.getClass();
                return new Pk.h(lVar, qVar);
            case 2:
                s sVar3 = this.f10410d;
                B9.g gVar2 = sVar3.f10419a;
                v a10 = sVar3.a((InterfaceC1191j) gVar2.f1730d);
                Intrinsics.checkNotNull(a10);
                InterfaceC0601a interfaceC0601a2 = ((i) gVar2.f1728b).f10376e;
                AbstractC0744z returnType2 = this.f10412f.getReturnType();
                Intrinsics.c(returnType2, "property.returnType");
                return (Ek.g) interfaceC0601a2.c(a10, this.f10411e, returnType2);
            default:
                s sVar4 = this.f10410d;
                Pk.l lVar2 = ((i) sVar4.f10419a.f1728b).f10372a;
                q qVar2 = new q(sVar4, this.f10411e, this.f10412f, 2);
                lVar2.getClass();
                return new Pk.h(lVar2, qVar2);
        }
    }
}
