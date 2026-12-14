package io.sentry.android.core.performance;

import Bd.o;
import C4.q;
import Id.v;
import Na.C0622s;
import Na.EnumC0621q;
import Na.InterfaceC0620p;
import Na.z;
import Rh.J;
import android.bluetooth.BluetoothGatt;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.http.SslError;
import android.os.Message;
import android.util.Base64;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebViewClient;
import com.google.firebase.datatransport.TransportRegistrar;
import com.huawei.hms.adapter.internal.AvailableCode;
import io.sentry.DataCategory;
import io.sentry.Hint;
import io.sentry.SentryEvent;
import io.sentry.SentryOptions;
import io.sentry.clientreport.DiscardReason;
import io.sentry.flutter.SentryFlutterPlugin;
import java.lang.reflect.Constructor;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import k3.n;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import mi.F0;
import mi.X0;
import r0.r;
import ub.AbstractC4917a;
import ug.C4946s;
import ug.EnumC4938j;
import ug.EnumC4941m;
import ug.Q;
import ug.S;
import ug.T;
import ya.E;
import za.k;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements io.sentry.util.f, SentryOptions.BeforeSendCallback, gb.h, Sh.b, Id.e, rb.f, InterfaceC0620p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48595a;

    public /* synthetic */ d(int i10) {
        this.f48595a = i10;
    }

    @Override // gb.h
    public void a(Exception exc) {
    }

    @Override // rb.f
    public Object apply(Object obj) {
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            Cursor cursor = rawQuery;
            ArrayList arrayList = new ArrayList();
            while (cursor.moveToNext()) {
                o a2 = jb.i.a();
                a2.S(cursor.getString(1));
                a2.f1975d = AbstractC4917a.b(cursor.getInt(2));
                String string = cursor.getString(3);
                a2.f1974c = string == null ? null : Base64.decode(string, 0);
                arrayList.add(a2.y());
            }
            return arrayList;
        } finally {
            rawQuery.close();
        }
    }

    public Constructor b() {
        switch (this.f48595a) {
            case 4:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(n.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(n.class).getConstructor(null);
        }
    }

    @Override // Sh.b
    public void d(Object obj, J j10) {
        List J10;
        List J11;
        List J12;
        List J13;
        List J14;
        List J15;
        List J16;
        List J17;
        List J18;
        List J19;
        List J20;
        List J21;
        List J22;
        List l10;
        int i10 = 2;
        switch (this.f48595a) {
            case 6:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                Intrinsics.b(obj2, "null cannot be cast to non-null type android.os.Message");
                try {
                    ((Message) obj2).sendToTarget();
                    J10 = kotlin.collections.o.h(null);
                } catch (Throwable th2) {
                    J10 = Zl.b.J(th2);
                }
                j10.k(J10);
                return;
            case 7:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj3 = ((List) obj).get(0);
                Intrinsics.b(obj3, "null cannot be cast to non-null type java.security.cert.Certificate");
                try {
                    try {
                        J11 = kotlin.collections.o.h(((Certificate) obj3).getEncoded());
                    } catch (CertificateEncodingException e10) {
                        throw new RuntimeException(e10);
                    }
                } catch (Throwable th3) {
                    J11 = Zl.b.J(th3);
                }
                j10.k(J11);
                return;
            case 8:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj4 = ((List) obj).get(0);
                Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebChromeClient.CustomViewCallback");
                try {
                    ((WebChromeClient.CustomViewCallback) obj4).onCustomViewHidden();
                    J12 = kotlin.collections.o.h(null);
                } catch (Throwable th4) {
                    J12 = Zl.b.J(th4);
                }
                j10.k(J12);
                return;
            case 9:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj5 = list.get(0);
                Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.GeolocationPermissions.Callback");
                GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj5;
                Object obj6 = list.get(1);
                Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj6;
                Object obj7 = list.get(2);
                Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                boolean booleanValue = ((Boolean) obj7).booleanValue();
                Object obj8 = list.get(3);
                Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                try {
                    callback.invoke(str, booleanValue, ((Boolean) obj8).booleanValue());
                    J13 = kotlin.collections.o.h(null);
                } catch (Throwable th5) {
                    J13 = Zl.b.J(th5);
                }
                j10.k(J13);
                return;
            case 10:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj9 = list2.get(0);
                Intrinsics.b(obj9, "null cannot be cast to non-null type android.webkit.PermissionRequest");
                PermissionRequest permissionRequest = (PermissionRequest) obj9;
                Object obj10 = list2.get(1);
                Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                try {
                    permissionRequest.grant((String[]) ((List) obj10).toArray(new String[0]));
                    J14 = kotlin.collections.o.h(null);
                } catch (Throwable th6) {
                    J14 = Zl.b.J(th6);
                }
                j10.k(J14);
                return;
            case 11:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj11 = ((List) obj).get(0);
                Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.PermissionRequest");
                try {
                    ((PermissionRequest) obj11).deny();
                    J15 = kotlin.collections.o.h(null);
                } catch (Throwable th7) {
                    J15 = Zl.b.J(th7);
                }
                j10.k(J15);
                return;
            case 12:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj12 = ((List) obj).get(0);
                Intrinsics.b(obj12, "null cannot be cast to non-null type android.net.http.SslError");
                try {
                    int primaryError = ((SslError) obj12).getPrimaryError();
                    J16 = kotlin.collections.o.h(primaryError != 0 ? primaryError != 1 ? primaryError != 2 ? primaryError != 3 ? primaryError != 4 ? primaryError != 5 ? F0.f51932i : F0.f51929f : F0.f51926c : F0.f51931h : F0.f51928e : F0.f51927d : F0.f51930g);
                } catch (Throwable th8) {
                    J16 = Zl.b.J(th8);
                }
                j10.k(J16);
                return;
            case 13:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj13 = ((List) obj).get(0);
                Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.SslErrorHandler");
                try {
                    ((SslErrorHandler) obj13).cancel();
                    J17 = kotlin.collections.o.h(null);
                } catch (Throwable th9) {
                    J17 = Zl.b.J(th9);
                }
                j10.k(J17);
                return;
            case 14:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj14 = ((List) obj).get(0);
                Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.SslErrorHandler");
                try {
                    ((SslErrorHandler) obj14).proceed();
                    J18 = kotlin.collections.o.h(null);
                } catch (Throwable th10) {
                    J18 = Zl.b.J(th10);
                }
                j10.k(J18);
                return;
            case 15:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list3 = (List) obj;
                Object obj15 = list3.get(0);
                Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                WebSettings webSettings = (WebSettings) obj15;
                Object obj16 = list3.get(1);
                Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                try {
                    q.d(webSettings, ((Boolean) obj16).booleanValue());
                    J19 = kotlin.collections.o.h(null);
                } catch (Throwable th11) {
                    J19 = Zl.b.J(th11);
                }
                j10.k(J19);
                return;
            case 16:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj17 = ((List) obj).get(0);
                Intrinsics.b(obj17, "null cannot be cast to non-null type android.webkit.WebStorage");
                try {
                    ((WebStorage) obj17).deleteAllData();
                    J20 = kotlin.collections.o.h(null);
                } catch (Throwable th12) {
                    J20 = Zl.b.J(th12);
                }
                j10.k(J20);
                return;
            case 17:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list4 = (List) obj;
                Object obj18 = list4.get(0);
                Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebViewClient");
                WebViewClient webViewClient = (WebViewClient) obj18;
                Object obj19 = list4.get(1);
                Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                boolean booleanValue2 = ((Boolean) obj19).booleanValue();
                try {
                } catch (Throwable th13) {
                    J21 = Zl.b.J(th13);
                }
                if (!(webViewClient instanceof X0)) {
                    throw new IllegalStateException("This WebViewClient doesn't support setting the returnValueForShouldOverrideUrlLoading.");
                }
                ((X0) webViewClient).a(booleanValue2);
                J21 = kotlin.collections.o.h(null);
                j10.k(J21);
                return;
            case 18:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj20 = ((List) obj).get(0);
                Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.String");
                try {
                    J22 = kotlin.collections.o.h(Boolean.valueOf(C4.d.b((String) obj20)));
                } catch (Throwable th14) {
                    J22 = Zl.b.J(th14);
                }
                j10.k(J22);
                return;
            case 19:
            case 20:
            case 21:
            case 22:
            default:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj21 = ((List) obj).get(0);
                Intrinsics.b(obj21, "null cannot be cast to non-null type com.navideck.universal_ble.BleLogLevel");
                try {
                    T.e((EnumC4941m) obj21);
                    l10 = kotlin.collections.o.h(null);
                } catch (Throwable th15) {
                    l10 = r.l(th15);
                }
                j10.k(l10);
                return;
            case 23:
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list5 = (List) obj;
                Object obj22 = list5.get(0);
                Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj22;
                Object obj23 = list5.get(1);
                Intrinsics.b(obj23, "null cannot be cast to non-null type com.navideck.universal_ble.BleConnectionPriority");
                EnumC4938j enumC4938j = (EnumC4938j) obj23;
                ai.i iVar = new ai.i(j10, 15);
                try {
                    BluetoothGatt j11 = S.j(str2);
                    int ordinal = enumC4938j.ordinal();
                    if (ordinal == 0) {
                        i10 = 0;
                    } else if (ordinal == 1) {
                        i10 = 1;
                    } else if (ordinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (j11.requestConnectionPriority(i10)) {
                        Result.Companion companion = Result.INSTANCE;
                        iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        return;
                    } else {
                        Result.Companion companion2 = Result.INSTANCE;
                        iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(S.a(Q.f55573d, "requestConnectionPriority returned false", null)))));
                        return;
                    }
                } catch (C4946s e11) {
                    Result.Companion companion3 = Result.INSTANCE;
                    iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(e11))));
                    return;
                } catch (Exception e12) {
                    Result.Companion companion4 = Result.INSTANCE;
                    iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(S.a(Q.f55573d, "requestConnectionPriority failed", e12.toString())))));
                    return;
                }
        }
    }

    @Override // Na.InterfaceC0620p
    public void e(boolean z5) {
        int i10 = 1;
        switch (this.f48595a) {
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                if (z5 && E.a()) {
                    C0622s c0622s = C0622s.f10707a;
                    C0622s.a(new Pa.d(0), EnumC0621q.CrashReport);
                    C0622s.a(new Pa.d(i10), EnumC0621q.ErrorReport);
                    C0622s.a(new Pa.d(2), EnumC0621q.AnrReport);
                    break;
                }
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                if (z5) {
                    z.f10743e.add(new k());
                    z.c();
                    break;
                }
                break;
            default:
                if (z5) {
                    ya.o.f58441k = true;
                    break;
                }
                break;
        }
    }

    @Override // io.sentry.SentryOptions.BeforeSendCallback
    public SentryEvent execute(SentryEvent sentryEvent, Hint hint) {
        SentryEvent sentryEvent2;
        sentryEvent2 = SentryFlutterPlugin.Companion.setupBeforeSend$lambda$0(sentryEvent, hint);
        return sentryEvent2;
    }

    @Override // Id.e
    public Object g(v vVar) {
        gb.g lambda$getComponents$0;
        gb.g lambda$getComponents$1;
        gb.g lambda$getComponents$2;
        switch (this.f48595a) {
            case 19:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(vVar);
                return lambda$getComponents$0;
            case 20:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(vVar);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(vVar);
                return lambda$getComponents$2;
        }
    }

    @Override // io.sentry.util.f
    public Object h() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (DiscardReason discardReason : DiscardReason.values()) {
            for (DataCategory dataCategory : DataCategory.values()) {
                concurrentHashMap.put(new io.sentry.clientreport.c(discardReason.getReason(), dataCategory.getCategory()), new AtomicLong(0L));
            }
        }
        return Collections.unmodifiableMap(concurrentHashMap);
    }

    public /* synthetic */ d(int i10, Object obj) {
        this.f48595a = i10;
    }
}
