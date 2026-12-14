package Ra;

import A2.k;
import Na.C0622s;
import Na.EnumC0621q;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import java.lang.Thread;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;
import org.json.JSONArray;
import xe.C5200d;
import ya.E;
import ya.o;
import za.f;

/* loaded from: classes.dex */
public final class a implements Thread.UncaughtExceptionHandler {

    /* renamed from: b, reason: collision with root package name */
    public static final C5200d f13924b = new C5200d(5);

    /* renamed from: c, reason: collision with root package name */
    public static a f13925c;

    /* renamed from: a, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f13926a;

    public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f13926a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread t9, Throwable e10) {
        HashMap hashMap;
        EnumC0621q feature;
        Intrinsics.d(t9, "t");
        Intrinsics.d(e10, "e");
        Throwable th2 = null;
        Throwable th3 = e10;
        while (true) {
            if (th3 == null || th3 == th2) {
                break;
            }
            StackTraceElement[] stackTrace = th3.getStackTrace();
            Intrinsics.c(stackTrace, "t.stackTrace");
            int length = stackTrace.length;
            int i10 = 0;
            while (i10 < length) {
                StackTraceElement element = stackTrace[i10];
                i10++;
                Intrinsics.c(element, "element");
                if (k.I(element)) {
                    if (f.f59094b) {
                        HashSet hashSet = new HashSet();
                        StackTraceElement[] stackTrace2 = e10.getStackTrace();
                        Intrinsics.c(stackTrace2, "e.stackTrace");
                        for (StackTraceElement stackTraceElement : stackTrace2) {
                            C0622s c0622s = C0622s.f10707a;
                            String className = stackTraceElement.getClassName();
                            Intrinsics.c(className, "it.className");
                            synchronized (C0622s.f10707a) {
                                hashMap = C0622s.f10708b;
                                if (hashMap.isEmpty()) {
                                    hashMap.put(EnumC0621q.AAM, new String[]{"com.facebook.appevents.aam."});
                                    hashMap.put(EnumC0621q.CodelessEvents, new String[]{"com.facebook.appevents.codeless."});
                                    hashMap.put(EnumC0621q.CloudBridge, new String[]{"com.facebook.appevents.cloudbridge."});
                                    hashMap.put(EnumC0621q.ErrorReport, new String[]{"com.facebook.internal.instrument.errorreport."});
                                    hashMap.put(EnumC0621q.AnrReport, new String[]{"com.facebook.internal.instrument.anrreport."});
                                    hashMap.put(EnumC0621q.PrivacyProtection, new String[]{"com.facebook.appevents.ml."});
                                    hashMap.put(EnumC0621q.SuggestedEvents, new String[]{"com.facebook.appevents.suggestedevents."});
                                    hashMap.put(EnumC0621q.RestrictiveDataFiltering, new String[]{"com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager"});
                                    hashMap.put(EnumC0621q.IntelligentIntegrity, new String[]{"com.facebook.appevents.integrity.IntegrityManager"});
                                    hashMap.put(EnumC0621q.ProtectedMode, new String[]{"com.facebook.appevents.integrity.ProtectedModeManager"});
                                    hashMap.put(EnumC0621q.MACARuleMatching, new String[]{"com.facebook.appevents.integrity.MACARuleMatchingManager"});
                                    hashMap.put(EnumC0621q.EventDeactivation, new String[]{"com.facebook.appevents.eventdeactivation."});
                                    hashMap.put(EnumC0621q.OnDeviceEventProcessing, new String[]{"com.facebook.appevents.ondeviceprocessing."});
                                    hashMap.put(EnumC0621q.IapLogging, new String[]{"com.facebook.appevents.iap."});
                                    hashMap.put(EnumC0621q.Monitoring, new String[]{"com.facebook.internal.logging.monitor"});
                                }
                            }
                            Iterator it = hashMap.entrySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    feature = EnumC0621q.Unknown;
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                feature = (EnumC0621q) entry.getKey();
                                String[] strArr = (String[]) entry.getValue();
                                int length2 = strArr.length;
                                int i11 = 0;
                                while (i11 < length2) {
                                    String str = strArr[i11];
                                    i11++;
                                    if (p.m1(className, str, false)) {
                                        break;
                                    }
                                }
                            }
                            if (feature != EnumC0621q.Unknown) {
                                C0622s c0622s2 = C0622s.f10707a;
                                Intrinsics.d(feature, "feature");
                                o.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).edit().putString(Intrinsics.j(feature, "FBSDKFeature"), "16.2.0").apply();
                                hashSet.add(feature.toString());
                            }
                        }
                        HashSet hashSet2 = o.f58431a;
                        if (E.a() && !hashSet.isEmpty()) {
                            AbstractC2205j0.m(new JSONArray((Collection) hashSet)).d();
                        }
                    }
                    AbstractC2205j0.l(e10).d();
                }
            }
            th2 = th3;
            th3 = th3.getCause();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f13926a;
        if (uncaughtExceptionHandler == null) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(t9, e10);
    }
}
