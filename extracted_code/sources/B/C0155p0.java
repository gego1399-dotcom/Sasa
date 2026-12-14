package B;

import T0.C0929t0;
import android.content.Context;
import com.deliveryhero.adtechsdk.presentation.AdViewabilityBoundaryKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: B.p0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0155p0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1247a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f1248b;

    public /* synthetic */ C0155p0(int i10, Function2 function2) {
        this.f1247a = i10;
        this.f1248b = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0929t0 AdViewabilityBoundary$lambda$2$lambda$1;
        switch (this.f1247a) {
            case 0:
                Q0 q02 = AbstractC0130d.f1155j;
                C0146l c0146l = (C0146l) obj;
                this.f1248b.invoke(((h0.H0) c0146l.f1223e).getValue(), q02.f1067b.invoke(c0146l.f1224f));
                return Unit.INSTANCE;
            default:
                AdViewabilityBoundary$lambda$2$lambda$1 = AdViewabilityBoundaryKt.AdViewabilityBoundary$lambda$2$lambda$1(this.f1248b, (Context) obj);
                return AdViewabilityBoundary$lambda$2$lambda$1;
        }
    }
}
