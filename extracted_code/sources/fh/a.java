package Fh;

import Xh.l;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.internal.measurement.C2307t3;
import com.google.android.gms.internal.measurement.M3;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import tc.C4874j;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5166a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f5167b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5168c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5169d;

    public /* synthetic */ a(Object obj, boolean z5, C4874j c4874j, int i10) {
        this.f5166a = i10;
        this.f5168c = obj;
        this.f5167b = z5;
        this.f5169d = c4874j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5166a) {
            case 0:
                Ref.ObjectRef objectRef = (Ref.ObjectRef) this.f5168c;
                Activity activity = (Activity) this.f5169d;
                try {
                    ((Intent) objectRef.f50892a).addFlags(268468224);
                    activity.startActivity((Intent) objectRef.f50892a);
                    if (this.f5167b) {
                        Runtime.getRuntime().exit(0);
                    } else {
                        activity.finishAffinity();
                    }
                    return;
                } catch (Exception e10) {
                    Log.e("RestartPlugin", "Restart failed: " + e10.getMessage(), e10);
                    return;
                }
            case 1:
                l lVar = (l) this.f5168c;
                boolean z5 = this.f5167b;
                C4874j c4874j = (C4874j) this.f5169d;
                try {
                    FirebaseAnalytics firebaseAnalytics = lVar.f18383a;
                    if (firebaseAnalytics == null) {
                        Intrinsics.k("analytics");
                        throw null;
                    }
                    M3 m32 = firebaseAnalytics.f33015a;
                    Boolean valueOf = Boolean.valueOf(z5);
                    m32.getClass();
                    m32.c(new C2307t3(m32, valueOf));
                    c4874j.b(null);
                    return;
                } catch (Exception e11) {
                    c4874j.a(e11);
                    return;
                }
            default:
                F1.b.a((Context) this.f5168c, this.f5167b, (C4874j) this.f5169d);
                return;
        }
    }

    public /* synthetic */ a(Ref.ObjectRef objectRef, Activity activity, boolean z5) {
        this.f5166a = 0;
        this.f5168c = objectRef;
        this.f5169d = activity;
        this.f5167b = z5;
    }
}
