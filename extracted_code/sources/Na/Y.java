package Na;

import Rd.A0;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.autofill.AutofillManager;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.talabat.R;
import io.sentry.SentryBaseEvent;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class Y extends Dialog {
    public static volatile int m;

    /* renamed from: a, reason: collision with root package name */
    public String f10635a;

    /* renamed from: b, reason: collision with root package name */
    public String f10636b;

    /* renamed from: c, reason: collision with root package name */
    public T f10637c;

    /* renamed from: d, reason: collision with root package name */
    public X f10638d;

    /* renamed from: e, reason: collision with root package name */
    public ProgressDialog f10639e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f10640f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f10641g;

    /* renamed from: h, reason: collision with root package name */
    public final V f10642h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10643i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10644j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10645k;

    /* renamed from: l, reason: collision with root package name */
    public WindowManager.LayoutParams f10646l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(androidx.fragment.app.N n, String str, Bundle bundle, Va.r rVar, T t9) {
        super(n, m);
        Uri b7;
        A0.R();
        this.f10636b = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = P4.y.i0(n) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.f10636b = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString("display", "touch");
        bundle.putString("client_id", ya.o.b());
        bundle.putString(SentryBaseEvent.JsonKeys.SDK, String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{"16.2.0"}, 1)));
        this.f10637c = t9;
        if (Intrinsics.areEqual(str, "share") && bundle.containsKey("media")) {
            this.f10642h = new V(this, str, bundle);
            return;
        }
        if (W.f10633a[rVar.ordinal()] == 1) {
            b7 = P4.y.b(A2.k.y(), "oauth/authorize", bundle);
        } else {
            b7 = P4.y.b(A2.k.w(), ya.o.d() + "/dialog/" + ((Object) str), bundle);
        }
        this.f10635a = b7.toString();
    }

    public static int a(int i10, float f6, int i11, int i12) {
        int i13 = (int) (i10 / f6);
        return (int) (i10 * (i13 <= i11 ? 1.0d : i13 >= i12 ? 0.5d : (((i12 - i13) / (i12 - i11)) * 0.5d) + 0.5d));
    }

    public static final void b(androidx.fragment.app.N n) {
        if (n == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = n.getPackageManager().getApplicationInfo(n.getPackageName(), 128);
            if ((applicationInfo == null ? null : applicationInfo.metaData) != null && m == 0) {
                int i10 = applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme");
                if (i10 == 0) {
                    i10 = R.style.com_facebook_activity_theme;
                }
                m = i10;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public Bundle c(String str) {
        Uri parse = Uri.parse(str);
        Bundle v02 = P4.y.v0(parse.getQuery());
        v02.putAll(P4.y.v0(parse.getFragment()));
        return v02;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.f10637c == null || this.f10643i) {
            return;
        }
        e(new ya.k());
    }

    public final void d() {
        Object systemService = getContext().getSystemService("window");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i10 = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        int i12 = i10 < i11 ? i10 : i11;
        if (i10 < i11) {
            i10 = i11;
        }
        int min = Math.min(a(i12, displayMetrics.density, 480, 800), displayMetrics.widthPixels);
        int min2 = Math.min(a(i10, displayMetrics.density, 800, 1280), displayMetrics.heightPixels);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setLayout(min, min2);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ProgressDialog progressDialog;
        X x10 = this.f10638d;
        if (x10 != null) {
            x10.stopLoading();
        }
        if (!this.f10644j && (progressDialog = this.f10639e) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    public final void e(Exception exc) {
        if (this.f10637c == null || this.f10643i) {
            return;
        }
        this.f10643i = true;
        ya.i iVar = exc instanceof ya.i ? (ya.i) exc : new ya.i(exc);
        T t9 = this.f10637c;
        if (t9 != null) {
            t9.n(null, iVar);
        }
        dismiss();
    }

    public final void f(int i10) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        X x10 = new X(getContext(), 0);
        this.f10638d = x10;
        x10.setVerticalScrollBarEnabled(false);
        X x11 = this.f10638d;
        if (x11 != null) {
            x11.setHorizontalScrollBarEnabled(false);
        }
        X x12 = this.f10638d;
        if (x12 != null) {
            x12.setWebViewClient(new S(this));
        }
        X x13 = this.f10638d;
        WebSettings settings = x13 == null ? null : x13.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        X x14 = this.f10638d;
        if (x14 != null) {
            String str = this.f10635a;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            x14.loadUrl(str);
        }
        X x15 = this.f10638d;
        if (x15 != null) {
            x15.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        X x16 = this.f10638d;
        if (x16 != null) {
            x16.setVisibility(4);
        }
        X x17 = this.f10638d;
        WebSettings settings2 = x17 == null ? null : x17.getSettings();
        if (settings2 != null) {
            settings2.setSavePassword(false);
        }
        X x18 = this.f10638d;
        WebSettings settings3 = x18 != null ? x18.getSettings() : null;
        if (settings3 != null) {
            settings3.setSaveFormData(false);
        }
        X x19 = this.f10638d;
        if (x19 != null) {
            x19.setFocusable(true);
        }
        X x20 = this.f10638d;
        if (x20 != null) {
            x20.setFocusableInTouchMode(true);
        }
        X x21 = this.f10638d;
        if (x21 != null) {
            x21.setOnTouchListener(new O());
        }
        linearLayout.setPadding(i10, i10, i10, i10);
        linearLayout.addView(this.f10638d);
        linearLayout.setBackgroundColor(-872415232);
        FrameLayout frameLayout = this.f10641g;
        if (frameLayout == null) {
            return;
        }
        frameLayout.addView(linearLayout);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        WindowManager.LayoutParams layoutParams;
        WindowManager.LayoutParams attributes;
        this.f10644j = false;
        Context context = getContext();
        Intrinsics.c(context, "context");
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        if (autofillManager != null && autofillManager.isAutofillSupported() && autofillManager.isEnabled() && (layoutParams = this.f10646l) != null) {
            if ((layoutParams == null ? null : layoutParams.token) == null) {
                if (layoutParams != null) {
                    Activity ownerActivity = getOwnerActivity();
                    Window window = ownerActivity == null ? null : ownerActivity.getWindow();
                    layoutParams.token = (window == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                }
                WindowManager.LayoutParams layoutParams2 = this.f10646l;
                Intrinsics.j(layoutParams2 != null ? layoutParams2.token : null, "Set token on onAttachedToWindow(): ");
                HashSet hashSet = ya.o.f58431a;
            }
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.f10639e = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.f10639e;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(R.string.com_facebook_loading));
        }
        ProgressDialog progressDialog3 = this.f10639e;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.f10639e;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: Na.P
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    Y this$0 = Y.this;
                    Intrinsics.d(this$0, "this$0");
                    this$0.cancel();
                }
            });
        }
        requestWindowFeature(1);
        this.f10641g = new FrameLayout(getContext());
        d();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(16);
        }
        ImageView imageView = new ImageView(getContext());
        this.f10640f = imageView;
        imageView.setOnClickListener(new Q(0, this));
        Drawable drawable = getContext().getResources().getDrawable(2131230941);
        ImageView imageView2 = this.f10640f;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.f10640f;
        if (imageView3 != null) {
            imageView3.setVisibility(4);
        }
        if (this.f10635a != null) {
            ImageView imageView4 = this.f10640f;
            if (imageView4 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            f((imageView4.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
        FrameLayout frameLayout = this.f10641g;
        if (frameLayout != null) {
            frameLayout.addView(this.f10640f, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.f10641g;
        if (frameLayout2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        setContentView(frameLayout2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f10644j = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent event) {
        Intrinsics.d(event, "event");
        if (i10 == 4) {
            X x10 = this.f10638d;
            if (x10 != null && Intrinsics.areEqual(Boolean.valueOf(x10.canGoBack()), Boolean.TRUE)) {
                X x11 = this.f10638d;
                if (x11 == null) {
                    return true;
                }
                x11.goBack();
                return true;
            }
            cancel();
        }
        return super.onKeyDown(i10, event);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        V v10 = this.f10642h;
        if (v10 != null) {
            if ((v10 == null ? null : v10.getStatus()) == AsyncTask.Status.PENDING) {
                if (v10 != null) {
                    v10.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.f10639e;
                if (progressDialog == null) {
                    return;
                }
                progressDialog.show();
                return;
            }
        }
        d();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        V v10 = this.f10642h;
        if (v10 != null) {
            v10.cancel(true);
            ProgressDialog progressDialog = this.f10639e;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams params) {
        Intrinsics.d(params, "params");
        if (params.token == null) {
            this.f10646l = params;
        }
        super.onWindowAttributesChanged(params);
    }
}
