package Va;

import A.C0038g;
import P2.u;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C1301e0;
import androidx.fragment.app.I;
import androidx.fragment.app.N;
import com.facebook.AccessToken;
import com.facebook.login.CustomTabLoginMethodHandler;
import com.facebook.login.DeviceAuthMethodHandler;
import com.facebook.login.GetTokenLoginMethodHandler;
import com.facebook.login.InstagramAppLoginMethodHandler;
import com.facebook.login.KatanaProxyLoginMethodHandler;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginMethodHandler;
import com.facebook.login.WebViewLoginMethodHandler;
import com.talabat.R;
import i.AbstractC3615b;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LVa/k;", "Landroidx/fragment/app/I;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public class k extends I {

    /* renamed from: D, reason: collision with root package name */
    public String f16960D;

    /* renamed from: E, reason: collision with root package name */
    public LoginClient.Request f16961E;

    /* renamed from: F, reason: collision with root package name */
    public LoginClient f16962F;

    /* renamed from: G, reason: collision with root package name */
    public AbstractC3615b f16963G;

    /* renamed from: H, reason: collision with root package name */
    public View f16964H;

    public final LoginClient e0() {
        LoginClient loginClient = this.f16962F;
        if (loginClient != null) {
            return loginClient;
        }
        Intrinsics.k("loginClient");
        throw null;
    }

    @Override // androidx.fragment.app.I
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        e0().i(i10, i11, intent);
    }

    @Override // androidx.fragment.app.I
    public final void onCreate(Bundle bundle) {
        Bundle bundleExtra;
        super.onCreate(bundle);
        LoginClient loginClient = bundle == null ? null : (LoginClient) bundle.getParcelable("loginClient");
        if (loginClient == null) {
            loginClient = new LoginClient();
            loginClient.f26811b = -1;
            if (loginClient.f26812c != null) {
                throw new ya.i("Can't set fragment once it is already set.");
            }
            loginClient.f26812c = this;
        } else {
            if (loginClient.f26812c != null) {
                throw new ya.i("Can't set fragment once it is already set.");
            }
            loginClient.f26812c = this;
        }
        this.f16962F = loginClient;
        e0().f26813d = new j(0, this);
        N activity = getActivity();
        if (activity == null) {
            return;
        }
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity != null) {
            this.f16960D = callingActivity.getPackageName();
        }
        Intent intent = activity.getIntent();
        if (intent != null && (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) != null) {
            this.f16961E = (LoginClient.Request) bundleExtra.getParcelable(SentryBaseEvent.JsonKeys.REQUEST);
        }
        AbstractC3615b registerForActivityResult = registerForActivityResult(new C1301e0(2), new j(1, new C0038g(15, this, activity)));
        Intrinsics.c(registerForActivityResult, "registerForActivityResult(\n            ActivityResultContracts.StartActivityForResult(),\n            getLoginMethodHandlerCallback(activity))");
        this.f16963G = registerForActivityResult;
    }

    @Override // androidx.fragment.app.I
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.d(inflater, "inflater");
        View inflate = inflater.inflate(R.layout.com_facebook_login_fragment, viewGroup, false);
        View findViewById = inflate.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        Intrinsics.c(findViewById, "view.findViewById<View>(R.id.com_facebook_login_fragment_progress_bar)");
        this.f16964H = findViewById;
        e0().f26814e = new u(26, this);
        return inflate;
    }

    @Override // androidx.fragment.app.I
    public final void onDestroy() {
        LoginMethodHandler f6 = e0().f();
        if (f6 != null) {
            f6.b();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.I
    public final void onPause() {
        super.onPause();
        View view = getView();
        View findViewById = view == null ? null : view.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.I
    public final void onResume() {
        super.onResume();
        if (this.f16960D == null) {
            Log.e("LoginFragment", "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.");
            N activity = getActivity();
            if (activity == null) {
                return;
            }
            activity.finish();
            return;
        }
        LoginClient e02 = e0();
        LoginClient.Request request = this.f16961E;
        LoginClient.Request request2 = e02.f26816g;
        if ((request2 == null || e02.f26811b < 0) && request != null) {
            r rVar = request.f26833l;
            if (request2 != null) {
                throw new ya.i("Attempted to authorize while a request is pending.");
            }
            Date date = AccessToken.f26711l;
            if (!Vb.c.J() || e02.b()) {
                e02.f26816g = request;
                ArrayList arrayList = new ArrayList();
                i iVar = request.f26822a;
                r rVar2 = r.INSTAGRAM;
                if (rVar != rVar2) {
                    if (iVar.f16952a) {
                        arrayList.add(new GetTokenLoginMethodHandler(e02));
                    }
                    if (!ya.o.m && iVar.f16953b) {
                        arrayList.add(new KatanaProxyLoginMethodHandler(e02));
                    }
                } else if (!ya.o.m && iVar.f16957f) {
                    arrayList.add(new InstagramAppLoginMethodHandler(e02));
                }
                if (iVar.f16956e) {
                    arrayList.add(new CustomTabLoginMethodHandler(e02));
                }
                if (iVar.f16954c) {
                    arrayList.add(new WebViewLoginMethodHandler(e02));
                }
                if (rVar != rVar2 && iVar.f16955d) {
                    arrayList.add(new DeviceAuthMethodHandler(e02));
                }
                Object[] array = arrayList.toArray(new LoginMethodHandler[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                e02.f26810a = (LoginMethodHandler[]) array;
                e02.j();
            }
        }
    }

    @Override // androidx.fragment.app.I
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.d(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putParcelable("loginClient", e0());
    }
}
