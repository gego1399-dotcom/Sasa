package Uj;

import ak.InterfaceC1166J;
import ak.InterfaceC1184c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class r extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1184c f16371c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f16372d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(int i10, InterfaceC1184c interfaceC1184c) {
        super(0);
        this.f16371c = interfaceC1184c;
        this.f16372d = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj = this.f16371c.o0().get(this.f16372d);
        Intrinsics.c(obj, "descriptor.valueParameters[i]");
        return (InterfaceC1166J) obj;
    }
}
