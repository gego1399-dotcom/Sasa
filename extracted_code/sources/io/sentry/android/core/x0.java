package io.sentry.android.core;

import android.view.View;
import android.widget.Button;
import com.braze.models.cards.Card;
import com.braze.models.inappmessage.IInAppMessageImmersive;
import com.braze.models.inappmessage.MessageButton;
import com.braze.ui.actions.UriAction;
import com.braze.ui.contentcards.view.BaseContentCardView;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import io.sentry.Sentry;
import io.sentry.SentryFeedbackOptions;
import io.sentry.SentryLevel;

/* loaded from: classes4.dex */
public final /* synthetic */ class x0 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48688a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f48689b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48690c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f48691d;

    public /* synthetic */ x0(Object obj, Object obj2, Object obj3, int i10) {
        this.f48688a = i10;
        this.f48689b = obj;
        this.f48690c = obj2;
        this.f48691d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f48688a) {
            case 0:
                A0 a02 = (A0) this.f48689b;
                Button button = (Button) this.f48690c;
                SentryFeedbackOptions sentryFeedbackOptions = (SentryFeedbackOptions) this.f48691d;
                if (a02.f48080i != null) {
                    a02.f48080i = null;
                    button.setText(sentryFeedbackOptions.f47956t);
                    break;
                } else {
                    io.flutter.plugin.platform.y yVar = a02.f48079h;
                    if (yVar != null) {
                        try {
                            yVar.l();
                            break;
                        } catch (LinkageError e10) {
                            Sentry.getCurrentScopes().getOptions().getLogger().j(SentryLevel.ERROR, "Failed to launch the screenshot picker.", e10);
                            return;
                        } catch (Throwable th2) {
                            K0.c.N(th2);
                            Sentry.getCurrentScopes().getOptions().getLogger().j(SentryLevel.ERROR, "Failed to launch the screenshot picker.", th2);
                            return;
                        }
                    }
                }
                break;
            case 1:
                BaseContentCardView.bindViewHolder$lambda$0((BaseContentCardView) this.f48689b, (Card) this.f48690c, (UriAction) this.f48691d, view);
                break;
            default:
                DefaultInAppMessageViewWrapper.createButtonClickListeners$lambda$21$lambda$20$lambda$19$lambda$18((DefaultInAppMessageViewWrapper) this.f48689b, (MessageButton) this.f48690c, (IInAppMessageImmersive) this.f48691d, view);
                break;
        }
    }
}
