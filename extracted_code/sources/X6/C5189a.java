package x6;

import Am.d;
import com.braze.ui.inappmessage.views.InAppMessageHtmlBaseView;
import com.braze.ui.inappmessage.views.InAppMessageHtmlBaseView$messageWebView$6;
import com.braze.ui.inappmessage.views.InAppMessageImageView;
import com.braze.ui.inappmessage.views.InAppMessageImmersiveBaseView;
import com.braze.ui.inappmessage.views.InAppMessageModalView;
import com.braze.ui.inappmessage.views.InAppMessageSlideupView;
import com.braze.ui.support.ViewUtils;
import com.braze.ui.support.WebViewUtilsKt;
import com.oppwa.mobile.connect.BuildConfig;
import dc.C2912h0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;
import xi.C5208A;
import xl.C5229C;
import xl.C5232F;
import xl.C5240h;
import xl.u;
import xl.y;

/* renamed from: x6.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5189a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57458a;

    public /* synthetic */ C5189a(int i10) {
        this.f57458a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String _get_messageWebView_$lambda$0;
        String _get_messageWebView_$lambda$1;
        String _get_messageWebView_$lambda$3;
        String _get_messageWebView_$lambda$4;
        String webViewContent$lambda$7;
        String finishWebViewDisplay$lambda$5;
        String onCreateWindow$lambda$1;
        String onCreateWindow$lambda$2;
        String clipCanvasToPath$lambda$0;
        String clipCanvasToPath$lambda$1;
        String str;
        String largerCloseButtonClickArea$lambda$7;
        String resetMessageMargins$lambda$1$lambda$0;
        String applyWindowInsets$lambda$2;
        String focusableInTouchModeAndRequestFocus$lambda$3;
        String removeViewFromParent$lambda$0;
        String removeViewFromParent$lambda$2;
        String isCurrentOrientationValid$lambda$5;
        String isCurrentOrientationValid$lambda$6;
        String webViewSettings$lambda$0;
        switch (this.f57458a) {
            case 0:
                _get_messageWebView_$lambda$0 = InAppMessageHtmlBaseView._get_messageWebView_$lambda$0();
                return _get_messageWebView_$lambda$0;
            case 1:
                _get_messageWebView_$lambda$1 = InAppMessageHtmlBaseView._get_messageWebView_$lambda$1();
                return _get_messageWebView_$lambda$1;
            case 2:
                _get_messageWebView_$lambda$3 = InAppMessageHtmlBaseView._get_messageWebView_$lambda$3();
                return _get_messageWebView_$lambda$3;
            case 3:
                _get_messageWebView_$lambda$4 = InAppMessageHtmlBaseView._get_messageWebView_$lambda$4();
                return _get_messageWebView_$lambda$4;
            case 4:
                webViewContent$lambda$7 = InAppMessageHtmlBaseView.setWebViewContent$lambda$7();
                return webViewContent$lambda$7;
            case 5:
                finishWebViewDisplay$lambda$5 = InAppMessageHtmlBaseView.finishWebViewDisplay$lambda$5();
                return finishWebViewDisplay$lambda$5;
            case 6:
                onCreateWindow$lambda$1 = InAppMessageHtmlBaseView$messageWebView$6.onCreateWindow$lambda$1();
                return onCreateWindow$lambda$1;
            case 7:
                onCreateWindow$lambda$2 = InAppMessageHtmlBaseView$messageWebView$6.onCreateWindow$lambda$2();
                return onCreateWindow$lambda$2;
            case 8:
                clipCanvasToPath$lambda$0 = InAppMessageImageView.clipCanvasToPath$lambda$0();
                return clipCanvasToPath$lambda$0;
            case 9:
                clipCanvasToPath$lambda$1 = InAppMessageImageView.clipCanvasToPath$lambda$1();
                return clipCanvasToPath$lambda$1;
            case 10:
                str = InAppMessageImmersiveBaseView.setupDirectionalNavigation$lambda$0();
                return str;
            case 11:
                largerCloseButtonClickArea$lambda$7 = InAppMessageImmersiveBaseView.setLargerCloseButtonClickArea$lambda$7();
                return largerCloseButtonClickArea$lambda$7;
            case 12:
                resetMessageMargins$lambda$1$lambda$0 = InAppMessageModalView.resetMessageMargins$lambda$1$lambda$0();
                return resetMessageMargins$lambda$1$lambda$0;
            case 13:
                applyWindowInsets$lambda$2 = InAppMessageSlideupView.applyWindowInsets$lambda$2();
                return applyWindowInsets$lambda$2;
            case 14:
                C4479d c4479d = new C4479d(28);
                try {
                    Class<?> cls = Class.forName("android.util.Log");
                    if (!(d.d().a() instanceof Cm.d)) {
                        return new C5208A(c4479d);
                    }
                    Intrinsics.checkNotNull(cls);
                    return new C5208A(new C2912h0(cls, c4479d));
                } catch (ClassNotFoundException unused) {
                    return new C5208A(c4479d);
                }
            case 15:
                return C5232F.f57778b;
            case 16:
                return y.f57823b;
            case 17:
                return u.f57820b;
            case 18:
                return C5229C.f57776b;
            case 19:
                return C5240h.f57794b;
            case 20:
                focusableInTouchModeAndRequestFocus$lambda$3 = ViewUtils.setFocusableInTouchModeAndRequestFocus$lambda$3();
                return focusableInTouchModeAndRequestFocus$lambda$3;
            case 21:
                removeViewFromParent$lambda$0 = ViewUtils.removeViewFromParent$lambda$0();
                return removeViewFromParent$lambda$0;
            case 22:
                removeViewFromParent$lambda$2 = ViewUtils.removeViewFromParent$lambda$2();
                return removeViewFromParent$lambda$2;
            case 23:
                isCurrentOrientationValid$lambda$5 = ViewUtils.isCurrentOrientationValid$lambda$5();
                return isCurrentOrientationValid$lambda$5;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                isCurrentOrientationValid$lambda$6 = ViewUtils.isCurrentOrientationValid$lambda$6();
                return isCurrentOrientationValid$lambda$6;
            default:
                webViewSettings$lambda$0 = WebViewUtilsKt.setWebViewSettings$lambda$0();
                return webViewSettings$lambda$0;
        }
    }
}
