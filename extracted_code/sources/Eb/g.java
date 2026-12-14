package Eb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.I;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.measurement.internal.zzah;
import com.google.android.gms.measurement.internal.zzr;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import com.google.firebase.messaging.ServiceStarter;
import java.lang.ref.SoftReference;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import nc.C4390i0;
import nc.C4394j1;
import nc.InterfaceC4355C;
import nc.S;

/* loaded from: classes3.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4175a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f4176b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4177c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4179e;

    public /* synthetic */ g(FirebaseInstanceIdReceiver firebaseInstanceIdReceiver, Intent intent, Context context, boolean z5, BroadcastReceiver.PendingResult pendingResult) {
        this.f4177c = intent;
        this.f4178d = context;
        this.f4176b = z5;
        this.f4179e = pendingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Executor executor;
        int i10;
        AtomicReference atomicReference;
        C4394j1 c4394j1;
        InterfaceC4355C interfaceC4355C;
        switch (this.f4175a) {
            case 0:
                Intent intent = (Intent) this.f4177c;
                Context context = (Context) this.f4178d;
                boolean z5 = this.f4176b;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f4179e;
                try {
                    Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
                    Intent intent2 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
                    if (intent2 != null) {
                        i10 = FirebaseInstanceIdReceiver.a(intent2);
                    } else {
                        Bundle extras = intent.getExtras();
                        int i11 = ServiceStarter.ERROR_UNKNOWN;
                        if (extras != null) {
                            Executor executor2 = null;
                            CloudMessage cloudMessage = new CloudMessage(intent);
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            synchronized (FirebaseInstanceIdReceiver.class) {
                                try {
                                    SoftReference softReference = FirebaseInstanceIdReceiver.f33034b;
                                    if (softReference != null) {
                                        executor2 = (Executor) softReference.get();
                                    }
                                    if (executor2 == null) {
                                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("pscm-ack-executor"));
                                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                                        executor2 = Executors.unconfigurableExecutorService(threadPoolExecutor);
                                        FirebaseInstanceIdReceiver.f33034b = new SoftReference(executor2);
                                    }
                                    executor = executor2;
                                } finally {
                                }
                            }
                            executor.execute(new Ac.d(1, context, cloudMessage, countDownLatch, false));
                            try {
                                i11 = ((Integer) I.J(new FcmBroadcastProcessor(context).process(cloudMessage.f28680a))).intValue();
                            } catch (InterruptedException | ExecutionException e10) {
                                Log.e("FirebaseMessaging", "Failed to send message to service.", e10);
                            }
                            try {
                                if (!countDownLatch.await(TimeUnit.SECONDS.toMillis(1L), TimeUnit.MILLISECONDS)) {
                                    Log.w("CloudMessagingReceiver", "Message ack timed out");
                                }
                            } catch (InterruptedException e11) {
                                Log.w("CloudMessagingReceiver", "Message ack failed: ".concat(e11.toString()));
                            }
                        }
                        i10 = i11;
                    }
                    if (z5 && pendingResult != null) {
                        pendingResult.setResultCode(i10);
                    }
                    if (pendingResult != null) {
                        pendingResult.finish();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    throw th2;
                }
            case 1:
                AtomicReference atomicReference2 = (AtomicReference) this.f4177c;
                synchronized (atomicReference2) {
                    try {
                        try {
                            c4394j1 = (C4394j1) this.f4179e;
                            interfaceC4355C = c4394j1.f52698e;
                        } catch (RemoteException e12) {
                            S s6 = ((C4390i0) ((C4394j1) this.f4179e).f50144b).f52673g;
                            C4390i0.m(s6);
                            s6.f52428g.c(e12, "Failed to get all user properties; remote exception");
                            atomicReference = (AtomicReference) this.f4177c;
                        }
                        if (interfaceC4355C == null) {
                            S s10 = ((C4390i0) c4394j1.f50144b).f52673g;
                            C4390i0.m(s10);
                            s10.f52428g.b("Failed to get all user properties; not connected to service");
                            atomicReference2.notify();
                            return;
                        }
                        zzr zzrVar = (zzr) this.f4178d;
                        Preconditions.checkNotNull(zzrVar);
                        atomicReference2.set(interfaceC4355C.U(zzrVar, this.f4176b));
                        c4394j1.O();
                        atomicReference = (AtomicReference) this.f4177c;
                        atomicReference.notify();
                        return;
                    } catch (Throwable th3) {
                        ((AtomicReference) this.f4177c).notify();
                        throw th3;
                    }
                }
            default:
                C4394j1 c4394j12 = (C4394j1) this.f4179e;
                InterfaceC4355C interfaceC4355C2 = c4394j12.f52698e;
                if (interfaceC4355C2 == null) {
                    S s11 = ((C4390i0) c4394j12.f50144b).f52673g;
                    C4390i0.m(s11);
                    s11.f52428g.b("Discarding data. Failed to send conditional user property to service");
                    return;
                } else {
                    zzr zzrVar2 = (zzr) this.f4177c;
                    Preconditions.checkNotNull(zzrVar2);
                    c4394j12.T(interfaceC4355C2, this.f4176b ? null : (zzah) this.f4178d, zzrVar2);
                    c4394j12.O();
                    return;
                }
        }
    }

    public g(C4394j1 c4394j1, zzr zzrVar, boolean z5, zzah zzahVar) {
        this.f4177c = zzrVar;
        this.f4176b = z5;
        this.f4178d = zzahVar;
        Objects.requireNonNull(c4394j1);
        this.f4179e = c4394j1;
    }

    public g(C4394j1 c4394j1, AtomicReference atomicReference, zzr zzrVar, boolean z5) {
        this.f4177c = atomicReference;
        this.f4178d = zzrVar;
        this.f4176b = z5;
        this.f4179e = c4394j1;
    }
}
