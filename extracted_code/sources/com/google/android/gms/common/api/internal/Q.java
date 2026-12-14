package com.google.android.gms.common.api.internal;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.C1292a;
import androidx.fragment.app.k0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class Q extends androidx.fragment.app.I implements LifecycleFragment {

    /* renamed from: E, reason: collision with root package name */
    public static final WeakHashMap f28853E = new WeakHashMap();

    /* renamed from: D, reason: collision with root package name */
    public final E6.m f28854D = new E6.m(11, false);

    public static Q e0(androidx.fragment.app.N n) {
        Q q5;
        k0 supportFragmentManager = n.getSupportFragmentManager();
        WeakHashMap weakHashMap = f28853E;
        WeakReference weakReference = (WeakReference) weakHashMap.get(n);
        if (weakReference != null && (q5 = (Q) weakReference.get()) != null) {
            return q5;
        }
        try {
            Q q10 = (Q) supportFragmentManager.D("SLifecycleFragmentImpl");
            if (q10 == null || q10.isRemoving()) {
                q10 = new Q();
                C1292a c1292a = new C1292a(supportFragmentManager);
                c1292a.e(0, q10, "SLifecycleFragmentImpl", 1);
                c1292a.i(true, true);
            }
            weakHashMap.put(n, new WeakReference(q10));
            return q10;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final void addCallback(String str, LifecycleCallback lifecycleCallback) {
        this.f28854D.r(str, lifecycleCallback);
    }

    @Override // androidx.fragment.app.I
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f28854D.f4071b).values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final LifecycleCallback getCallbackOrNull(String str, Class cls) {
        return (LifecycleCallback) cls.cast(((Map) this.f28854D.f4071b).get(str));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final boolean isCreated() {
        return this.f28854D.f4070a > 0;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final boolean isStarted() {
        return this.f28854D.f4070a >= 2;
    }

    @Override // androidx.fragment.app.I
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        Iterator it = ((Map) this.f28854D.f4071b).values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).onActivityResult(i10, i11, intent);
        }
    }

    @Override // androidx.fragment.app.I
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f28854D.s(bundle);
    }

    @Override // androidx.fragment.app.I
    public final void onDestroy() {
        super.onDestroy();
        E6.m mVar = this.f28854D;
        mVar.f4070a = 5;
        Iterator it = ((Map) mVar.f4071b).values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).onDestroy();
        }
    }

    @Override // androidx.fragment.app.I
    public final void onResume() {
        super.onResume();
        E6.m mVar = this.f28854D;
        mVar.f4070a = 3;
        Iterator it = ((Map) mVar.f4071b).values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).onResume();
        }
    }

    @Override // androidx.fragment.app.I
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f28854D.t(bundle);
    }

    @Override // androidx.fragment.app.I
    public final void onStart() {
        super.onStart();
        E6.m mVar = this.f28854D;
        mVar.f4070a = 2;
        Iterator it = ((Map) mVar.f4071b).values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).onStart();
        }
    }

    @Override // androidx.fragment.app.I
    public final void onStop() {
        super.onStop();
        E6.m mVar = this.f28854D;
        mVar.f4070a = 4;
        Iterator it = ((Map) mVar.f4071b).values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).onStop();
        }
    }
}
