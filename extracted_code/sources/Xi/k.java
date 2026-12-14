package xi;

import io.ktor.utils.io.InterfaceC3796t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final /* synthetic */ class k implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57598a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3796t f57599b;

    public /* synthetic */ k(InterfaceC3796t interfaceC3796t, int i10) {
        this.f57598a = i10;
        this.f57599b = interfaceC3796t;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ci.c replaceResponse = (Ci.c) obj;
        switch (this.f57598a) {
            case 0:
                Intrinsics.d(replaceResponse, "$this$replaceResponse");
                break;
        }
        return this.f57599b;
    }
}
