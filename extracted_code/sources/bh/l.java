package bh;

import A.B;
import Na.InterfaceC0620p;
import ci.C1628i;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.E;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.Sentry;
import io.sentry.SentryOptions;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.flutter.SentryFlutterPlugin;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import tc.InterfaceC4873i;
import ug.C4946s;
import ug.v0;

/* loaded from: classes4.dex */
public final /* synthetic */ class l implements Sh.c, InterfaceC4873i, Sentry.OptionsConfiguration, ScopeCallback, InterfaceC0620p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23150a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f23151b;

    public /* synthetic */ l(String str, int i10) {
        this.f23150a = i10;
        this.f23151b = str;
    }

    @Override // io.sentry.Sentry.OptionsConfiguration
    public void configure(SentryOptions sentryOptions) {
        sentryOptions.setDsn(this.f23151b);
    }

    @Override // Na.InterfaceC0620p
    public void e(boolean z5) {
        String str = this.f23151b;
        int i10 = ya.i.f58423a;
        if (z5) {
            try {
                Ta.a aVar = new Ta.a(str);
                if (aVar.f15720b == null || aVar.f15721c == null) {
                    return;
                }
                A2.k.e0(aVar.f15719a, aVar.toString());
            } catch (Exception unused) {
            }
        }
    }

    @Override // Sh.c
    public void k(Object obj) {
        int i10 = this.f23150a;
        String channelName = this.f23151b;
        switch (i10) {
            case 0:
                if (!(obj instanceof List)) {
                    Result.Companion companion = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new h("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""))));
                    Unit unit = Unit.INSTANCE;
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion3 = Result.INSTANCE;
                        Object obj2 = list.get(0);
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                        Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new h((String) obj2, (String) obj3, (String) list.get(2)))));
                        Unit unit2 = Unit.INSTANCE;
                        break;
                    }
                }
            case 1:
                if (!(obj instanceof List)) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit3 = Unit.INSTANCE;
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        Result.Companion companion5 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion6 = Result.INSTANCE;
                        Object obj4 = list2.get(0);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj4, (String) obj5, (String) list2.get(2)));
                        Unit unit4 = Unit.INSTANCE;
                        break;
                    }
                }
            case 2:
                if (!(obj instanceof List)) {
                    Result.Companion companion7 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit5 = Unit.INSTANCE;
                    break;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() <= 1) {
                        Result.Companion companion8 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion9 = Result.INSTANCE;
                        Object obj6 = list3.get(0);
                        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj6, (String) obj7, (String) list3.get(2)));
                        Unit unit6 = Unit.INSTANCE;
                        break;
                    }
                }
            case 3:
                if (!(obj instanceof List)) {
                    Result.Companion companion10 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit7 = Unit.INSTANCE;
                    break;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        Result.Companion companion11 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion12 = Result.INSTANCE;
                        Object obj8 = list4.get(0);
                        Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list4.get(1);
                        Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj8, (String) obj9, (String) list4.get(2)));
                        Unit unit8 = Unit.INSTANCE;
                        break;
                    }
                }
            case 4:
                if (!(obj instanceof List)) {
                    Result.Companion companion13 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit9 = Unit.INSTANCE;
                    break;
                } else {
                    List list5 = (List) obj;
                    if (list5.size() <= 1) {
                        Result.Companion companion14 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion15 = Result.INSTANCE;
                        Object obj10 = list5.get(0);
                        Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = list5.get(1);
                        Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj10, (String) obj11, (String) list5.get(2)));
                        Unit unit10 = Unit.INSTANCE;
                        break;
                    }
                }
            case 5:
                if (!(obj instanceof List)) {
                    Result.Companion companion16 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit11 = Unit.INSTANCE;
                    break;
                } else {
                    List list6 = (List) obj;
                    if (list6.size() <= 1) {
                        Result.Companion companion17 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion18 = Result.INSTANCE;
                        Object obj12 = list6.get(0);
                        Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = list6.get(1);
                        Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj12, (String) obj13, (String) list6.get(2)));
                        Unit unit12 = Unit.INSTANCE;
                        break;
                    }
                }
            case 6:
                if (!(obj instanceof List)) {
                    Result.Companion companion19 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit13 = Unit.INSTANCE;
                    break;
                } else {
                    List list7 = (List) obj;
                    if (list7.size() <= 1) {
                        Result.Companion companion20 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion21 = Result.INSTANCE;
                        Object obj14 = list7.get(0);
                        Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                        Object obj15 = list7.get(1);
                        Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj14, (String) obj15, (String) list7.get(2)));
                        Unit unit14 = Unit.INSTANCE;
                        break;
                    }
                }
            case 7:
                if (!(obj instanceof List)) {
                    Result.Companion companion22 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit15 = Unit.INSTANCE;
                    break;
                } else {
                    List list8 = (List) obj;
                    if (list8.size() <= 1) {
                        Result.Companion companion23 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion24 = Result.INSTANCE;
                        Object obj16 = list8.get(0);
                        Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                        Object obj17 = list8.get(1);
                        Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj16, (String) obj17, (String) list8.get(2)));
                        Unit unit16 = Unit.INSTANCE;
                        break;
                    }
                }
            case 8:
                if (!(obj instanceof List)) {
                    Result.Companion companion25 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit17 = Unit.INSTANCE;
                    break;
                } else {
                    List list9 = (List) obj;
                    if (list9.size() <= 1) {
                        Result.Companion companion26 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion27 = Result.INSTANCE;
                        Object obj18 = list9.get(0);
                        Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.String");
                        Object obj19 = list9.get(1);
                        Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj18, (String) obj19, (String) list9.get(2)));
                        Unit unit18 = Unit.INSTANCE;
                        break;
                    }
                }
            case 9:
                if (!(obj instanceof List)) {
                    Result.Companion companion28 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit19 = Unit.INSTANCE;
                    break;
                } else {
                    List list10 = (List) obj;
                    if (list10.size() <= 1) {
                        Result.Companion companion29 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion30 = Result.INSTANCE;
                        Object obj20 = list10.get(0);
                        Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.String");
                        Object obj21 = list10.get(1);
                        Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj20, (String) obj21, (String) list10.get(2)));
                        Unit unit20 = Unit.INSTANCE;
                        break;
                    }
                }
            case 10:
                if (!(obj instanceof List)) {
                    Result.Companion companion31 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit21 = Unit.INSTANCE;
                    break;
                } else {
                    List list11 = (List) obj;
                    if (list11.size() <= 1) {
                        Result.Companion companion32 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion33 = Result.INSTANCE;
                        Object obj22 = list11.get(0);
                        Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.String");
                        Object obj23 = list11.get(1);
                        Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj22, (String) obj23, (String) list11.get(2)));
                        Unit unit22 = Unit.INSTANCE;
                        break;
                    }
                }
            case 11:
                if (!(obj instanceof List)) {
                    Result.Companion companion34 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit23 = Unit.INSTANCE;
                    break;
                } else {
                    List list12 = (List) obj;
                    if (list12.size() <= 1) {
                        Result.Companion companion35 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion36 = Result.INSTANCE;
                        Object obj24 = list12.get(0);
                        Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.String");
                        Object obj25 = list12.get(1);
                        Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj24, (String) obj25, (String) list12.get(2)));
                        Unit unit24 = Unit.INSTANCE;
                        break;
                    }
                }
            case 12:
                if (!(obj instanceof List)) {
                    Result.Companion companion37 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit25 = Unit.INSTANCE;
                    break;
                } else {
                    List list13 = (List) obj;
                    if (list13.size() <= 1) {
                        Result.Companion companion38 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion39 = Result.INSTANCE;
                        Object obj26 = list13.get(0);
                        Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                        Object obj27 = list13.get(1);
                        Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj26, (String) obj27, (String) list13.get(2)));
                        Unit unit26 = Unit.INSTANCE;
                        break;
                    }
                }
            case 13:
                if (!(obj instanceof List)) {
                    Result.Companion companion40 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit27 = Unit.INSTANCE;
                    break;
                } else {
                    List list14 = (List) obj;
                    if (list14.size() <= 1) {
                        Result.Companion companion41 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion42 = Result.INSTANCE;
                        Object obj28 = list14.get(0);
                        Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.String");
                        Object obj29 = list14.get(1);
                        Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj28, (String) obj29, (String) list14.get(2)));
                        Unit unit28 = Unit.INSTANCE;
                        break;
                    }
                }
            case 14:
                if (!(obj instanceof List)) {
                    Result.Companion companion43 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Re.j.s(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""));
                    Unit unit29 = Unit.INSTANCE;
                    break;
                } else {
                    List list15 = (List) obj;
                    if (list15.size() <= 1) {
                        Result.Companion companion44 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion45 = Result.INSTANCE;
                        Object obj30 = list15.get(0);
                        Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                        Object obj31 = list15.get(1);
                        Intrinsics.b(obj31, "null cannot be cast to non-null type kotlin.String");
                        Re.j.s(new C1628i((String) obj30, (String) obj31, (String) list15.get(2)));
                        Unit unit30 = Unit.INSTANCE;
                        break;
                    }
                }
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            default:
                if (!(obj instanceof List)) {
                    Result.Companion companion46 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""))));
                    Unit unit31 = Unit.INSTANCE;
                    break;
                } else {
                    List list16 = (List) obj;
                    if (list16.size() <= 1) {
                        Result.Companion companion47 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion48 = Result.INSTANCE;
                        Object obj32 = list16.get(0);
                        Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                        Object obj33 = list16.get(1);
                        Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.String");
                        Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj32, (String) obj33, (String) list16.get(2)))));
                        Unit unit32 = Unit.INSTANCE;
                        break;
                    }
                }
            case 20:
                if (!(obj instanceof List)) {
                    Result.Companion companion49 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""))));
                    int i11 = v0.f55782F;
                    Unit unit33 = Unit.INSTANCE;
                    break;
                } else {
                    List list17 = (List) obj;
                    if (list17.size() <= 1) {
                        Result.Companion companion50 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i12 = v0.f55782F;
                        break;
                    } else {
                        Result.Companion companion51 = Result.INSTANCE;
                        Object obj34 = list17.get(0);
                        Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                        Object obj35 = list17.get(1);
                        Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                        Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj34, (String) obj35, (String) list17.get(2)))));
                        int i13 = v0.f55782F;
                        Unit unit34 = Unit.INSTANCE;
                        break;
                    }
                }
            case 21:
                if (!(obj instanceof List)) {
                    Result.Companion companion52 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""))));
                    Unit unit35 = Unit.INSTANCE;
                    break;
                } else {
                    List list18 = (List) obj;
                    if (list18.size() <= 1) {
                        Result.Companion companion53 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion54 = Result.INSTANCE;
                        Object obj36 = list18.get(0);
                        Intrinsics.b(obj36, "null cannot be cast to non-null type kotlin.String");
                        Object obj37 = list18.get(1);
                        Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                        Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj36, (String) obj37, (String) list18.get(2)))));
                        Unit unit36 = Unit.INSTANCE;
                        break;
                    }
                }
            case 22:
                if (!(obj instanceof List)) {
                    Result.Companion companion55 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""))));
                    Unit unit37 = Unit.INSTANCE;
                    break;
                } else {
                    List list19 = (List) obj;
                    if (list19.size() <= 1) {
                        Result.Companion companion56 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion57 = Result.INSTANCE;
                        Object obj38 = list19.get(0);
                        Intrinsics.b(obj38, "null cannot be cast to non-null type kotlin.String");
                        Object obj39 = list19.get(1);
                        Intrinsics.b(obj39, "null cannot be cast to non-null type kotlin.String");
                        Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj38, (String) obj39, (String) list19.get(2)))));
                        Unit unit38 = Unit.INSTANCE;
                        break;
                    }
                }
            case 23:
                if (!(obj instanceof List)) {
                    Result.Companion companion58 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""))));
                    int i14 = v0.f55782F;
                    Unit unit39 = Unit.INSTANCE;
                    break;
                } else {
                    List list20 = (List) obj;
                    if (list20.size() <= 1) {
                        Result.Companion companion59 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i15 = v0.f55782F;
                        break;
                    } else {
                        Result.Companion companion60 = Result.INSTANCE;
                        Object obj40 = list20.get(0);
                        Intrinsics.b(obj40, "null cannot be cast to non-null type kotlin.String");
                        Object obj41 = list20.get(1);
                        Intrinsics.b(obj41, "null cannot be cast to non-null type kotlin.String");
                        Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj40, (String) obj41, (String) list20.get(2)))));
                        int i16 = v0.f55782F;
                        Unit unit40 = Unit.INSTANCE;
                        break;
                    }
                }
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                if (!(obj instanceof List)) {
                    Result.Companion companion61 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""))));
                    Unit unit41 = Unit.INSTANCE;
                    break;
                } else {
                    List list21 = (List) obj;
                    if (list21.size() <= 1) {
                        Result.Companion companion62 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion63 = Result.INSTANCE;
                        Object obj42 = list21.get(0);
                        Intrinsics.b(obj42, "null cannot be cast to non-null type kotlin.String");
                        Object obj43 = list21.get(1);
                        Intrinsics.b(obj43, "null cannot be cast to non-null type kotlin.String");
                        Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj42, (String) obj43, (String) list21.get(2)))));
                        Unit unit42 = Unit.INSTANCE;
                        break;
                    }
                }
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                if (!(obj instanceof List)) {
                    Result.Companion companion64 = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), ""))));
                    Unit unit43 = Unit.INSTANCE;
                    break;
                } else {
                    List list22 = (List) obj;
                    if (list22.size() <= 1) {
                        Result.Companion companion65 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion66 = Result.INSTANCE;
                        Object obj44 = list22.get(0);
                        Intrinsics.b(obj44, "null cannot be cast to non-null type kotlin.String");
                        Object obj45 = list22.get(1);
                        Intrinsics.b(obj45, "null cannot be cast to non-null type kotlin.String");
                        Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj44, (String) obj45, (String) list22.get(2)))));
                        Unit unit44 = Unit.INSTANCE;
                        break;
                    }
                }
        }
    }

    @Override // tc.InterfaceC4873i
    public Task r(Object obj) {
        Task lambda$subscribeToTopic$10;
        Task lambda$unsubscribeFromTopic$11;
        switch (this.f23150a) {
            case 15:
                lambda$subscribeToTopic$10 = FirebaseMessaging.lambda$subscribeToTopic$10(this.f23151b, (E) obj);
                return lambda$subscribeToTopic$10;
            default:
                lambda$unsubscribeFromTopic$11 = FirebaseMessaging.lambda$unsubscribeFromTopic$11(this.f23151b, (E) obj);
                return lambda$unsubscribeFromTopic$11;
        }
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        int i10 = this.f23150a;
        String str = this.f23151b;
        switch (i10) {
            case 18:
                int i11 = ActivityLifecycleIntegration.f48086w;
                iScope.setScreen(str);
                break;
            default:
                SentryFlutterPlugin.Companion.removeContext$lambda$4(str, iScope);
                break;
        }
    }

    public /* synthetic */ l(Function1 function1, String str, int i10) {
        this.f23150a = i10;
        this.f23151b = str;
    }
}
