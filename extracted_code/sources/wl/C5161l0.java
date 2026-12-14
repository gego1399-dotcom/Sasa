package wl;

import h1.AbstractC3533l;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: wl.l0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C5161l0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57229a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f57230b;

    public /* synthetic */ C5161l0(int i10, Object obj) {
        this.f57229a = i10;
        this.f57230b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlinx.serialization.descriptors.SerialDescriptor] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f57229a) {
            case 0:
                int intValue = ((Integer) obj).intValue();
                StringBuilder sb2 = new StringBuilder();
                ?? r12 = this.f57230b;
                sb2.append(r12.e(intValue));
                sb2.append(": ");
                sb2.append(r12.g(intValue).h());
                return sb2.toString();
            default:
                Result result = (Result) obj;
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "CustomViewCallback", this.f57230b);
                }
                return Unit.INSTANCE;
        }
    }
}
