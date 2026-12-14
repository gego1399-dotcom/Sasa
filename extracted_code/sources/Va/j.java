package Va;

import A.C0038g;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.fragment.app.p0;
import ci.C1628i;
import ci.S0;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.component.ApmErrorHandler;
import com.checkout.components.interfaces.error.CheckoutError;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.H;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.flutter.map.utils.Convert;
import com.huawei.hms.maps.model.Tile;
import com.huawei.hms.maps.model.TileProvider;
import com.incognia.internal.Czx;
import com.incognia.internal.QYW;
import com.incognia.internal.V2;
import com.incognia.internal.y6;
import com.incognia.internal.yC1;
import com.oppwa.mobile.connect.BuildConfig;
import com.oppwa.mobile.connect.provider.AsyncPaymentActivity;
import de.C2963n;
import dl.N;
import f3.C3266g;
import f3.C3269j;
import hd.E;
import hd.J;
import hd.l0;
import i.InterfaceC3614a;
import i3.RunnableC3658B;
import io.sentry.A1;
import io.sentry.CompositePerformanceCollector;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.ScopeCallback;
import io.sentry.TransactionOptions;
import io.sentry.Y0;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.FeedbackShakeIntegration;
import io.sentry.android.core.G;
import io.sentry.android.core.InternalSentrySdk;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.SentryPerformanceProvider;
import io.sentry.android.core.s0;
import io.sentry.u1;
import io.sentry.v1;
import io.sentry.x1;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import tc.InterfaceC4870f;
import ye.InterfaceC5343a;
import ye.InterfaceC5344b;
import z2.S;

/* loaded from: classes3.dex */
public final /* synthetic */ class j implements InterfaceC3614a, ApmErrorHandler, InterfaceC4870f, InterfaceC5343a, v1.k, OnSuccessListener, TileProvider, p0, Czx, f3.n, A1, ScopeCallback, io.sentry.util.f, s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16958a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16959b;

    public /* synthetic */ j(int i10, Object obj) {
        this.f16958a = i10;
        this.f16959b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x009e  */
    @Override // i.InterfaceC3614a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.Object r11) {
        /*
            r10 = this;
            int r0 = r10.f16958a
            switch(r0) {
                case 1: goto Lb0;
                case 17: goto La6;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r10.f16959b
            O4.q r0 = (O4.C0650q) r0
            r2 = r11
            android.net.Uri r2 = (android.net.Uri) r2
            if (r2 == 0) goto La5
            java.lang.Object r11 = r0.f11148b
            io.sentry.android.core.A0 r11 = (io.sentry.android.core.A0) r11
            java.lang.Object r1 = r0.f11149c
            r7 = r1
            io.sentry.SentryOptions r7 = (io.sentry.SentryOptions) r7
            java.lang.Object r0 = r0.f11150d
            r8 = r0
            android.widget.Button r8 = (android.widget.Button) r8
            io.sentry.SentryFeedbackOptions r9 = r11.f48076e
            android.content.Context r0 = r11.getContext()
            android.content.ContentResolver r1 = r0.getContentResolver()
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4d
            if (r1 == 0) goto L5a
            boolean r0 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L5a
            java.lang.String r0 = "_size"
            int r0 = r1.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L4f
            r3 = -1
            if (r0 == r3) goto L5a
            boolean r3 = r1.isNull(r0)     // Catch: java.lang.Throwable -> L4f
            if (r3 != 0) goto L5a
            long r3 = r1.getLong(r0)     // Catch: java.lang.Throwable -> L4f
            r1.close()     // Catch: java.lang.Throwable -> L4d
            goto L70
        L4d:
            r0 = move-exception
            goto L60
        L4f:
            r0 = move-exception
            r3 = r0
            r1.close()     // Catch: java.lang.Throwable -> L55
            goto L59
        L55:
            r0 = move-exception
            r3.addSuppressed(r0)     // Catch: java.lang.Throwable -> L4d
        L59:
            throw r3     // Catch: java.lang.Throwable -> L4d
        L5a:
            if (r1 == 0) goto L6e
            r1.close()     // Catch: java.lang.Throwable -> L4d
            goto L6e
        L60:
            K0.c.N(r0)
            io.sentry.ILogger r1 = r7.getLogger()
            io.sentry.SentryLevel r3 = io.sentry.SentryLevel.WARNING
            java.lang.String r4 = "Unable to determine the size of the selected screenshot, the attachment size limit is applied when the feedback is captured."
            r1.j(r3, r4, r0)
        L6e:
            r3 = -1
        L70:
            long r0 = r7.getMaxAttachmentSize()
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L9e
            io.sentry.ILogger r0 = r7.getLogger()
            io.sentry.SentryLevel r1 = io.sentry.SentryLevel.WARNING
            long r2 = r7.getMaxAttachmentSize()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "Selected screenshot is larger than the maxAttachmentSize of %d bytes, dropping it."
            r0.n(r1, r3, r2)
            android.content.Context r11 = r11.getContext()
            java.lang.CharSequence r0 = r9.f47957v
            r1 = 0
            android.widget.Toast r11 = android.widget.Toast.makeText(r11, r0, r1)
            r11.show()
            goto La5
        L9e:
            r11.f48080i = r2
            java.lang.CharSequence r11 = r9.u
            r8.setText(r11)
        La5:
            return
        La6:
            java.lang.Object r0 = r10.f16959b
            com.shakebugs.shake.internal.y4 r0 = (com.shakebugs.shake.internal.y4) r0
            android.net.Uri r11 = (android.net.Uri) r11
            com.shakebugs.shake.internal.y4.e0(r0, r11)
            return
        Lb0:
            java.lang.Object r0 = r10.f16959b
            A.g r0 = (A.C0038g) r0
            androidx.activity.result.ActivityResult r11 = (androidx.activity.result.ActivityResult) r11
            r0.invoke(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Va.j.a(java.lang.Object):void");
    }

    @Override // com.incognia.internal.Czx
    public void b(boolean z5, List list) {
        yC1.b((y6) this.f16959b, z5, list);
    }

    @Override // f3.n
    public l0 c(int i10, S s6, int[] iArr) {
        C3269j c3269j = (C3269j) this.f16959b;
        E z5 = J.z();
        for (int i11 = 0; i11 < s6.f58807a; i11++) {
            z5.b(new C3266g(i10, s6, i11, c3269j, iArr[i11]));
        }
        return z5.g();
    }

    @Override // io.sentry.android.core.s0
    public void d() {
        FeedbackShakeIntegration feedbackShakeIntegration = (FeedbackShakeIntegration) this.f16959b;
        WeakReference weakReference = feedbackShakeIntegration.f48160e;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        Boolean bool = G.f48163e.f48167d;
        if (activity == null || feedbackShakeIntegration.f48158c == null || !feedbackShakeIntegration.f48159d || feedbackShakeIntegration.a(activity) || Boolean.TRUE.equals(bool)) {
            return;
        }
        activity.runOnUiThread(new RunnableC3658B(7, feedbackShakeIntegration, activity));
    }

    @Override // io.sentry.A1
    public void e(x1 x1Var) {
        v1 v1Var = (v1) this.f16959b;
        CompositePerformanceCollector compositePerformanceCollector = v1Var.f49652q;
        if (compositePerformanceCollector != null) {
            compositePerformanceCollector.a(x1Var);
        }
        u1 u1Var = v1Var.f49643f;
        TransactionOptions transactionOptions = v1Var.f49653r;
        if (transactionOptions.f48023g == null) {
            if (u1Var.f49585a) {
                v1Var.t(u1Var.f49586b, null);
                return;
            }
            return;
        }
        if (transactionOptions.f48022f) {
            ListIterator listIterator = v1Var.f49640c.listIterator();
            while (listIterator.hasNext()) {
                x1 x1Var2 = (x1) listIterator.next();
                if (!x1Var2.f49684f && x1Var2.f49680b == null) {
                    return;
                }
            }
        }
        v1Var.p();
    }

    @Override // v1.k
    public Object f(v1.i iVar) {
        N n = (N) this.f16959b;
        n.l(new C0038g(18, iVar, n));
        return "Deferred.asListenableFuture";
    }

    @Override // androidx.fragment.app.p0
    public void g(Bundle bundle, String str) {
        ((AsyncPaymentActivity) this.f16959b).a(str, bundle);
    }

    @Override // com.huawei.hms.maps.model.TileProvider
    public Tile getTile(int i10, int i11, int i12) {
        Tile lambda$toTileProvider$0;
        lambda$toTileProvider$0 = Convert.lambda$toTileProvider$0((HashMap) this.f16959b, i10, i11, i12);
        return lambda$toTileProvider$0;
    }

    @Override // io.sentry.util.f
    public Object h() {
        int i10 = this.f16958a;
        Object obj = this.f16959b;
        switch (i10) {
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return ((SentryAndroidOptions) obj).getExecutorService();
            default:
                Y0 y02 = (Y0) obj;
                int i11 = SentryPerformanceProvider.f48230f;
                return y02;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [byte[], java.io.Serializable] */
    public void i(Bitmap bitmap) {
        ai.i iVar = (ai.i) this.f16959b;
        if (bitmap == null) {
            S0.a(iVar, new C1628i("Snapshot failure", "Unable to take snapshot", null));
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        ?? byteArray = byteArrayOutputStream.toByteArray();
        bitmap.recycle();
        S0.b(iVar, byteArray);
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        int i10 = this.f16958a;
        Object obj = this.f16959b;
        switch (i10) {
            case 5:
                Yh.n nVar = (Yh.n) obj;
                HashMap hashMap = Yh.c.f18910c;
                if (!task.m()) {
                    nVar.b(task.i());
                    break;
                } else {
                    nVar.c();
                    break;
                }
            case 9:
                Xh.c cVar = (Xh.c) obj;
                HashMap hashMap2 = ai.m.f19969g;
                Intrinsics.d(task, "task");
                if (!task.m()) {
                    Result.Companion companion = Result.INSTANCE;
                    Exception i11 = task.i();
                    if (i11 == null) {
                        i11 = new Exception("Unknown error");
                    }
                    cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(i11))));
                    break;
                } else {
                    Yd.b bVar = (Yd.b) task.j();
                    Intrinsics.checkNotNull(bVar);
                    ai.n nVar2 = new ai.n(bVar);
                    Result.Companion companion2 = Result.INSTANCE;
                    cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(nVar2.f19976a)));
                    break;
                }
            case 10:
                Xh.c cVar2 = (Xh.c) obj;
                HashMap hashMap3 = ai.m.f19969g;
                Intrinsics.d(task, "task");
                if (!task.m()) {
                    Exception i12 = task.i();
                    Result.Companion companion3 = Result.INSTANCE;
                    cVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new ai.o("firebase_database", i12 != null ? i12.getMessage() : null, null)))));
                    break;
                } else {
                    Result.Companion companion4 = Result.INSTANCE;
                    cVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                    break;
                }
            default:
                H.a((Intent) obj);
                break;
        }
    }

    @Override // com.checkout.components.interfaces.component.ApmErrorHandler
    public void onError(PaymentMethodComponent component, CheckoutError error) {
        G8.o oVar = (G8.o) this.f16959b;
        Intrinsics.d(component, "component");
        Intrinsics.d(error, "error");
        Function2 function2 = oVar.f5630e;
        if (function2 != null) {
            function2.invoke(component, error);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        switch (this.f16958a) {
            case 13:
                ((FirebaseMessaging) this.f16959b).lambda$setNotificationDelegationEnabled$6((Void) obj);
                break;
            default:
                V2.b((QYW) this.f16959b, obj);
                break;
        }
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        int i10 = this.f16958a;
        Object obj = this.f16959b;
        switch (i10) {
            case 23:
                int i11 = ActivityLifecycleIntegration.f48086w;
                iScope.withTransaction(new Ag.b(29, (ITransaction) obj, iScope));
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                InternalSentrySdk.lambda$getCurrentScope$0((AtomicReference) obj, iScope);
                break;
            default:
                ((ITransaction[]) obj)[0] = iScope.getTransaction();
                break;
        }
    }

    public /* synthetic */ j(ActivityLifecycleIntegration activityLifecycleIntegration, ITransaction iTransaction) {
        this.f16958a = 23;
        this.f16959b = iTransaction;
    }

    @Override // ye.InterfaceC5343a
    public void b(InterfaceC5344b interfaceC5344b) {
        switch (this.f16958a) {
            case 6:
                AtomicReference atomicReference = (AtomicReference) ((V2.r) this.f16959b).f16521c;
                if (interfaceC5344b.get() != null) {
                    throw new ClassCastException();
                }
                atomicReference.set(null);
                return;
            case 7:
                interfaceC5344b.get().getClass();
                throw new ClassCastException();
            default:
                ((AtomicReference) ((Ve.a) this.f16959b).f17034c).set((InternalAuthProvider) interfaceC5344b.get());
                return;
        }
    }

    public /* synthetic */ j(ExecutorService executorService, C2963n c2963n) {
        this.f16958a = 7;
        this.f16959b = executorService;
    }
}
