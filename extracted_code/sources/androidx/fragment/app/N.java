package androidx.fragment.app;

import E1.InterfaceC0261a;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.C1351z;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.EnumC1343q;
import h.InterfaceC3469b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import w2.AbstractC5080a;

/* loaded from: classes.dex */
public abstract class N extends e.n implements InterfaceC0261a {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final C1351z mFragmentLifecycleRegistry;
    final S mFragments;
    boolean mResumed;
    boolean mStopped;

    public N() {
        this.mFragments = new S(new M(this));
        this.mFragmentLifecycleRegistry = new C1351z(this, true);
        this.mStopped = true;
        Z();
    }

    public static boolean a0(k0 k0Var) {
        EnumC1343q enumC1343q = EnumC1343q.f21742c;
        boolean z5 = false;
        for (I i10 : k0Var.f21534c.f()) {
            if (i10 != null) {
                if (i10.getHost() != null) {
                    z5 |= a0(i10.getChildFragmentManager());
                }
                D0 d02 = i10.mViewLifecycleOwner;
                if (d02 != null) {
                    d02.b();
                    if (d02.f21382e.f21754d.compareTo(EnumC1343q.f21743d) >= 0) {
                        i10.mViewLifecycleOwner.f21382e.h(enumC1343q);
                        z5 = true;
                    }
                }
                if (i10.mLifecycleRegistry.f21754d.compareTo(EnumC1343q.f21743d) >= 0) {
                    i10.mLifecycleRegistry.h(enumC1343q);
                    z5 = true;
                }
            }
        }
        return z5;
    }

    public final void Z() {
        getSavedStateRegistry().c(LIFECYCLE_TAG, new J(0, this));
        final int i10 = 0;
        addOnConfigurationChangedListener(new Q1.a(this) { // from class: androidx.fragment.app.K

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ N f21451b;

            {
                this.f21451b = this;
            }

            @Override // Q1.a
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        this.f21451b.mFragments.a();
                        break;
                    default:
                        this.f21451b.mFragments.a();
                        break;
                }
            }
        });
        final int i11 = 1;
        addOnNewIntentListener(new Q1.a(this) { // from class: androidx.fragment.app.K

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ N f21451b;

            {
                this.f21451b = this;
            }

            @Override // Q1.a
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        this.f21451b.mFragments.a();
                        break;
                    default:
                        this.f21451b.mFragments.a();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new InterfaceC3469b() { // from class: androidx.fragment.app.L
            @Override // h.InterfaceC3469b
            public final void a(e.n nVar) {
                M m = N.this.mFragments.f21461a;
                m.f21465d.b(m, m, null);
            }
        });
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f21461a.f21465d.f21537f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                AbstractC5080a.a(this).b(str2, printWriter);
            }
            this.mFragments.f21461a.f21465d.v(str, fileDescriptor, printWriter, strArr);
        }
    }

    public k0 getSupportFragmentManager() {
        return this.mFragments.f21461a.f21465d;
    }

    @Deprecated
    public AbstractC5080a getSupportLoaderManager() {
        return AbstractC5080a.a(this);
    }

    public void markFragmentsCreated() {
        k0 supportFragmentManager;
        do {
            supportFragmentManager = getSupportFragmentManager();
            EnumC1343q enumC1343q = EnumC1343q.f21740a;
        } while (a0(supportFragmentManager));
    }

    @Override // e.n, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i10, i11, intent);
    }

    @Deprecated
    public void onAttachFragment(I i10) {
    }

    @Override // e.n, E1.AbstractActivityC0268h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.f(EnumC1342p.ON_CREATE);
        l0 l0Var = this.mFragments.f21461a.f21465d;
        l0Var.f21523I = false;
        l0Var.f21524J = false;
        l0Var.f21530P.f21580D = false;
        l0Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f21461a.f21465d.l();
        this.mFragmentLifecycleRegistry.f(EnumC1342p.ON_DESTROY);
    }

    @Override // e.n, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.mFragments.f21461a.f21465d.j(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f21461a.f21465d.u(5);
        this.mFragmentLifecycleRegistry.f(EnumC1342p.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // e.n, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f21461a.f21465d.z(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.f(EnumC1342p.ON_RESUME);
        l0 l0Var = this.mFragments.f21461a.f21465d;
        l0Var.f21523I = false;
        l0Var.f21524J = false;
        l0Var.f21530P.f21580D = false;
        l0Var.u(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            l0 l0Var = this.mFragments.f21461a.f21465d;
            l0Var.f21523I = false;
            l0Var.f21524J = false;
            l0Var.f21530P.f21580D = false;
            l0Var.u(4);
        }
        this.mFragments.f21461a.f21465d.z(true);
        this.mFragmentLifecycleRegistry.f(EnumC1342p.ON_START);
        l0 l0Var2 = this.mFragments.f21461a.f21465d;
        l0Var2.f21523I = false;
        l0Var2.f21524J = false;
        l0Var2.f21530P.f21580D = false;
        l0Var2.u(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        l0 l0Var = this.mFragments.f21461a.f21465d;
        l0Var.f21524J = true;
        l0Var.f21530P.f21580D = true;
        l0Var.u(4);
        this.mFragmentLifecycleRegistry.f(EnumC1342p.ON_STOP);
    }

    public void setEnterSharedElementCallback(E1.d0 d0Var) {
        setEnterSharedElementCallback((SharedElementCallback) null);
    }

    public void setExitSharedElementCallback(E1.d0 d0Var) {
        setExitSharedElementCallback((SharedElementCallback) null);
    }

    public void startActivityFromFragment(I i10, Intent intent, int i11, Bundle bundle) {
        if (i11 == -1) {
            startActivityForResult(intent, -1, bundle);
        } else {
            i10.startActivityForResult(intent, i11, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(I i10, IntentSender intentSender, int i11, Intent intent, int i12, int i13, int i14, Bundle bundle) throws IntentSender.SendIntentException {
        if (i11 == -1) {
            startIntentSenderForResult(intentSender, i11, intent, i12, i13, i14, bundle);
        } else {
            i10.startIntentSenderForResult(intentSender, i11, intent, i12, i13, i14, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        finishAfterTransition();
    }

    public void supportPostponeEnterTransition() {
        postponeEnterTransition();
    }

    public void supportStartPostponedEnterTransition() {
        startPostponedEnterTransition();
    }

    @Override // E1.InterfaceC0261a
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i10) {
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    public void startActivityFromFragment(I i10, Intent intent, int i11) {
        startActivityFromFragment(i10, intent, i11, (Bundle) null);
    }

    public N(int i10) {
        super(i10);
        this.mFragments = new S(new M(this));
        this.mFragmentLifecycleRegistry = new C1351z(this, true);
        this.mStopped = true;
        Z();
    }
}
