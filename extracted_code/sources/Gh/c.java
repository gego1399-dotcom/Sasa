package gh;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final /* synthetic */ class c implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45361a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f45362b;

    public /* synthetic */ c(io.flutter.plugin.common.a aVar, int i10) {
        this.f45361a = i10;
        this.f45362b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f45361a) {
            case 0:
                io.flutter.plugin.common.a aVar = this.f45362b;
                List urls = (List) obj;
                Intrinsics.d(urls, "urls");
                try {
                    aVar.error("transactionFailure", "Failed to complete the payment", urls);
                } catch (Exception unused) {
                }
                break;
            case 1:
                io.flutter.plugin.common.a aVar2 = this.f45362b;
                List urls2 = (List) obj;
                Intrinsics.d(urls2, "urls");
                try {
                    aVar2.success(urls2);
                } catch (Exception unused2) {
                }
                break;
            case 2:
                io.flutter.plugin.common.a aVar3 = this.f45362b;
                List urls3 = (List) obj;
                Intrinsics.d(urls3, "urls");
                try {
                    aVar3.error("closeByUserInteraction", "User canceled payment authorization", urls3);
                } catch (Exception unused3) {
                }
                break;
            default:
                this.f45362b.success((String) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
