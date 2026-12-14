package J9;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* renamed from: J9.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0535b implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8288a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P8.a f8289b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f8290c;

    public /* synthetic */ C0535b(P8.a aVar, v vVar, int i10) {
        this.f8288a = i10;
        this.f8289b = aVar;
        this.f8290c = vVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC4845c viewModel = (AbstractC4845c) obj;
        switch (this.f8288a) {
            case 0:
                Intrinsics.d(viewModel, "$this$viewModel");
                break;
            default:
                Intrinsics.d(viewModel, "$this$viewModel");
                break;
        }
        return new t(this.f8289b, this.f8290c);
    }
}
