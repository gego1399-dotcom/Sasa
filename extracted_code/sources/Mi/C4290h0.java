package mi;

import B.C0164u0;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mi.h0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C4290h0 implements Sh.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52030a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0164u0 f52031b;

    public /* synthetic */ C4290h0(C0164u0 c0164u0, int i10) {
        this.f52030a = i10;
        this.f52031b = c0164u0;
    }

    @Override // Sh.c
    public final void k(Object obj) {
        int i10 = this.f52030a;
        C0164u0 c0164u0 = this.f52031b;
        switch (i10) {
            case 0:
                if (!(obj instanceof List)) {
                    Result.Companion companion = Result.INSTANCE;
                    c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt'.", "")))));
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl((String) list.get(0))));
                        break;
                    } else {
                        Result.Companion companion2 = Result.INSTANCE;
                        Object obj2 = list.get(0);
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                        c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj2, (String) obj3, (String) list.get(2))))));
                        break;
                    }
                }
            case 1:
                if (!(obj instanceof List)) {
                    Result.Companion companion3 = Result.INSTANCE;
                    c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert'.", "")))));
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        Result.Companion companion4 = Result.INSTANCE;
                        c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion5 = Result.INSTANCE;
                        Object obj4 = list2.get(0);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                        c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj4, (String) obj5, (String) list2.get(2))))));
                        break;
                    }
                }
            case 2:
                if (!(obj instanceof List)) {
                    Result.Companion companion6 = Result.INSTANCE;
                    c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser'.", "")))));
                    break;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() <= 1) {
                        if (list3.get(0) != null) {
                            Object obj6 = list3.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl((List) obj6)));
                            break;
                        } else {
                            Result.Companion companion7 = Result.INSTANCE;
                            c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("null-error", "Flutter api returned null value for non-null return value.", "")))));
                            break;
                        }
                    } else {
                        Result.Companion companion8 = Result.INSTANCE;
                        Object obj7 = list3.get(0);
                        Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                        Object obj8 = list3.get(1);
                        Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                        c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj7, (String) obj8, (String) list3.get(2))))));
                        break;
                    }
                }
            default:
                if (!(obj instanceof List)) {
                    Result.Companion companion9 = Result.INSTANCE;
                    c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm'.", "")))));
                    break;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        if (list4.get(0) != null) {
                            Object obj9 = list4.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl((Boolean) obj9)));
                            break;
                        } else {
                            Result.Companion companion10 = Result.INSTANCE;
                            c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("null-error", "Flutter api returned null value for non-null return value.", "")))));
                            break;
                        }
                    } else {
                        Result.Companion companion11 = Result.INSTANCE;
                        Object obj10 = list4.get(0);
                        Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = list4.get(1);
                        Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.String");
                        c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj10, (String) obj11, (String) list4.get(2))))));
                        break;
                    }
                }
        }
    }
}
