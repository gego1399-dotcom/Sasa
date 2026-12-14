package Na;

import Rd.A0;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v;
import com.facebook.AccessToken;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LNa/k;", "Landroidx/fragment/app/v;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* renamed from: Na.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0615k extends DialogInterfaceOnCancelListenerC1322v {

    /* renamed from: D, reason: collision with root package name */
    public Dialog f10668D;

    public final void f0(Bundle bundle, ya.i iVar) {
        androidx.fragment.app.N activity = getActivity();
        if (activity == null) {
            return;
        }
        ArrayList arrayList = H.f10607a;
        Intent intent = activity.getIntent();
        Intrinsics.c(intent, "fragmentActivity.intent");
        activity.setResult(iVar == null ? -1 : 0, H.d(intent, bundle, iVar));
        activity.finish();
    }

    @Override // androidx.fragment.app.I, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.d(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if ((this.f10668D instanceof Y) && isResumed()) {
            Dialog dialog = this.f10668D;
            if (dialog == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.WebDialog");
            }
            ((Y) dialog).d();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v, androidx.fragment.app.I
    public final void onCreate(Bundle bundle) {
        androidx.fragment.app.N activity;
        String string;
        Y y6;
        super.onCreate(bundle);
        if (this.f10668D == null && (activity = getActivity()) != null) {
            Intent intent = activity.getIntent();
            ArrayList arrayList = H.f10607a;
            Intrinsics.c(intent, "intent");
            final int i10 = 0;
            int intExtra = intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
            Bundle extras = (!ArraysKt.s(H.f10609c, Integer.valueOf(intExtra)) || intExtra < 20140701) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
            if (extras == null ? false : extras.getBoolean("is_fallback", false)) {
                string = extras != null ? extras.getString("url") : null;
                if (P4.y.l0(string)) {
                    HashSet hashSet = ya.o.f58431a;
                    activity.finish();
                    return;
                }
                final int i11 = 1;
                String format = String.format("fb%s://bridge/", Arrays.copyOf(new Object[]{ya.o.b()}, 1));
                int i12 = DialogC0619o.f10676o;
                if (string == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                Y.b(activity);
                A0.R();
                int i13 = Y.m;
                if (i13 == 0) {
                    A0.R();
                    i13 = Y.m;
                }
                DialogC0619o dialogC0619o = new DialogC0619o(activity, i13);
                dialogC0619o.f10635a = string;
                dialogC0619o.f10636b = format;
                dialogC0619o.f10637c = new T(this) { // from class: Na.j

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ C0615k f10667b;

                    {
                        this.f10667b = this;
                    }

                    @Override // Na.T
                    public final void n(Bundle bundle2, ya.i iVar) {
                        switch (i11) {
                            case 0:
                                C0615k this$0 = this.f10667b;
                                Intrinsics.d(this$0, "this$0");
                                this$0.f0(bundle2, iVar);
                                break;
                            default:
                                C0615k this$02 = this.f10667b;
                                Intrinsics.d(this$02, "this$0");
                                androidx.fragment.app.N activity2 = this$02.getActivity();
                                if (activity2 != null) {
                                    Intent intent2 = new Intent();
                                    if (bundle2 == null) {
                                        bundle2 = new Bundle();
                                    }
                                    intent2.putExtras(bundle2);
                                    activity2.setResult(-1, intent2);
                                    activity2.finish();
                                    break;
                                }
                                break;
                        }
                    }
                };
                y6 = dialogC0619o;
            } else {
                String string2 = extras == null ? null : extras.getString("action");
                Bundle bundle2 = extras == null ? null : extras.getBundle("params");
                if (P4.y.l0(string2)) {
                    HashSet hashSet2 = ya.o.f58431a;
                    activity.finish();
                    return;
                }
                if (string2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                Date date = AccessToken.f26711l;
                AccessToken y10 = Vb.c.y();
                string = Vb.c.J() ? null : ya.o.b();
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                T t9 = new T(this) { // from class: Na.j

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ C0615k f10667b;

                    {
                        this.f10667b = this;
                    }

                    @Override // Na.T
                    public final void n(Bundle bundle22, ya.i iVar) {
                        switch (i10) {
                            case 0:
                                C0615k this$0 = this.f10667b;
                                Intrinsics.d(this$0, "this$0");
                                this$0.f0(bundle22, iVar);
                                break;
                            default:
                                C0615k this$02 = this.f10667b;
                                Intrinsics.d(this$02, "this$0");
                                androidx.fragment.app.N activity2 = this$02.getActivity();
                                if (activity2 != null) {
                                    Intent intent2 = new Intent();
                                    if (bundle22 == null) {
                                        bundle22 = new Bundle();
                                    }
                                    intent2.putExtras(bundle22);
                                    activity2.setResult(-1, intent2);
                                    activity2.finish();
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (y10 != null) {
                    bundle2.putString(HiAnalyticsConstant.BI_KEY_APP_ID, y10.f26719h);
                    bundle2.putString("access_token", y10.f26716e);
                } else {
                    bundle2.putString(HiAnalyticsConstant.BI_KEY_APP_ID, string);
                }
                Y.b(activity);
                y6 = new Y(activity, string2, bundle2, Va.r.FACEBOOK, t9);
            }
            this.f10668D = y6;
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f10668D;
        if (dialog != null) {
            if (dialog != null) {
                return dialog;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.app.Dialog");
        }
        f0(null, null);
        setShowsDialog(false);
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.c(onCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return onCreateDialog;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v, androidx.fragment.app.I
    public final void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.I
    public final void onResume() {
        super.onResume();
        Dialog dialog = this.f10668D;
        if (dialog instanceof Y) {
            if (dialog == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.WebDialog");
            }
            ((Y) dialog).d();
        }
    }
}
