package al;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;

/* loaded from: classes.dex */
public final /* synthetic */ class q implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20090a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0 f20091b;

    public /* synthetic */ q(int i10, Function0 function0) {
        this.f20090a = i10;
        this.f20091b = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object it) {
        switch (this.f20090a) {
            case 0:
                Intrinsics.d(it, "it");
                break;
            default:
                Intrinsics.d((InterfaceC4643a) it, "it");
                break;
        }
        return this.f20091b.invoke();
    }
}
