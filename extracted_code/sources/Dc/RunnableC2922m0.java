package dc;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;
import mi.AbstractC4307q;

/* renamed from: dc.m0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC2922m0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42171a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f42172b = false;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f42173c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f42174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f42175e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f42176f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c1 f42177g;

    public /* synthetic */ RunnableC2922m0(c1 c1Var, String str, Bundle bundle, String str2, long j10, String str3, int i10) {
        this.f42171a = i10;
        this.f42177g = c1Var;
        this.f42173c = str;
        this.f42174d = bundle;
        this.f42175e = str2;
        this.f42176f = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42171a) {
            case 0:
                String str = this.f42173c;
                C2918k0 c2918k0 = ((BinderC2920l0) this.f42177g).f42158a;
                int i10 = c2918k0.f42155k;
                Bundle bundle = this.f42174d;
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 1 && i10 != 2) {
                            AbstractC2931r0.v(c2918k0.f42145a, AbstractC4307q.e(28, i10, "Unexpected state:"));
                            break;
                        } else if (!this.f42172b) {
                            Objects.toString(bundle);
                            AbstractC2931r0.c(2);
                            this.f42172b = true;
                            c2918k0.f42156l.add(this);
                            break;
                        } else {
                            AbstractC2931r0.v(c2918k0.f42145a, "Invalid state - not expecting to see a deferredevent during container loading.");
                            break;
                        }
                    } else {
                        Objects.toString(bundle);
                        AbstractC2931r0.c(2);
                        try {
                            c2918k0.f42146b.k(this.f42175e, this.f42173c, this.f42174d, this.f42176f);
                            break;
                        } catch (RemoteException e10) {
                            AbstractC2931r0.p("Error logging event on measurement proxy: ", e10, c2918k0.f42145a);
                            return;
                        }
                    }
                } else {
                    ServiceConnectionC2937u0 serviceConnectionC2937u0 = c2918k0.f42147c;
                    String str2 = this.f42175e;
                    long j10 = this.f42176f;
                    if (serviceConnectionC2937u0.a()) {
                        try {
                            serviceConnectionC2937u0.f42272e.z0(str, bundle, str2, j10, true);
                            break;
                        } catch (RemoteException e11) {
                            AbstractC2931r0.w("Error calling service to emit event", e11);
                            return;
                        }
                    }
                }
                break;
            default:
                String str3 = this.f42173c;
                C2918k0 c2918k02 = ((BinderC2924n0) this.f42177g).f42186a;
                int i11 = c2918k02.f42155k;
                Bundle bundle2 = this.f42174d;
                if (i11 != 3) {
                    if (i11 != 1 && i11 != 2) {
                        if (i11 != 4) {
                            AbstractC2931r0.v(c2918k02.f42145a, AbstractC4307q.e(28, i11, "Unexpected state:"));
                            break;
                        } else {
                            Objects.toString(bundle2);
                            AbstractC2931r0.c(2);
                            break;
                        }
                    } else if (!this.f42172b) {
                        Objects.toString(bundle2);
                        AbstractC2931r0.c(2);
                        this.f42172b = true;
                        c2918k02.f42156l.add(this);
                        break;
                    } else {
                        AbstractC2931r0.s("Invalid state - not expecting to see a deferred event during container loading.");
                        break;
                    }
                } else {
                    ServiceConnectionC2937u0 serviceConnectionC2937u02 = c2918k02.f42147c;
                    String str4 = this.f42175e;
                    long j11 = this.f42176f;
                    if (serviceConnectionC2937u02.a()) {
                        try {
                            serviceConnectionC2937u02.f42272e.z0(str3, bundle2, str4, j11, false);
                            break;
                        } catch (RemoteException e12) {
                            AbstractC2931r0.w("Error calling service to emit event", e12);
                            return;
                        }
                    }
                }
                break;
        }
    }
}
