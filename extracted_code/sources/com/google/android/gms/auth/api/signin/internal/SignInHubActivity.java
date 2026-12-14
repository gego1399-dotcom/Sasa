package com.google.android.gms.auth.api.signin.internal;

import W2.o;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.N;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import java.lang.reflect.Modifier;
import w2.AbstractC5080a;
import w2.C5081b;
import w2.C5082c;
import w2.C5083d;
import w2.C5084e;
import y.V;

/* loaded from: classes3.dex */
public class SignInHubActivity extends N {

    /* renamed from: z, reason: collision with root package name */
    public static boolean f28646z = false;
    public boolean u = false;

    /* renamed from: v, reason: collision with root package name */
    public SignInConfiguration f28647v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f28648w;

    /* renamed from: x, reason: collision with root package name */
    public int f28649x;

    /* renamed from: y, reason: collision with root package name */
    public Intent f28650y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.lifecycle.x, java.lang.Object] */
    public final void b0() {
        AbstractC5080a supportLoaderManager = getSupportLoaderManager();
        o oVar = new o(25, this);
        C5084e c5084e = (C5084e) supportLoaderManager;
        ?? r22 = c5084e.f56926a;
        C5083d c5083d = c5084e.f56927b;
        boolean z5 = c5083d.f56925z;
        V v10 = c5083d.f56924y;
        if (z5) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        C5081b c5081b = (C5081b) v10.c(0);
        if (c5081b == 0) {
            try {
                c5083d.f56925z = true;
                b bVar = new b(this, GoogleApiClient.getAllClients());
                if (b.class.isMemberClass() && !Modifier.isStatic(b.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + bVar);
                }
                C5081b c5081b2 = new C5081b(bVar);
                v10.e(0, c5081b2);
                c5083d.f56925z = false;
                C5082c c5082c = new C5082c(c5081b2.f56918c, oVar);
                c5081b2.observe(r22, c5082c);
                C5082c c5082c2 = c5081b2.f56920e;
                if (c5082c2 != null) {
                    c5081b2.removeObserver(c5082c2);
                }
                c5081b2.f56919d = r22;
                c5081b2.f56920e = c5082c;
            } catch (Throwable th2) {
                c5083d.f56925z = false;
                throw th2;
            }
        } else {
            C5082c c5082c3 = new C5082c(c5081b.f56918c, oVar);
            c5081b.observe(r22, c5082c3);
            C5082c c5082c4 = c5081b.f56920e;
            if (c5082c4 != null) {
                c5081b.removeObserver(c5082c4);
            }
            c5081b.f56919d = r22;
            c5081b.f56920e = c5082c3;
        }
        f28646z = false;
    }

    public final void c0(int i10) {
        Status status = new Status(i10, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        f28646z = false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // androidx.fragment.app.N, e.n, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.u) {
            return;
        }
        setResult(0);
        if (i10 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && (googleSignInAccount = signInAccount.f28638b) != null) {
                i R5 = i.R(this);
                GoogleSignInOptions googleSignInOptions = this.f28647v.f28645b;
                synchronized (R5) {
                    ((Storage) R5.f28677b).saveDefaultGoogleSignInAccount(googleSignInAccount, googleSignInOptions);
                    R5.f28678c = googleSignInAccount;
                    R5.f28679d = googleSignInOptions;
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.f28648w = true;
                this.f28649x = i11;
                this.f28650y = intent;
                b0();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                c0(intExtra);
                return;
            }
        }
        c0(8);
    }

    @Override // androidx.fragment.app.N, e.n, E1.AbstractActivityC0268h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            Log.e("AuthSignInClient", "Null action");
            c0(12500);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            Log.e("AuthSignInClient", "Action not implemented");
            c0(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        if (bundleExtra == null) {
            Log.e("AuthSignInClient", "Activity started with no configuration.");
            setResult(0);
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.f28647v = signInConfiguration;
        if (bundle != null) {
            boolean z5 = bundle.getBoolean("signingInGoogleApiClients");
            this.f28648w = z5;
            if (z5) {
                this.f28649x = bundle.getInt("signInResultCode");
                Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
                if (intent2 != null) {
                    this.f28650y = intent2;
                    b0();
                    return;
                } else {
                    Log.e("AuthSignInClient", "Sign in result data cannot be null");
                    setResult(0);
                    finish();
                    return;
                }
            }
            return;
        }
        if (f28646z) {
            setResult(0);
            c0(12502);
            return;
        }
        f28646z = true;
        Intent intent3 = new Intent(action);
        if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent3.setPackage("com.google.android.gms");
        } else {
            intent3.setPackage(getPackageName());
        }
        intent3.putExtra("config", this.f28647v);
        try {
            startActivityForResult(intent3, 40962);
        } catch (ActivityNotFoundException unused) {
            this.u = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            c0(17);
        }
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f28646z = false;
    }

    @Override // e.n, E1.AbstractActivityC0268h, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f28648w);
        if (this.f28648w) {
            bundle.putInt("signInResultCode", this.f28649x);
            bundle.putParcelable("signInResultData", this.f28650y);
        }
    }
}
