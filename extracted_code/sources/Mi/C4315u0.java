package mi;

import R1.InterfaceC0779x;
import android.net.http.HttpException;
import android.net.http.InlineExecutionProhibitedException;
import android.net.http.QuicException;
import android.os.Build;
import android.view.View;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.UrlResponseInfo;
import org.chromium.net.apihelpers.RedirectHandler;
import org.chromium.net.apihelpers.RedirectHandlers;
import y3.InterfaceC5297g;

/* renamed from: mi.u0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C4315u0 implements Sh.c, InterfaceC0779x, ni.b, RedirectHandler, InterfaceC5297g, y4.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52068a;

    public /* synthetic */ C4315u0(int i10) {
        this.f52068a = i10;
    }

    public static /* bridge */ /* synthetic */ boolean d(Object obj) {
        return obj instanceof QuicException;
    }

    public static /* bridge */ /* synthetic */ boolean e(Object obj) {
        return obj instanceof InlineExecutionProhibitedException;
    }

    public static /* bridge */ /* synthetic */ boolean f(Object obj) {
        return obj instanceof HttpException;
    }

    @Override // R1.InterfaceC0779x
    public R1.H0 C(R1.H0 h02, View v10) {
        switch (this.f52068a) {
            case 4:
                return h02;
            default:
                Intrinsics.d(v10, "v");
                I1.b i10 = h02.f13098a.i(527);
                Intrinsics.c(i10, "getInsets(...)");
                v10.setPadding(i10.f6917a, i10.f6918b, i10.f6919c, i10.f6920d);
                int i11 = Build.VERSION.SDK_INT;
                R1.v0 u0Var = i11 >= 36 ? new R1.u0(h02) : i11 >= 35 ? new R1.t0(h02) : i11 >= 34 ? new R1.s0(h02) : i11 >= 31 ? new R1.r0(h02) : i11 >= 30 ? new R1.q0(h02) : i11 >= 29 ? new R1.p0(h02) : new R1.n0(h02);
                I1.b bVar = I1.b.f6916e;
                u0Var.d(519, bVar);
                u0Var.d(8, bVar);
                return u0Var.b();
        }
    }

    @Override // ni.b
    public boolean a(View view) {
        return view.hasFocus();
    }

    @Override // y4.t
    public void b(y4.s sVar, y4.u uVar, boolean z5) {
        switch (this.f52068a) {
            case 19:
                sVar.f(uVar);
                break;
            case 20:
                sVar.d(uVar);
                break;
            case 21:
                sVar.a(uVar);
                break;
            case 22:
                sVar.b();
                break;
            default:
                sVar.c();
                break;
        }
    }

    @Override // y3.InterfaceC5297g
    public boolean c(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    @Override // Sh.c
    public void k(Object obj) {
        switch (this.f52068a) {
            case 0:
                if (!(obj instanceof List)) {
                    Result.Companion companion = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission'.", "");
                    int i10 = X0.f51977c;
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i11 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion3 = Result.INSTANCE;
                        Object obj2 = list.get(0);
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj2, (String) obj3, (String) list.get(2)));
                        int i12 = X0.f51977c;
                        break;
                    }
                }
            case 1:
                if (!(obj instanceof List)) {
                    Result.Companion companion4 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError'.", "");
                    int i13 = X0.f51977c;
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        Result.Companion companion5 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i14 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion6 = Result.INSTANCE;
                        Object obj4 = list2.get(0);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj4, (String) obj5, (String) list2.get(2)));
                        int i15 = X0.f51977c;
                        break;
                    }
                }
            case 2:
                if (!(obj instanceof List)) {
                    Result.Companion companion7 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged'.", "");
                    int i16 = X0.f51977c;
                    break;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() <= 1) {
                        Result.Companion companion8 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i17 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion9 = Result.INSTANCE;
                        Object obj6 = list3.get(0);
                        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj6, (String) obj7, (String) list3.get(2)));
                        int i18 = X0.f51977c;
                        break;
                    }
                }
            default:
                if (!(obj instanceof List)) {
                    Result.Companion companion10 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory'.", "");
                    int i19 = X0.f51977c;
                    break;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        Result.Companion companion11 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i20 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion12 = Result.INSTANCE;
                        Object obj8 = list4.get(0);
                        Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list4.get(1);
                        Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj8, (String) obj9, (String) list4.get(2)));
                        int i21 = X0.f51977c;
                        break;
                    }
                }
        }
    }

    @Override // org.chromium.net.apihelpers.RedirectHandler
    public boolean shouldFollowRedirect(UrlResponseInfo urlResponseInfo, String str) {
        boolean lambda$neverFollow$0;
        boolean lambda$alwaysFollow$1;
        switch (this.f52068a) {
            case 6:
                lambda$neverFollow$0 = RedirectHandlers.lambda$neverFollow$0(urlResponseInfo, str);
                return lambda$neverFollow$0;
            default:
                lambda$alwaysFollow$1 = RedirectHandlers.lambda$alwaysFollow$1(urlResponseInfo, str);
                return lambda$alwaysFollow$1;
        }
    }

    public /* synthetic */ C4315u0(K0 k02, int i10) {
        this.f52068a = i10;
    }
}
