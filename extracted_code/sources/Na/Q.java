package Na;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import com.braze.ui.inappmessage.factories.DefaultInAppMessageModalViewFactory;
import com.braze.ui.inappmessage.views.InAppMessageModalView;
import com.facebook.login.DeviceAuthDialog;
import com.oppwa.mobile.connect.checkout.dialog.fragment.PaymentDetailsFragment;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentInteraction;
import com.oppwa.mobile.connect.core.nfc.ui.NfcCardReaderActivity;
import com.shakebugs.shake.internal.C2733e0;
import com.shakebugs.shake.internal.C2740g;
import com.shakebugs.shake.internal.C2748i;
import com.shakebugs.shake.internal.h3;
import com.shakebugs.shake.internal.i9;
import com.shakebugs.shake.internal.t4;
import com.shakebugs.shake.internal.y2;
import com.talabat.secure_payment_redirection.SecurePaymentRedirectionWebViewActivity;
import io.sentry.android.core.A0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class Q implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10622a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10623b;

    public /* synthetic */ Q(int i10, Object obj) {
        this.f10622a = i10;
        this.f10623b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f10622a;
        Object obj = this.f10623b;
        switch (i10) {
            case 0:
                Y this$0 = (Y) obj;
                Intrinsics.d(this$0, "this$0");
                this$0.cancel();
                return;
            case 1:
                DeviceAuthDialog this$02 = (DeviceAuthDialog) obj;
                Intrinsics.d(this$02, "this$0");
                this$02.h0();
                return;
            case 2:
                Wc.d dVar = (Wc.d) obj;
                EditText editText = dVar.f17868i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                dVar.p();
                return;
            case 3:
                ((Wc.j) obj).t();
                return;
            case 4:
                Wc.u uVar = (Wc.u) obj;
                EditText editText2 = uVar.f17960f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = uVar.f17960f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    uVar.f17960f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    uVar.f17960f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    uVar.f17960f.setSelection(selectionEnd);
                }
                uVar.p();
                return;
            case 5:
                ((Wg.a) obj).f18024b.a("onPressed", null, null);
                return;
            case 6:
                ((com.google.android.material.datepicker.l) obj).f0();
                throw null;
            case 7:
                ((PaymentDetailsFragment) obj).b(view);
                return;
            case 8:
                ((PaymentDetailsUiComponentInteraction) obj).closeCheckout();
                return;
            case 9:
                ((NfcCardReaderActivity) obj).a(view);
                return;
            case 10:
                C2733e0.a((C2733e0) obj, view);
                return;
            case 11:
                C2740g.a((C2740g) obj, view);
                return;
            case 12:
                h3.a((h3) obj, view);
                return;
            case 13:
                C2748i.a((C2748i) obj, view);
                return;
            case 14:
                i9.a((i9) obj, view);
                return;
            case 15:
                t4.a((t4) obj, view);
                return;
            case 16:
                y2.a((y2) obj, view);
                return;
            case 17:
                int i11 = SecurePaymentRedirectionWebViewActivity.f41529w;
                ((SecurePaymentRedirectionWebViewActivity) obj).getOnBackPressedDispatcher().b().a();
                return;
            case 18:
                ((A0) obj).cancel();
                return;
            case 19:
                DefaultInAppMessageViewWrapper.createClickListener$lambda$16((DefaultInAppMessageViewWrapper) obj, view);
                return;
            case 20:
                DefaultInAppMessageModalViewFactory.createInAppMessageView$lambda$2((DefaultInAppMessageModalViewFactory) obj, view);
                return;
            default:
                InAppMessageModalView.resetMessageMargins$lambda$1((InAppMessageModalView) obj, view);
                return;
        }
    }
}
