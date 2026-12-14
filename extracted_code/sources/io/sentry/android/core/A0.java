package io.sentry.android.core;

import O4.C0650q;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.recaptcha.internal.C2546t2;
import com.talabat.R;
import i.C3620g;
import io.sentry.Attachment;
import io.sentry.C3850d1;
import io.sentry.Hint;
import io.sentry.IScopes;
import io.sentry.InterfaceC3802a1;
import io.sentry.Sentry;
import io.sentry.SentryFeedbackOptions;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class A0 extends AlertDialog {

    /* renamed from: a, reason: collision with root package name */
    public boolean f48072a;

    /* renamed from: b, reason: collision with root package name */
    public SentryId f48073b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryId f48074c;

    /* renamed from: d, reason: collision with root package name */
    public DialogInterface.OnDismissListener f48075d;

    /* renamed from: e, reason: collision with root package name */
    public final SentryFeedbackOptions f48076e;

    /* renamed from: f, reason: collision with root package name */
    public v0 f48077f;

    /* renamed from: g, reason: collision with root package name */
    public C2546t2 f48078g;

    /* renamed from: h, reason: collision with root package name */
    public io.flutter.plugin.platform.y f48079h;

    /* renamed from: i, reason: collision with root package name */
    public Uri f48080i;

    public A0(Context context, SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        super(context, 0);
        Activity a2;
        this.f48072a = false;
        this.f48074c = sentryId;
        SentryFeedbackOptions feedbackOptions = Sentry.getCurrentScopes().getOptions().getFeedbackOptions();
        SentryFeedbackOptions sentryFeedbackOptions = new SentryFeedbackOptions();
        sentryFeedbackOptions.f47939a = false;
        sentryFeedbackOptions.f47940b = true;
        sentryFeedbackOptions.f47941c = false;
        sentryFeedbackOptions.f47942d = true;
        sentryFeedbackOptions.f47943e = true;
        sentryFeedbackOptions.f47944f = true;
        sentryFeedbackOptions.f47945g = false;
        sentryFeedbackOptions.f47946h = true;
        sentryFeedbackOptions.f47947i = "Report a Bug";
        sentryFeedbackOptions.f47948j = "Send Bug Report";
        sentryFeedbackOptions.f47949k = "Cancel";
        sentryFeedbackOptions.f47950l = "Name";
        sentryFeedbackOptions.m = "Your Name";
        sentryFeedbackOptions.n = "Email";
        sentryFeedbackOptions.f47951o = "your.email@example.org";
        sentryFeedbackOptions.f47952p = " (Required)";
        sentryFeedbackOptions.f47953q = "Description";
        sentryFeedbackOptions.f47954r = "What's the bug? What did you expect?";
        sentryFeedbackOptions.f47955s = "Thank you for your report!";
        sentryFeedbackOptions.f47956t = "Add a screenshot";
        sentryFeedbackOptions.u = "Remove screenshot";
        sentryFeedbackOptions.f47957v = "Screenshot is too large";
        sentryFeedbackOptions.f47939a = feedbackOptions.f47939a;
        sentryFeedbackOptions.f47940b = feedbackOptions.f47940b;
        sentryFeedbackOptions.f47941c = feedbackOptions.f47941c;
        sentryFeedbackOptions.f47942d = feedbackOptions.f47942d;
        sentryFeedbackOptions.f47943e = feedbackOptions.f47943e;
        sentryFeedbackOptions.f47944f = feedbackOptions.f47944f;
        sentryFeedbackOptions.f47945g = feedbackOptions.f47945g;
        sentryFeedbackOptions.f47946h = feedbackOptions.f47946h;
        sentryFeedbackOptions.f47947i = feedbackOptions.f47947i;
        sentryFeedbackOptions.f47948j = feedbackOptions.f47948j;
        sentryFeedbackOptions.f47949k = feedbackOptions.f47949k;
        sentryFeedbackOptions.f47950l = feedbackOptions.f47950l;
        sentryFeedbackOptions.m = feedbackOptions.m;
        sentryFeedbackOptions.n = feedbackOptions.n;
        sentryFeedbackOptions.f47951o = feedbackOptions.f47951o;
        sentryFeedbackOptions.f47952p = feedbackOptions.f47952p;
        sentryFeedbackOptions.f47953q = feedbackOptions.f47953q;
        sentryFeedbackOptions.f47954r = feedbackOptions.f47954r;
        sentryFeedbackOptions.f47955s = feedbackOptions.f47955s;
        sentryFeedbackOptions.f47956t = feedbackOptions.f47956t;
        sentryFeedbackOptions.u = feedbackOptions.u;
        sentryFeedbackOptions.f47957v = feedbackOptions.f47957v;
        sentryFeedbackOptions.f47958w = feedbackOptions.f47958w;
        sentryFeedbackOptions.f47959x = feedbackOptions.f47959x;
        sentryFeedbackOptions.f47960y = feedbackOptions.f47960y;
        this.f48076e = sentryFeedbackOptions;
        if (optionsConfigurator != null) {
            optionsConfigurator.a();
        }
        C3850d1.d().a("UserFeedbackWidget");
        SentryFeedbackOptions feedbackOptions2 = Sentry.getCurrentScopes().getOptions().getFeedbackOptions();
        if (!sentryFeedbackOptions.f47945g || feedbackOptions2.f47959x.isOnShakeEnabled() || (a2 = a(context)) == null) {
            return;
        }
        this.f48077f = new v0(Sentry.getCurrentScopes().getOptions().getLogger());
        WeakReference weakReference = new WeakReference(a2);
        this.f48077f.c(a2, new w0(0, this, weakReference));
        Application application = a2.getApplication();
        C2546t2 c2546t2 = new C2546t2(this, weakReference);
        this.f48078g = c2546t2;
        application.registerActivityLifecycleCallbacks(c2546t2);
    }

    public static Activity a(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static FeedbackShakeIntegration b() {
        InterfaceC3802a1 interfaceC3802a1 = Sentry.getCurrentScopes().getOptions().getFeedbackOptions().f47959x;
        if (interfaceC3802a1 instanceof FeedbackShakeIntegration) {
            return (FeedbackShakeIntegration) interfaceC3802a1;
        }
        return null;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        User user;
        super.onCreate(bundle);
        setContentView(R.layout.sentry_dialog_user_feedback);
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(131072);
        }
        setCancelable(this.f48072a);
        TextView textView = (TextView) findViewById(R.id.sentry_dialog_user_feedback_title);
        ImageView imageView = (ImageView) findViewById(R.id.sentry_dialog_user_feedback_logo);
        final TextView textView2 = (TextView) findViewById(R.id.sentry_dialog_user_feedback_txt_name);
        final EditText editText = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_name);
        final TextView textView3 = (TextView) findViewById(R.id.sentry_dialog_user_feedback_txt_email);
        final EditText editText2 = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_email);
        final TextView textView4 = (TextView) findViewById(R.id.sentry_dialog_user_feedback_txt_description);
        final EditText editText3 = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_description);
        Button button = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_send);
        Button button2 = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_cancel);
        Button button3 = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_add_screenshot);
        button3.setVisibility(8);
        final SentryFeedbackOptions sentryFeedbackOptions = this.f48076e;
        button3.setOnClickListener(new x0(this, button3, sentryFeedbackOptions, 0));
        boolean z5 = sentryFeedbackOptions.f47944f;
        CharSequence charSequence = sentryFeedbackOptions.f47952p;
        if (z5) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        if (sentryFeedbackOptions.f47940b || sentryFeedbackOptions.f47939a) {
            textView2.setVisibility(0);
            editText.setVisibility(0);
            textView2.setText(sentryFeedbackOptions.f47950l);
            editText.setHint(sentryFeedbackOptions.m);
            if (sentryFeedbackOptions.f47939a) {
                textView2.append(charSequence);
            }
        } else {
            textView2.setVisibility(8);
            editText.setVisibility(8);
        }
        if (sentryFeedbackOptions.f47942d || sentryFeedbackOptions.f47941c) {
            textView3.setVisibility(0);
            editText2.setVisibility(0);
            textView3.setText(sentryFeedbackOptions.n);
            editText2.setHint(sentryFeedbackOptions.f47951o);
            if (sentryFeedbackOptions.f47941c) {
                textView3.append(charSequence);
            }
        } else {
            textView3.setVisibility(8);
            editText2.setVisibility(8);
        }
        if (sentryFeedbackOptions.f47943e && (user = Sentry.getCurrentScopes().getScope().getUser()) != null) {
            editText.setText(user.getUsername());
            editText2.setText(user.getEmail());
        }
        textView4.setText(sentryFeedbackOptions.f47953q);
        textView4.append(charSequence);
        editText3.setHint(sentryFeedbackOptions.f47954r);
        textView.setText(sentryFeedbackOptions.f47947i);
        button.setText(sentryFeedbackOptions.f47948j);
        button.setOnClickListener(new View.OnClickListener() { // from class: io.sentry.android.core.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditText editText4 = editText;
                String trim = editText4.getText().toString().trim();
                EditText editText5 = editText2;
                String trim2 = editText5.getText().toString().trim();
                EditText editText6 = editText3;
                String trim3 = editText6.getText().toString().trim();
                boolean isEmpty = trim.isEmpty();
                SentryFeedbackOptions sentryFeedbackOptions2 = sentryFeedbackOptions;
                if (isEmpty && sentryFeedbackOptions2.f47939a) {
                    editText4.setError(textView2.getText());
                    return;
                }
                if (trim2.isEmpty() && sentryFeedbackOptions2.f47941c) {
                    editText5.setError(textView3.getText());
                    return;
                }
                if (trim3.isEmpty()) {
                    editText6.setError(textView4.getText());
                    return;
                }
                Feedback feedback = new Feedback(trim3);
                feedback.f49246c = trim;
                feedback.f49245b = trim2;
                A0 a02 = A0.this;
                SentryId sentryId = a02.f48074c;
                if (sentryId != null) {
                    feedback.f49247d = sentryId;
                }
                SentryId sentryId2 = a02.f48073b;
                if (sentryId2 != null) {
                    feedback.f49248e = sentryId2;
                }
                Hint hint = new Hint();
                Uri uri = a02.f48080i;
                if (uri != null) {
                    try {
                        ContentResolver contentResolver = a02.getContext().getContentResolver();
                        String type = contentResolver.getType(uri);
                        if (type == null) {
                            type = "image/png";
                        }
                        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type);
                        if (extensionFromMimeType == null) {
                            extensionFromMimeType = "png";
                        }
                        hint.addAttachment(new Attachment(new de.w(8, contentResolver, uri), "screenshot.".concat(extensionFromMimeType), type));
                    } catch (Throwable th2) {
                        K0.c.N(th2);
                        Sentry.getCurrentScopes().getOptions().getLogger().j(SentryLevel.ERROR, "Failed to attach image to feedback.", th2);
                    }
                }
                if (Sentry.feedback().g(feedback, hint).equals(SentryId.EMPTY_ID)) {
                    sentryFeedbackOptions2.getClass();
                } else {
                    Toast.makeText(a02.getContext(), sentryFeedbackOptions2.f47955s, 0).show();
                }
                a02.cancel();
            }
        });
        button2.setText(sentryFeedbackOptions.f47949k);
        button2.setOnClickListener(new Na.Q(18, this));
        setOnDismissListener(this.f48075d);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        FeedbackShakeIntegration b7 = b();
        if (b7 != null) {
            b7.b(this);
        }
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        EditText editText = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_description);
        editText.getText().clear();
        editText.setError(null);
        SentryOptions options = Sentry.getCurrentScopes().getOptions();
        Button button = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_add_screenshot);
        this.f48080i = null;
        SentryFeedbackOptions sentryFeedbackOptions = this.f48076e;
        button.setText(sentryFeedbackOptions.f47956t);
        if (sentryFeedbackOptions.f47946h) {
            Activity a2 = a(getContext());
            if (a2 != null) {
                sentryFeedbackOptions.f47960y.getClass();
                if (io.sentry.util.g.k("androidx.activity.ComponentActivity", options) && io.sentry.util.g.k("androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia", options)) {
                    try {
                        this.f48079h = io.flutter.plugin.platform.y.p(a2, new C0650q(this, options, button, 7));
                    } catch (LinkageError e10) {
                        options.getLogger().j(SentryLevel.INFO, "androidx.activity is too old for the screenshot picker.", e10);
                    } catch (Throwable th2) {
                        K0.c.N(th2);
                        options.getLogger().j(SentryLevel.ERROR, "Failed to register the screenshot picker.", th2);
                    }
                }
            }
            if (this.f48079h != null) {
                button.setVisibility(0);
            } else {
                button.setVisibility(8);
                options.getLogger().n(SentryLevel.WARNING, "Feedback screenshot button won't be shown. It requires the androidx.activity dependency and the feedback form being shown from a ComponentActivity.", new Object[0]);
            }
        }
        SentryFeedbackOptions feedbackOptions = options.getFeedbackOptions();
        FeedbackShakeIntegration b7 = b();
        Activity a10 = a(getContext());
        if (b7 != null && a10 != null) {
            b7.f48161f.add(new W(a10, this));
            b7.f48157b.d();
        }
        feedbackOptions.getClass();
        options.getReplayController().captureReplay(Boolean.FALSE);
        this.f48073b = options.getReplayController().getReplayId();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        io.flutter.plugin.platform.y yVar = this.f48079h;
        if (yVar != null) {
            ((C3620g) yVar.f47495b).b();
            this.f48079h = null;
        }
        FeedbackShakeIntegration b7 = b();
        if (b7 != null) {
            b7.b(this);
        }
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z5) {
        super.setCancelable(z5);
        this.f48072a = z5;
    }

    @Override // android.app.Dialog
    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.f48075d = onDismissListener;
        Sentry.getCurrentScopes().getOptions().getFeedbackOptions().getClass();
        super.setOnDismissListener(this.f48075d);
    }

    @Override // android.app.Dialog
    public final void show() {
        IScopes currentScopes = Sentry.getCurrentScopes();
        SentryOptions options = currentScopes.getOptions();
        if (currentScopes.isEnabled() && options.isEnabled()) {
            super.show();
        } else {
            options.getLogger().n(SentryLevel.WARNING, "Sentry is disabled. Feedback dialog won't be shown.", new Object[0]);
        }
    }
}
