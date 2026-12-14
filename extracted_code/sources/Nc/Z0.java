package nc;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.InterfaceC2168f3;
import com.google.android.gms.measurement.internal.zzpl;
import com.google.android.gms.measurement.internal.zzr;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class Z0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52556a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f52557b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f52558c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zzr f52559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f52560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C4394j1 f52561f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f52562g;

    public Z0(C4394j1 c4394j1, String str, String str2, zzr zzrVar, boolean z5, InterfaceC2168f3 interfaceC2168f3) {
        this.f52557b = str;
        this.f52558c = str2;
        this.f52559d = zzrVar;
        this.f52560e = z5;
        this.f52562g = interfaceC2168f3;
        this.f52561f = c4394j1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1 k12;
        InterfaceC4355C interfaceC4355C;
        C4390i0 c4390i0;
        AtomicReference atomicReference;
        C4394j1 c4394j1;
        InterfaceC4355C interfaceC4355C2;
        switch (this.f52556a) {
            case 0:
                String str = this.f52558c;
                String str2 = this.f52557b;
                InterfaceC2168f3 interfaceC2168f3 = (InterfaceC2168f3) this.f52562g;
                C4394j1 c4394j12 = this.f52561f;
                Bundle bundle = new Bundle();
                try {
                    try {
                        interfaceC4355C = c4394j12.f52698e;
                        c4390i0 = (C4390i0) c4394j12.f50144b;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (RemoteException e10) {
                    e = e10;
                }
                if (interfaceC4355C == null) {
                    S s6 = c4390i0.f52673g;
                    C4390i0.m(s6);
                    s6.f52428g.d(str2, str, "Failed to get user properties; not connected to service");
                    k12 = c4390i0.f52676j;
                    C4390i0.k(k12);
                    k12.s0(interfaceC2168f3, bundle);
                    return;
                }
                zzr zzrVar = this.f52559d;
                Preconditions.checkNotNull(zzrVar);
                List<zzpl> w02 = interfaceC4355C.w0(str2, str, this.f52560e, zzrVar);
                Bundle bundle2 = new Bundle();
                if (w02 != null) {
                    for (zzpl zzplVar : w02) {
                        String str3 = zzplVar.f30842e;
                        String str4 = zzplVar.f30839b;
                        if (str3 != null) {
                            bundle2.putString(str4, str3);
                        } else {
                            Long l10 = zzplVar.f30841d;
                            if (l10 != null) {
                                bundle2.putLong(str4, l10.longValue());
                            } else {
                                Double d7 = zzplVar.f30844g;
                                if (d7 != null) {
                                    bundle2.putDouble(str4, d7.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    c4394j12.O();
                    K1 k13 = c4390i0.f52676j;
                    C4390i0.k(k13);
                    k13.s0(interfaceC2168f3, bundle2);
                    return;
                } catch (RemoteException e11) {
                    e = e11;
                    bundle = bundle2;
                    S s10 = ((C4390i0) c4394j12.f50144b).f52673g;
                    C4390i0.m(s10);
                    s10.f52428g.d(str2, e, "Failed to get user properties; remote exception");
                    k12 = ((C4390i0) c4394j12.f50144b).f52676j;
                    C4390i0.k(k12);
                    k12.s0(interfaceC2168f3, bundle);
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    bundle = bundle2;
                    K1 k14 = ((C4390i0) c4394j12.f50144b).f52676j;
                    C4390i0.k(k14);
                    k14.s0(interfaceC2168f3, bundle);
                    throw th;
                }
            default:
                AtomicReference atomicReference2 = (AtomicReference) this.f52562g;
                synchronized (atomicReference2) {
                    try {
                        try {
                            c4394j1 = this.f52561f;
                            interfaceC4355C2 = c4394j1.f52698e;
                        } catch (RemoteException e12) {
                            S s11 = ((C4390i0) this.f52561f.f50144b).f52673g;
                            C4390i0.m(s11);
                            s11.f52428g.e("(legacy) Failed to get user properties; remote exception", null, this.f52557b, e12);
                            ((AtomicReference) this.f52562g).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.f52562g;
                        }
                        if (interfaceC4355C2 == null) {
                            S s12 = ((C4390i0) c4394j1.f50144b).f52673g;
                            C4390i0.m(s12);
                            s12.f52428g.e("(legacy) Failed to get user properties; not connected to service", null, this.f52557b, this.f52558c);
                            atomicReference2.set(Collections.EMPTY_LIST);
                            atomicReference2.notify();
                            return;
                        }
                        if (TextUtils.isEmpty(null)) {
                            zzr zzrVar2 = this.f52559d;
                            Preconditions.checkNotNull(zzrVar2);
                            atomicReference2.set(interfaceC4355C2.w0(this.f52557b, this.f52558c, this.f52560e, zzrVar2));
                        } else {
                            atomicReference2.set(interfaceC4355C2.g(null, this.f52557b, this.f52558c, this.f52560e));
                        }
                        c4394j1.O();
                        atomicReference = (AtomicReference) this.f52562g;
                        atomicReference.notify();
                        return;
                    } catch (Throwable th4) {
                        ((AtomicReference) this.f52562g).notify();
                        throw th4;
                    }
                }
        }
    }

    public Z0(C4394j1 c4394j1, AtomicReference atomicReference, String str, String str2, zzr zzrVar, boolean z5) {
        this.f52562g = atomicReference;
        this.f52557b = str;
        this.f52558c = str2;
        this.f52559d = zzrVar;
        this.f52560e = z5;
        this.f52561f = c4394j1;
    }
}
