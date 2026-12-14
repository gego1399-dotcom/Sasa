package io.sentry.android.replay.capture;

import P.C0655c;
import Rj.x;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import io.sentry.IScope;
import io.sentry.PropagationContext;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.SentryId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.s;
import kotlin.text.StringsKt;
import mi.C4275a;
import mi.C4285f;
import wl.C5161l0;

/* loaded from: classes4.dex */
public final /* synthetic */ class i implements ScopeCallback, Scope.IWithPropagationContext, Sh.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48801a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f48802b;

    public /* synthetic */ i(int i10, Object obj) {
        this.f48801a = i10;
        this.f48802b = obj;
    }

    @Override // io.sentry.Scope.IWithPropagationContext
    public void accept(PropagationContext propagationContext) {
        ((IScope) this.f48802b).setPropagationContext(new PropagationContext());
    }

    @Override // Sh.c
    public void k(Object obj) {
        int i10 = this.f48801a;
        Object obj2 = this.f48802b;
        switch (i10) {
            case 4:
                C0655c c0655c = (C0655c) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion = Result.INSTANCE;
                    c0655c.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference'.", "")))));
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        Result.Companion companion2 = Result.INSTANCE;
                        c0655c.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion3 = Result.INSTANCE;
                        Object obj3 = list.get(0);
                        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                        Object obj4 = list.get(1);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                        c0655c.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj3, (String) obj4, (String) list.get(2))))));
                        break;
                    }
                }
            case 5:
                C4285f c4285f = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion4 = Result.INSTANCE;
                    c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        Result.Companion companion5 = Result.INSTANCE;
                        c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion6 = Result.INSTANCE;
                        Object obj5 = list2.get(0);
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                        Object obj6 = list2.get(1);
                        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                        c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj5, (String) obj6, (String) list2.get(2))))));
                        break;
                    }
                }
            case 6:
                C4285f c4285f2 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion7 = Result.INSTANCE;
                    c4285f2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() <= 1) {
                        Result.Companion companion8 = Result.INSTANCE;
                        c4285f2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion9 = Result.INSTANCE;
                        Object obj7 = list3.get(0);
                        Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                        Object obj8 = list3.get(1);
                        Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                        c4285f2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj7, (String) obj8, (String) list3.get(2))))));
                        break;
                    }
                }
            case 7:
                C4285f c4285f3 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion10 = Result.INSTANCE;
                    c4285f3.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        Result.Companion companion11 = Result.INSTANCE;
                        c4285f3.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion12 = Result.INSTANCE;
                        Object obj9 = list4.get(0);
                        Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.String");
                        Object obj10 = list4.get(1);
                        Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                        c4285f3.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj9, (String) obj10, (String) list4.get(2))))));
                        break;
                    }
                }
            case 8:
                C4285f c4285f4 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion13 = Result.INSTANCE;
                    c4285f4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list5 = (List) obj;
                    if (list5.size() <= 1) {
                        Result.Companion companion14 = Result.INSTANCE;
                        c4285f4.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion15 = Result.INSTANCE;
                        Object obj11 = list5.get(0);
                        Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.String");
                        Object obj12 = list5.get(1);
                        Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                        c4285f4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj11, (String) obj12, (String) list5.get(2))))));
                        break;
                    }
                }
            case 9:
                C4285f c4285f5 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion16 = Result.INSTANCE;
                    c4285f5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list6 = (List) obj;
                    if (list6.size() <= 1) {
                        Result.Companion companion17 = Result.INSTANCE;
                        c4285f5.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion18 = Result.INSTANCE;
                        Object obj13 = list6.get(0);
                        Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.String");
                        Object obj14 = list6.get(1);
                        Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                        c4285f5.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj13, (String) obj14, (String) list6.get(2))))));
                        break;
                    }
                }
            case 10:
                C5161l0 c5161l0 = (C5161l0) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion19 = Result.INSTANCE;
                    c5161l0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list7 = (List) obj;
                    if (list7.size() <= 1) {
                        Result.Companion companion20 = Result.INSTANCE;
                        c5161l0.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion21 = Result.INSTANCE;
                        Object obj15 = list7.get(0);
                        Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.String");
                        Object obj16 = list7.get(1);
                        Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                        c5161l0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj15, (String) obj16, (String) list7.get(2))))));
                        break;
                    }
                }
            case 11:
                C4285f c4285f6 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion22 = Result.INSTANCE;
                    c4285f6.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list8 = (List) obj;
                    if (list8.size() <= 1) {
                        Result.Companion companion23 = Result.INSTANCE;
                        c4285f6.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion24 = Result.INSTANCE;
                        Object obj17 = list8.get(0);
                        Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.String");
                        Object obj18 = list8.get(1);
                        Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.String");
                        c4285f6.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj17, (String) obj18, (String) list8.get(2))))));
                        break;
                    }
                }
            case 12:
                C4285f c4285f7 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion25 = Result.INSTANCE;
                    c4285f7.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list9 = (List) obj;
                    if (list9.size() <= 1) {
                        Result.Companion companion26 = Result.INSTANCE;
                        c4285f7.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion27 = Result.INSTANCE;
                        Object obj19 = list9.get(0);
                        Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                        Object obj20 = list9.get(1);
                        Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.String");
                        c4285f7.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj19, (String) obj20, (String) list9.get(2))))));
                        break;
                    }
                }
            case 13:
                C4285f c4285f8 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion28 = Result.INSTANCE;
                    c4285f8.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list10 = (List) obj;
                    if (list10.size() <= 1) {
                        Result.Companion companion29 = Result.INSTANCE;
                        c4285f8.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion30 = Result.INSTANCE;
                        Object obj21 = list10.get(0);
                        Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                        Object obj22 = list10.get(1);
                        Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.String");
                        c4285f8.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj21, (String) obj22, (String) list10.get(2))))));
                        break;
                    }
                }
            case 14:
                C4285f c4285f9 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion31 = Result.INSTANCE;
                    c4285f9.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list11 = (List) obj;
                    if (list11.size() <= 1) {
                        Result.Companion companion32 = Result.INSTANCE;
                        c4285f9.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion33 = Result.INSTANCE;
                        Object obj23 = list11.get(0);
                        Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.String");
                        Object obj24 = list11.get(1);
                        Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.String");
                        c4285f9.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj23, (String) obj24, (String) list11.get(2))))));
                        break;
                    }
                }
            case 15:
                C4285f c4285f10 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion34 = Result.INSTANCE;
                    c4285f10.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list12 = (List) obj;
                    if (list12.size() <= 1) {
                        Result.Companion companion35 = Result.INSTANCE;
                        c4285f10.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion36 = Result.INSTANCE;
                        Object obj25 = list12.get(0);
                        Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.String");
                        Object obj26 = list12.get(1);
                        Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                        c4285f10.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj25, (String) obj26, (String) list12.get(2))))));
                        break;
                    }
                }
            case 16:
                C4285f c4285f11 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion37 = Result.INSTANCE;
                    c4285f11.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list13 = (List) obj;
                    if (list13.size() <= 1) {
                        Result.Companion companion38 = Result.INSTANCE;
                        c4285f11.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion39 = Result.INSTANCE;
                        Object obj27 = list13.get(0);
                        Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                        Object obj28 = list13.get(1);
                        Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.String");
                        c4285f11.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj27, (String) obj28, (String) list13.get(2))))));
                        break;
                    }
                }
            case 17:
                C4285f c4285f12 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion40 = Result.INSTANCE;
                    c4285f12.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list14 = (List) obj;
                    if (list14.size() <= 1) {
                        Result.Companion companion41 = Result.INSTANCE;
                        c4285f12.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion42 = Result.INSTANCE;
                        Object obj29 = list14.get(0);
                        Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                        Object obj30 = list14.get(1);
                        Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                        c4285f12.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj29, (String) obj30, (String) list14.get(2))))));
                        break;
                    }
                }
            case 18:
                C4285f c4285f13 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion43 = Result.INSTANCE;
                    c4285f13.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list15 = (List) obj;
                    if (list15.size() <= 1) {
                        Result.Companion companion44 = Result.INSTANCE;
                        c4285f13.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion45 = Result.INSTANCE;
                        Object obj31 = list15.get(0);
                        Intrinsics.b(obj31, "null cannot be cast to non-null type kotlin.String");
                        Object obj32 = list15.get(1);
                        Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                        c4285f13.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj31, (String) obj32, (String) list15.get(2))))));
                        break;
                    }
                }
            case 19:
                C4285f c4285f14 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion46 = Result.INSTANCE;
                    c4285f14.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list16 = (List) obj;
                    if (list16.size() <= 1) {
                        Result.Companion companion47 = Result.INSTANCE;
                        c4285f14.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion48 = Result.INSTANCE;
                        Object obj33 = list16.get(0);
                        Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.String");
                        Object obj34 = list16.get(1);
                        Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                        c4285f14.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj33, (String) obj34, (String) list16.get(2))))));
                        break;
                    }
                }
            case 20:
                C4285f c4285f15 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion49 = Result.INSTANCE;
                    c4285f15.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list17 = (List) obj;
                    if (list17.size() <= 1) {
                        Result.Companion companion50 = Result.INSTANCE;
                        c4285f15.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion51 = Result.INSTANCE;
                        Object obj35 = list17.get(0);
                        Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                        Object obj36 = list17.get(1);
                        Intrinsics.b(obj36, "null cannot be cast to non-null type kotlin.String");
                        c4285f15.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj35, (String) obj36, (String) list17.get(2))))));
                        break;
                    }
                }
            case 21:
                C4285f c4285f16 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion52 = Result.INSTANCE;
                    c4285f16.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list18 = (List) obj;
                    if (list18.size() <= 1) {
                        Result.Companion companion53 = Result.INSTANCE;
                        c4285f16.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion54 = Result.INSTANCE;
                        Object obj37 = list18.get(0);
                        Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                        Object obj38 = list18.get(1);
                        Intrinsics.b(obj38, "null cannot be cast to non-null type kotlin.String");
                        c4285f16.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj37, (String) obj38, (String) list18.get(2))))));
                        break;
                    }
                }
            case 22:
                C4285f c4285f17 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion55 = Result.INSTANCE;
                    c4285f17.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list19 = (List) obj;
                    if (list19.size() <= 1) {
                        Result.Companion companion56 = Result.INSTANCE;
                        c4285f17.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion57 = Result.INSTANCE;
                        Object obj39 = list19.get(0);
                        Intrinsics.b(obj39, "null cannot be cast to non-null type kotlin.String");
                        Object obj40 = list19.get(1);
                        Intrinsics.b(obj40, "null cannot be cast to non-null type kotlin.String");
                        c4285f17.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj39, (String) obj40, (String) list19.get(2))))));
                        break;
                    }
                }
            case 23:
                C4285f c4285f18 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion58 = Result.INSTANCE;
                    c4285f18.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceErrorCompat.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list20 = (List) obj;
                    if (list20.size() <= 1) {
                        Result.Companion companion59 = Result.INSTANCE;
                        c4285f18.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion60 = Result.INSTANCE;
                        Object obj41 = list20.get(0);
                        Intrinsics.b(obj41, "null cannot be cast to non-null type kotlin.String");
                        Object obj42 = list20.get(1);
                        Intrinsics.b(obj42, "null cannot be cast to non-null type kotlin.String");
                        c4285f18.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj41, (String) obj42, (String) list20.get(2))))));
                        break;
                    }
                }
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                C4285f c4285f19 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion61 = Result.INSTANCE;
                    c4285f19.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list21 = (List) obj;
                    if (list21.size() <= 1) {
                        Result.Companion companion62 = Result.INSTANCE;
                        c4285f19.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion63 = Result.INSTANCE;
                        Object obj43 = list21.get(0);
                        Intrinsics.b(obj43, "null cannot be cast to non-null type kotlin.String");
                        Object obj44 = list21.get(1);
                        Intrinsics.b(obj44, "null cannot be cast to non-null type kotlin.String");
                        c4285f19.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj43, (String) obj44, (String) list21.get(2))))));
                        break;
                    }
                }
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                C4285f c4285f20 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion64 = Result.INSTANCE;
                    c4285f20.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list22 = (List) obj;
                    if (list22.size() <= 1) {
                        Result.Companion companion65 = Result.INSTANCE;
                        c4285f20.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion66 = Result.INSTANCE;
                        Object obj45 = list22.get(0);
                        Intrinsics.b(obj45, "null cannot be cast to non-null type kotlin.String");
                        Object obj46 = list22.get(1);
                        Intrinsics.b(obj46, "null cannot be cast to non-null type kotlin.String");
                        c4285f20.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj45, (String) obj46, (String) list22.get(2))))));
                        break;
                    }
                }
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                C4285f c4285f21 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion67 = Result.INSTANCE;
                    c4285f21.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list23 = (List) obj;
                    if (list23.size() <= 1) {
                        Result.Companion companion68 = Result.INSTANCE;
                        c4285f21.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion69 = Result.INSTANCE;
                        Object obj47 = list23.get(0);
                        Intrinsics.b(obj47, "null cannot be cast to non-null type kotlin.String");
                        Object obj48 = list23.get(1);
                        Intrinsics.b(obj48, "null cannot be cast to non-null type kotlin.String");
                        c4285f21.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj47, (String) obj48, (String) list23.get(2))))));
                        break;
                    }
                }
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                C4285f c4285f22 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion70 = Result.INSTANCE;
                    c4285f22.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list24 = (List) obj;
                    if (list24.size() <= 1) {
                        Result.Companion companion71 = Result.INSTANCE;
                        c4285f22.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion72 = Result.INSTANCE;
                        Object obj49 = list24.get(0);
                        Intrinsics.b(obj49, "null cannot be cast to non-null type kotlin.String");
                        Object obj50 = list24.get(1);
                        Intrinsics.b(obj50, "null cannot be cast to non-null type kotlin.String");
                        c4285f22.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj49, (String) obj50, (String) list24.get(2))))));
                        break;
                    }
                }
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                C4285f c4285f23 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion73 = Result.INSTANCE;
                    c4285f23.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list25 = (List) obj;
                    if (list25.size() <= 1) {
                        Result.Companion companion74 = Result.INSTANCE;
                        c4285f23.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion75 = Result.INSTANCE;
                        Object obj51 = list25.get(0);
                        Intrinsics.b(obj51, "null cannot be cast to non-null type kotlin.String");
                        Object obj52 = list25.get(1);
                        Intrinsics.b(obj52, "null cannot be cast to non-null type kotlin.String");
                        c4285f23.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj51, (String) obj52, (String) list25.get(2))))));
                        break;
                    }
                }
            default:
                C4285f c4285f24 = (C4285f) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion76 = Result.INSTANCE;
                    c4285f24.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list26 = (List) obj;
                    if (list26.size() <= 1) {
                        Result.Companion companion77 = Result.INSTANCE;
                        c4285f24.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion78 = Result.INSTANCE;
                        Object obj53 = list26.get(0);
                        Intrinsics.b(obj53, "null cannot be cast to non-null type kotlin.String");
                        Object obj54 = list26.get(1);
                        Intrinsics.b(obj54, "null cannot be cast to non-null type kotlin.String");
                        c4285f24.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj53, (String) obj54, (String) list26.get(2))))));
                        break;
                    }
                }
        }
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope scope) {
        switch (this.f48801a) {
            case 0:
                Ref.ObjectRef objectRef = (Ref.ObjectRef) this.f48802b;
                Intrinsics.d(scope, "scope");
                objectRef.f50892a = new ArrayList(scope.getBreadcrumbs());
                break;
            case 1:
                r rVar = (r) this.f48802b;
                Intrinsics.d(scope, "it");
                scope.setReplayId(rVar.b());
                String screen = scope.getScreen();
                String Y1 = screen != null ? StringsKt.Y1('.', screen, screen) : null;
                b bVar = rVar.m;
                x property = d.f48766v[2];
                bVar.getClass();
                Intrinsics.d(property, "property");
                Object andSet = bVar.f48759b.getAndSet(Y1);
                if (!Intrinsics.areEqual(andSet, Y1)) {
                    a aVar = new a(andSet, Y1, bVar.f48761d, 3);
                    d dVar = bVar.f48760c;
                    SentryOptions sentryOptions = dVar.f48767a;
                    if (sentryOptions.getThreadChecker().a()) {
                        dVar.f48771e.submit(new io.sentry.android.replay.util.d(new g3.n(11, aVar), "CaptureStrategy.runInBackground"));
                        break;
                    } else {
                        try {
                            aVar.invoke();
                            break;
                        } catch (Throwable th2) {
                            sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th2);
                            return;
                        }
                    }
                }
                break;
            default:
                s sVar = (s) this.f48802b;
                Intrinsics.d(scope, "scope");
                sVar.f50898a = Intrinsics.areEqual(scope.getReplayId(), SentryId.EMPTY_ID);
                break;
        }
    }
}
