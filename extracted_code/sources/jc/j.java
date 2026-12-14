package jc;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import ci.C1632k;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.LifecycleDelegate;
import com.google.android.gms.dynamic.ObjectWrapper;
import ec.r;

/* loaded from: classes3.dex */
public final class j implements LifecycleDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f50025a;

    /* renamed from: b, reason: collision with root package name */
    public final kc.h f50026b;

    /* renamed from: c, reason: collision with root package name */
    public View f50027c;

    public j(f fVar, kc.h hVar) {
        this.f50026b = (kc.h) Preconditions.checkNotNull(hVar);
        this.f50025a = (ViewGroup) Preconditions.checkNotNull(fVar);
    }

    public final void a(C1632k c1632k) {
        try {
            kc.h hVar = this.f50026b;
            i iVar = new i(this, c1632k);
            Parcel H02 = hVar.H0();
            r.d(H02, iVar);
            hVar.J0(9, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void onCreate(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            kc.d.Y(bundle, bundle2);
            kc.h hVar = this.f50026b;
            Parcel H02 = hVar.H0();
            r.c(H02, bundle2);
            hVar.J0(2, H02);
            kc.d.Y(bundle2, bundle);
            Parcel G02 = hVar.G0(8, hVar.H0());
            Ub.c G03 = ObjectWrapper.G0(G02.readStrongBinder());
            G02.recycle();
            this.f50027c = (View) ObjectWrapper.unwrap(G03);
            ViewGroup viewGroup = this.f50025a;
            viewGroup.removeAllViews();
            viewGroup.addView(this.f50027c);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        throw new UnsupportedOperationException("onCreateView not allowed on MapViewDelegate");
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void onDestroy() {
        try {
            kc.h hVar = this.f50026b;
            hVar.J0(5, hVar.H0());
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void onDestroyView() {
        throw new UnsupportedOperationException("onDestroyView not allowed on MapViewDelegate");
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
        throw new UnsupportedOperationException("onInflate not allowed on MapViewDelegate");
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void onLowMemory() {
        try {
            kc.h hVar = this.f50026b;
            hVar.J0(6, hVar.H0());
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void onPause() {
        try {
            kc.h hVar = this.f50026b;
            hVar.J0(4, hVar.H0());
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void onResume() {
        try {
            kc.h hVar = this.f50026b;
            hVar.J0(3, hVar.H0());
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            kc.d.Y(bundle, bundle2);
            kc.h hVar = this.f50026b;
            Parcel H02 = hVar.H0();
            r.c(H02, bundle2);
            Parcel G02 = hVar.G0(7, H02);
            if (G02.readInt() != 0) {
                bundle2.readFromParcel(G02);
            }
            G02.recycle();
            kc.d.Y(bundle2, bundle);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void onStart() {
        try {
            kc.h hVar = this.f50026b;
            hVar.J0(12, hVar.H0());
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // com.google.android.gms.dynamic.LifecycleDelegate
    public final void onStop() {
        try {
            kc.h hVar = this.f50026b;
            hVar.J0(13, hVar.H0());
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }
}
