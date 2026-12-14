package Xh;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.C2278q3;
import com.google.android.gms.internal.measurement.M3;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import tc.C4874j;

/* loaded from: classes4.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18377a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f18378b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f18379c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4874j f18380d;

    public /* synthetic */ j(l lVar, Map map, C4874j c4874j) {
        this.f18379c = lVar;
        this.f18378b = map;
        this.f18380d = c4874j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18377a) {
            case 0:
                l lVar = this.f18379c;
                Map map = this.f18378b;
                C4874j c4874j = this.f18380d;
                try {
                    FirebaseAnalytics firebaseAnalytics = lVar.f18383a;
                    if (firebaseAnalytics == null) {
                        Intrinsics.k("analytics");
                        throw null;
                    }
                    Bundle a2 = l.a(map);
                    if (a2 != null) {
                        a2 = new Bundle(a2);
                    }
                    M3 m32 = firebaseAnalytics.f33015a;
                    m32.getClass();
                    m32.c(new C2278q3(m32, a2, 2));
                    c4874j.b(null);
                    return;
                } catch (Exception e10) {
                    c4874j.a(e10);
                    return;
                }
            default:
                Map map2 = this.f18378b;
                l lVar2 = this.f18379c;
                C4874j c4874j2 = this.f18380d;
                try {
                    Boolean bool = (Boolean) map2.get("adStorageConsentGranted");
                    Boolean bool2 = (Boolean) map2.get("analyticsStorageConsentGranted");
                    Boolean bool3 = (Boolean) map2.get("adPersonalizationSignalsConsentGranted");
                    Boolean bool4 = (Boolean) map2.get("adUserDataConsentGranted");
                    HashMap hashMap = new HashMap();
                    Ed.a aVar = Ed.a.f4231b;
                    Ed.a aVar2 = Ed.a.f4230a;
                    if (bool != null) {
                        hashMap.put(Ed.b.f4233a, bool.booleanValue() ? aVar2 : aVar);
                    }
                    if (bool2 != null) {
                        hashMap.put(Ed.b.f4234b, bool2.booleanValue() ? aVar2 : aVar);
                    }
                    if (bool3 != null) {
                        hashMap.put(Ed.b.f4236d, bool3.booleanValue() ? aVar2 : aVar);
                    }
                    if (bool4 != null) {
                        Ed.b bVar = Ed.b.f4235c;
                        if (bool4.booleanValue()) {
                            aVar = aVar2;
                        }
                        hashMap.put(bVar, aVar);
                    }
                    FirebaseAnalytics firebaseAnalytics2 = lVar2.f18383a;
                    if (firebaseAnalytics2 == null) {
                        Intrinsics.k("analytics");
                        throw null;
                    }
                    firebaseAnalytics2.a(hashMap);
                    c4874j2.b(null);
                    return;
                } catch (Exception e11) {
                    c4874j2.a(e11);
                    return;
                }
        }
    }

    public /* synthetic */ j(Map map, l lVar, C4874j c4874j) {
        this.f18378b = map;
        this.f18379c = lVar;
        this.f18380d = c4874j;
    }
}
