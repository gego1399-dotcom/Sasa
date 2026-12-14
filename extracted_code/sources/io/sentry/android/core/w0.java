package io.sentry.android.core;

import I2.C0496n;
import I2.C0497o;
import O4.C0650q;
import R1.InterfaceC0779x;
import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.DeadObjectException;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import androidx.activity.result.ActivityResult;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import com.checkout.components.redirecthandler.customtab.RedirectAuthTabActivity;
import com.checkout.components.wallet.wrapper.GooglePayViewModel;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.oppwa.mobile.connect.checkout.uicomponent.card.CardUiViewModel;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.provider.listener.BinInfoListener;
import com.oppwa.mobile.connect.provider.model.BinInfo;
import i.InterfaceC3614a;
import i3.RunnableC3658B;
import io.sentry.C3842b;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.PropagationContext;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryOptions;
import io.sentry.protocol.SentryId;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import o2.BinderC4484i;
import o2.BinderC4485j;
import r9.AbstractC4707e;
import r9.C4705c;
import r9.C4716n;
import sb.InterfaceC4798b;
import sh.C4804a;
import tc.InterfaceC4870f;
import ug.C4931c0;
import ug.C4946s;
import wc.C5098a;

/* loaded from: classes4.dex */
public final /* synthetic */ class w0 implements s0, ScopeCallback, Scope.IWithPropagationContext, InterfaceC3614a, ji.z, v1.k, InterfaceC4798b, rb.f, InterfaceC4870f, InterfaceC0779x, Sh.c, BinInfoListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48684a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f48685b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48686c;

    public /* synthetic */ w0(int i10, Object obj, Object obj2) {
        this.f48684a = i10;
        this.f48685b = obj;
        this.f48686c = obj2;
    }

    @Override // sb.InterfaceC4798b
    public Object A() {
        switch (this.f48684a) {
            case 7:
                Wd.d dVar = (Wd.d) this.f48685b;
                Iterable iterable = (Iterable) this.f48686c;
                rb.h hVar = (rb.h) ((rb.d) dVar.f17988c);
                hVar.getClass();
                if (iterable.iterator().hasNext()) {
                    hVar.a().compileStatement("DELETE FROM events WHERE _id in " + rb.h.g(iterable)).execute();
                    break;
                }
                break;
            default:
                Wd.d dVar2 = (Wd.d) this.f48685b;
                for (Map.Entry entry : ((HashMap) this.f48686c).entrySet()) {
                    ((rb.h) ((rb.c) dVar2.f17994i)).e(((Integer) entry.getValue()).intValue(), mb.c.INVALID_PAYLOD, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // R1.InterfaceC0779x
    public R1.H0 C(R1.H0 h02, View view) {
        R1.H0 addInAppMessageViewToViewGroup$lambda$12;
        addInAppMessageViewToViewGroup$lambda$12 = DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$12((DefaultInAppMessageViewWrapper) this.f48685b, (View) this.f48686c, view, h02);
        return addInAppMessageViewToViewGroup$lambda$12;
    }

    @Override // i.InterfaceC3614a
    public void a(Object obj) {
        int i10 = this.f48684a;
        Object obj2 = this.f48686c;
        Object obj3 = this.f48685b;
        switch (i10) {
            case 3:
                GooglePayViewModel.a((GooglePayViewModel) obj3, (Function2) obj2, (C5098a) obj);
                break;
            default:
                RedirectAuthTabActivity redirectAuthTabActivity = (RedirectAuthTabActivity) obj2;
                ActivityResult result = (ActivityResult) obj;
                int i11 = RedirectAuthTabActivity.f26328v;
                Intrinsics.d(result, "result");
                LinkedHashMap linkedHashMap = AbstractC4707e.f54537a;
                C4705c c4705c = new C4705c(result);
                C4716n c4716n = (C4716n) AbstractC4707e.f54537a.remove((String) obj3);
                if (c4716n != null) {
                    c4716n.f54578b.invoke(c4705c);
                }
                redirectAuthTabActivity.finish();
                break;
        }
    }

    @Override // io.sentry.Scope.IWithPropagationContext
    public void accept(PropagationContext propagationContext) {
        IScope iScope = (IScope) this.f48685b;
        SentryOptions sentryOptions = (SentryOptions) this.f48686c;
        C3842b c3842b = propagationContext.f47913e;
        if (c3842b.f48994f) {
            PropagationContext propagationContext2 = iScope.getPropagationContext();
            SentryId replayId = iScope.getReplayId();
            c3842b.d("sentry-trace_id", propagationContext2.f47909a.toString());
            c3842b.d("sentry-public_key", sentryOptions.retrieveParsedDsn().f47767b);
            c3842b.d("sentry-release", sentryOptions.getRelease());
            c3842b.d("sentry-environment", sentryOptions.getEnvironment());
            if (!SentryId.EMPTY_ID.equals(replayId)) {
                c3842b.d("sentry-replay_id", replayId.toString());
            }
            c3842b.d("sentry-org_id", sentryOptions.getEffectiveOrgId());
            c3842b.d("sentry-transaction", null);
            if (c3842b.f48994f) {
                c3842b.f48991c = null;
            }
            c3842b.d("sentry-sampled", null);
            c3842b.f48994f = false;
        }
    }

    @Override // rb.f
    public Object apply(Object obj) {
        rb.h hVar = (rb.h) this.f48685b;
        jb.i iVar = (jb.i) this.f48686c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        rb.a aVar = hVar.f54601d;
        ArrayList d7 = hVar.d(sQLiteDatabase, iVar, aVar.f54586b);
        for (gb.d dVar : gb.d.values()) {
            if (dVar != iVar.f49999c) {
                int size = aVar.f54586b - d7.size();
                if (size <= 0) {
                    break;
                }
                d7.addAll(hVar.d(sQLiteDatabase, iVar.b(dVar), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < d7.size(); i10++) {
            sb2.append(((rb.b) d7.get(i10)).f54590a);
            if (i10 < d7.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{SentryBaseEvent.JsonKeys.EVENT_ID, "name", AppMeasurementSdk.ConditionalUserProperty.VALUE}, sb2.toString(), null, null, null, null);
        try {
            Cursor cursor = query;
            while (cursor.moveToNext()) {
                long j10 = cursor.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j10));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j10), set);
                }
                set.add(new rb.g(cursor.getString(1), cursor.getString(2)));
            }
            query.close();
            ListIterator listIterator = d7.listIterator();
            while (listIterator.hasNext()) {
                rb.b bVar = (rb.b) listIterator.next();
                long j11 = bVar.f54590a;
                if (hashMap.containsKey(Long.valueOf(j11))) {
                    C2.G c2 = bVar.f54592c.c();
                    for (rb.g gVar : (Set) hashMap.get(Long.valueOf(j11))) {
                        c2.a(gVar.f54595a, gVar.f54596b);
                    }
                    listIterator.set(new rb.b(j11, bVar.f54591b, c2.b()));
                }
            }
            return d7;
        } catch (Throwable th2) {
            query.close();
            throw th2;
        }
    }

    @Override // io.sentry.android.core.s0
    public void d() {
        Activity activity;
        A0 a02 = (A0) this.f48685b;
        WeakReference weakReference = (WeakReference) this.f48686c;
        if (Sentry.getCurrentScopes().getOptions().getFeedbackOptions().f47959x.isOnShakeEnabled() || (activity = (Activity) weakReference.get()) == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        activity.runOnUiThread(new RunnableC3658B(8, a02, activity));
    }

    @Override // v1.k
    public Object f(v1.i iVar) {
        switch (this.f48684a) {
            case 5:
                S0.C0 c0 = (S0.C0) this.f48685b;
                try {
                    ((Xl.b) ((Xl.d) c0.f14639d)).F0((String) this.f48686c, new BinderC4484i(c0, iVar));
                    synchronized (c0.f14638c) {
                        ((Set) c0.f14640e).add(iVar);
                    }
                    return "evaluateJavascript Future";
                } catch (DeadObjectException e10) {
                    iVar.b(c0.r(e10).a());
                    return "evaluateJavascript Future";
                } catch (RemoteException e11) {
                    e = e11;
                    Exception exc = e;
                    c0.r(exc);
                    throw AbstractC2083t.r(exc);
                } catch (RuntimeException e12) {
                    e = e12;
                    Exception exc2 = e;
                    c0.r(exc2);
                    throw AbstractC2083t.r(exc2);
                }
            default:
                S0.C0 c02 = (S0.C0) this.f48685b;
                byte[] bArr = (byte[]) this.f48686c;
                BinderC4485j binderC4485j = new BinderC4485j(c02, iVar);
                try {
                    ExecutorService executorService = ((o2.o) c02.f14637b).f53373c.f53388h;
                    ParcelFileDescriptor[] createPipe = ParcelFileDescriptor.createPipe();
                    ParcelFileDescriptor parcelFileDescriptor = createPipe[0];
                    ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(createPipe[1]);
                    try {
                        executorService.execute(new RunnableC3658B(29, bArr, autoCloseOutputStream));
                        AssetFileDescriptor assetFileDescriptor = new AssetFileDescriptor(parcelFileDescriptor, 0L, bArr.length);
                        try {
                            try {
                                ((Xl.b) ((Xl.d) c02.f14639d)).G0(assetFileDescriptor, binderC4485j);
                                synchronized (c02.f14638c) {
                                    ((Set) c02.f14640e).add(iVar);
                                }
                            } finally {
                            }
                        } catch (DeadObjectException e13) {
                            iVar.b(c02.r(e13).a());
                        } catch (RemoteException e14) {
                            e = e14;
                            Exception exc3 = e;
                            c02.r(exc3);
                            throw AbstractC2083t.r(exc3);
                        } catch (RuntimeException e15) {
                            e = e15;
                            Exception exc32 = e;
                            c02.r(exc32);
                            throw AbstractC2083t.r(exc32);
                        }
                        assetFileDescriptor.close();
                        return "evaluateJavascript Future";
                    } catch (RejectedExecutionException e16) {
                        try {
                            autoCloseOutputStream.close();
                            throw e16;
                        } catch (IOException unused) {
                            throw e16;
                        }
                    }
                } catch (IOException e17) {
                    throw new UncheckedIOException(e17);
                }
        }
    }

    @Override // ji.z
    public I2.I get() {
        Context context = (Context) this.f48685b;
        ji.y yVar = (ji.y) this.f48686c;
        f3.q qVar = new f3.q(context);
        C0497o c0497o = new C0497o(context);
        P4.y.x(!c0497o.f7325z);
        c0497o.f7307e = new C0496n(1, qVar);
        c0497o.b(yVar.j(context));
        return c0497o.a();
    }

    @Override // Sh.c
    public void k(Object obj) {
        int i10 = this.f48684a;
        Object obj2 = this.f48686c;
        Object obj3 = this.f48685b;
        switch (i10) {
            case 13:
                ug.d0 d0Var = (ug.d0) obj3;
                String channelName = (String) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    d0Var.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", A.B.m("Unable to establish connection on channel: '", channelName, "'."), "")))));
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        d0Var.invoke(Result.m65boximpl(Result.m66constructorimpl((ug.E) list.get(0))));
                        break;
                    } else {
                        Result.Companion companion2 = Result.INSTANCE;
                        Object obj4 = list.get(0);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list.get(1);
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                        d0Var.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj4, (String) obj5, (String) list.get(2))))));
                        break;
                    }
                }
            case 14:
                I.t0 t0Var = (I.t0) obj3;
                String channelName2 = (String) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Intrinsics.d(channelName2, "channelName");
                    t0Var.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", A.B.m("Unable to establish connection on channel: '", channelName2, "'."), "")))));
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        t0Var.invoke(Result.m65boximpl(Result.m66constructorimpl((ug.E) list2.get(0))));
                        break;
                    } else {
                        Result.Companion companion4 = Result.INSTANCE;
                        Object obj6 = list2.get(0);
                        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list2.get(1);
                        Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                        t0Var.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj6, (String) obj7, (String) list2.get(2))))));
                        break;
                    }
                }
            case 15:
                D.t0 t0Var2 = (D.t0) obj3;
                String channelName3 = (String) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion5 = Result.INSTANCE;
                    Intrinsics.d(channelName3, "channelName");
                    t0Var2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", A.B.m("Unable to establish connection on channel: '", channelName3, "'."), "")))));
                    break;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() <= 1) {
                        t0Var2.invoke(Result.m65boximpl(Result.m66constructorimpl((ug.B) list3.get(0))));
                        break;
                    } else {
                        Result.Companion companion6 = Result.INSTANCE;
                        Object obj8 = list3.get(0);
                        Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list3.get(1);
                        Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.String");
                        t0Var2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj8, (String) obj9, (String) list3.get(2))))));
                        break;
                    }
                }
            default:
                C4931c0 c4931c0 = (C4931c0) obj3;
                String channelName4 = (String) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion7 = Result.INSTANCE;
                    Intrinsics.d(channelName4, "channelName");
                    c4931c0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s("channel-error", A.B.m("Unable to establish connection on channel: '", channelName4, "'."), "")))));
                    break;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        c4931c0.invoke(Result.m65boximpl(Result.m66constructorimpl((ug.B) list4.get(0))));
                        break;
                    } else {
                        Result.Companion companion8 = Result.INSTANCE;
                        Object obj10 = list4.get(0);
                        Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = list4.get(1);
                        Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.String");
                        c4931c0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4946s((String) obj10, (String) obj11, (String) list4.get(2))))));
                        break;
                    }
                }
        }
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        C4804a c4804a = (C4804a) this.f48685b;
        io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) this.f48686c;
        if (task.m()) {
            c4804a.f54889d = (ReviewInfo) task.j();
            aVar.success(Boolean.TRUE);
        } else {
            Log.w("InAppReviewPlugin", "onComplete: Unsuccessfully requested review flow");
            aVar.success(Boolean.FALSE);
        }
    }

    @Override // com.oppwa.mobile.connect.provider.listener.BinInfoListener
    public void onResult(BinInfo binInfo, PaymentError paymentError) {
        ((CardUiViewModel) this.f48685b).a((String) this.f48686c, binInfo, paymentError);
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        iScope.withTransaction(new C0650q((io.sentry.android.core.internal.gestures.g) this.f48685b, iScope, (ITransaction) this.f48686c, 8));
    }
}
