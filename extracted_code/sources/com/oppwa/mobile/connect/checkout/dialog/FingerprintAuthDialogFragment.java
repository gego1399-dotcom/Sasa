package com.oppwa.mobile.connect.checkout.dialog;

import android.app.KeyguardManager;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public class FingerprintAuthDialogFragment extends DialogInterfaceOnCancelListenerC1322v {

    /* renamed from: l, reason: collision with root package name */
    static String f38904l = "com.oppwa.mobile.connect.checkout.dialog.EXTRA_TITLE";

    /* renamed from: a, reason: collision with root package name */
    private InterfaceC2704n f38905a;

    /* renamed from: b, reason: collision with root package name */
    private ImageView f38906b;

    /* renamed from: c, reason: collision with root package name */
    private TextView f38907c;

    /* renamed from: d, reason: collision with root package name */
    private Button f38908d;

    /* renamed from: e, reason: collision with root package name */
    private KeyguardManager f38909e;

    /* renamed from: f, reason: collision with root package name */
    private FingerprintManager f38910f;

    /* renamed from: g, reason: collision with root package name */
    private CancellationSignal f38911g;

    /* renamed from: h, reason: collision with root package name */
    private final FingerprintManager.AuthenticationCallback f38912h = new a();

    /* renamed from: i, reason: collision with root package name */
    private final Runnable f38913i = new b();

    /* renamed from: j, reason: collision with root package name */
    private String f38914j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f38915k;

    public class a extends FingerprintManager.AuthenticationCallback {
        public a() {
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i10, CharSequence charSequence) {
            super.onAuthenticationError(i10, charSequence);
            if (FingerprintAuthDialogFragment.this.f38915k) {
                return;
            }
            FingerprintAuthDialogFragment.this.a(charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            super.onAuthenticationFailed();
            FingerprintAuthDialogFragment.this.c();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            super.onAuthenticationHelp(i10, charSequence);
            FingerprintAuthDialogFragment.this.b(charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            super.onAuthenticationSucceeded(authenticationResult);
            FingerprintAuthDialogFragment.this.d();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FingerprintAuthDialogFragment.this.isAdded()) {
                FingerprintAuthDialogFragment.this.f38906b.setImageResource(R.drawable.ic_fingerprint);
                FingerprintAuthDialogFragment.this.f38907c.setText(R.string.checkout_fingerprint_touch_sensor);
                FingerprintAuthDialogFragment.this.f38907c.setTextColor(FingerprintAuthDialogFragment.this.getResources().getColor(R.color.checkout_text_color_hint, null));
            }
        }
    }

    private void f() {
        if (this.f38910f == null) {
            return;
        }
        this.f38911g = new CancellationSignal();
        if (getActivity().checkSelfPermission("android.permission.USE_FINGERPRINT") == 0) {
            this.f38910f.authenticate(null, this.f38911g, 0, this.f38912h, null);
        }
    }

    private void g() {
        this.f38915k = true;
        this.f38911g.cancel();
        this.f38911g = null;
    }

    public static FingerprintAuthDialogFragment newInstance(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f38904l, str);
        FingerprintAuthDialogFragment fingerprintAuthDialogFragment = new FingerprintAuthDialogFragment();
        fingerprintAuthDialogFragment.setArguments(bundle);
        return fingerprintAuthDialogFragment;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v, androidx.fragment.app.I
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        setCancelable(false);
        e();
        this.f38914j = getArguments().getString(f38904l);
        this.f38909e = (KeyguardManager) getActivity().getSystemService("keyguard");
        this.f38910f = (FingerprintManager) getActivity().getSystemService("fingerprint");
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.opp_dialog_fingerprint_auth, viewGroup, false);
    }

    @Override // androidx.fragment.app.I
    public void onPause() {
        super.onPause();
        g();
    }

    @Override // androidx.fragment.app.I
    public void onResume() {
        super.onResume();
        f();
    }

    @Override // androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f38906b = (ImageView) view.findViewById(R.id.fingerprint_icon);
        this.f38907c = (TextView) view.findViewById(R.id.fingerprint_status);
        this.f38908d = (Button) view.findViewById(R.id.enter_pin_button);
        ((Button) view.findViewById(R.id.cancel_button)).setOnClickListener(new Z(this, 1));
    }

    public void setListener(InterfaceC2704n interfaceC2704n) {
        this.f38905a = interfaceC2704n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f38906b.setImageResource(R.drawable.opp_ic_fingerprint_error);
        this.f38907c.setText(R.string.checkout_fingerprint_not_recognized);
        this.f38907c.setTextColor(getResources().getColor(R.color.checkout_helper_text_color, null));
        this.f38907c.removeCallbacks(this.f38913i);
        this.f38907c.postDelayed(this.f38913i, 1500L);
        if (this.f38908d.getVisibility() == 8) {
            this.f38908d.setVisibility(0);
            this.f38908d.setOnClickListener(new Z(this, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f38906b.setImageResource(R.drawable.opp_ic_fingerprint_success);
        this.f38907c.setText(R.string.checkout_fingerprint_success);
        this.f38907c.setTextColor(getResources().getColor(R.color.success_color, null));
        this.f38907c.removeCallbacks(this.f38913i);
        this.f38907c.postDelayed(new e0(this, 0), 1500L);
    }

    private void e() {
        setStyle(1, android.R.style.Theme.Material.Light.Dialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        InterfaceC2704n interfaceC2704n = this.f38905a;
        if (interfaceC2704n != null) {
            interfaceC2704n.c();
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        getActivity().startActivityForResult(this.f38909e.createConfirmDeviceCredentialIntent(this.f38914j, getString(R.string.checkout_auth_confirm_payment)), 700);
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CharSequence charSequence) {
        this.f38906b.setImageResource(R.drawable.opp_ic_fingerprint_error);
        this.f38907c.setText(charSequence);
        this.f38907c.setTextColor(getResources().getColor(R.color.checkout_helper_text_color, null));
        this.f38907c.removeCallbacks(this.f38913i);
        this.f38907c.postDelayed(new e0(this, 1), 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(CharSequence charSequence) {
        this.f38906b.setImageResource(R.drawable.opp_ic_fingerprint_error);
        this.f38907c.setText(charSequence);
        this.f38907c.setTextColor(getResources().getColor(R.color.checkout_helper_text_color, null));
        this.f38907c.removeCallbacks(this.f38913i);
        this.f38907c.postDelayed(this.f38913i, 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        InterfaceC2704n interfaceC2704n = this.f38905a;
        if (interfaceC2704n != null) {
            interfaceC2704n.a();
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        InterfaceC2704n interfaceC2704n = this.f38905a;
        if (interfaceC2704n != null) {
            interfaceC2704n.b();
            dismiss();
        }
    }
}
