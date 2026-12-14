package ci;

import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformEventHandler;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKLoggerApi;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ug.C4946s;

/* renamed from: ci.y, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C1657y implements Sh.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24079a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f24080b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24081c;

    public /* synthetic */ C1657y(Function1 function1, String str, int i10) {
        this.f24079a = i10;
        this.f24080b = function1;
        this.f24081c = str;
    }

    @Override // Sh.c
    public final void k(Object obj) {
        int i10 = this.f24079a;
        String channelName = this.f24081c;
        Function1 function1 = this.f24080b;
        switch (i10) {
            case 0:
                if (!(obj instanceof List)) {
                    Result.Companion companion = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C1628i("channel-error", A.B.m("Unable to establish connection on channel: '", channelName, "'."), "")))));
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        Result.Companion companion2 = Result.INSTANCE;
                        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion3 = Result.INSTANCE;
                        Object obj2 = list.get(0);
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C1628i((String) obj2, (String) obj3, (String) list.get(2))))));
                        break;
                    }
                }
            case 1:
                AdPlayerPlatformEventHandler.handleEvent$lambda$0(function1, channelName, obj);
                break;
            case 2:
                AdtechSDKLoggerApi.error$lambda$2(function1, channelName, obj);
                break;
            case 3:
                AdtechSDKLoggerApi.debug$lambda$0(function1, channelName, obj);
                break;
            case 4:
                AdtechSDKLoggerApi.info$lambda$1(function1, channelName, obj);
                break;
            case 5:
                if (!(obj instanceof List)) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", A.B.m("Unable to establish connection on channel: '", channelName, "'."), "")))));
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        Result.Companion companion5 = Result.INSTANCE;
                        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion6 = Result.INSTANCE;
                        Object obj4 = list2.get(0);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj4, (String) obj5, (String) list2.get(2))))));
                        break;
                    }
                }
            case 6:
                if (!(obj instanceof List)) {
                    Result.Companion companion7 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", A.B.m("Unable to establish connection on channel: '", channelName, "'."), "")))));
                    break;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() <= 1) {
                        Result.Companion companion8 = Result.INSTANCE;
                        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion9 = Result.INSTANCE;
                        Object obj6 = list3.get(0);
                        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj6, (String) obj7, (String) list3.get(2))))));
                        break;
                    }
                }
            default:
                if (!(obj instanceof List)) {
                    Result.Companion companion10 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", A.B.m("Unable to establish connection on channel: '", channelName, "'."), "")))));
                    break;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        Result.Companion companion11 = Result.INSTANCE;
                        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion12 = Result.INSTANCE;
                        Object obj8 = list4.get(0);
                        Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list4.get(1);
                        Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.String");
                        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj8, (String) obj9, (String) list4.get(2))))));
                        break;
                    }
                }
        }
    }
}
