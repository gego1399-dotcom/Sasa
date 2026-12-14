package l;

import E1.AbstractC0265e;
import E1.e0;
import E1.f0;
import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.C1255u;
import androidx.appcompat.widget.Q0;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.m1;
import androidx.fragment.app.N;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import io.sentry.android.core.D0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p.AbstractC4544b;
import p.C4546d;
import p.C4551i;
import p.InterfaceC4543a;
import y.C5276t;

/* renamed from: l.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractActivityC4104k extends N implements InterfaceC4105l, e0 {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private AbstractC4109p mDelegate;
    private Resources mResources;

    public AbstractActivityC4104k() {
        getSavedStateRegistry().c(DELEGATE_TAG, new C4102i(this));
        addOnContextAvailableListener(new C4103j(this));
    }

    @Override // e.n, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) getDelegate();
        layoutInflaterFactory2C4082A.w();
        ((ViewGroup) layoutInflaterFactory2C4082A.f50960A.findViewById(R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C4082A.m.a(layoutInflaterFactory2C4082A.f50994l.getCallback());
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Configuration configuration;
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) getDelegate();
        layoutInflaterFactory2C4082A.f50974O = true;
        int i10 = layoutInflaterFactory2C4082A.f50982S;
        if (i10 == -100) {
            i10 = AbstractC4109p.f51119b;
        }
        int C9 = layoutInflaterFactory2C4082A.C(context, i10);
        if (AbstractC4109p.d(context) && AbstractC4109p.d(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (AbstractC4109p.f51126i) {
                    try {
                        N1.e eVar = AbstractC4109p.f51120c;
                        if (eVar == null) {
                            if (AbstractC4109p.f51121d == null) {
                                AbstractC4109p.f51121d = N1.e.a(AbstractC0265e.f(context));
                            }
                            if (!AbstractC4109p.f51121d.f10490a.f10491a.isEmpty()) {
                                AbstractC4109p.f51120c = AbstractC4109p.f51121d;
                            }
                        } else if (!eVar.equals(AbstractC4109p.f51121d)) {
                            N1.e eVar2 = AbstractC4109p.f51120c;
                            AbstractC4109p.f51121d = eVar2;
                            AbstractC0265e.e(context, eVar2.f10490a.f10491a.toLanguageTags());
                        }
                    } finally {
                    }
                }
            } else if (!AbstractC4109p.f51123f) {
                AbstractC4109p.f51118a.execute(new D0(7, context));
            }
        }
        N1.e p10 = LayoutInflaterFactory2C4082A.p(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(LayoutInflaterFactory2C4082A.t(context, C9, p10, null, false));
            } catch (IllegalStateException unused) {
            }
            super.attachBaseContext(context);
        }
        if (context instanceof C4546d) {
            try {
                ((C4546d) context).a(LayoutInflaterFactory2C4082A.t(context, C9, p10, null, false));
            } catch (IllegalStateException unused2) {
            }
            super.attachBaseContext(context);
        }
        if (LayoutInflaterFactory2C4082A.f50959Y0) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = BitmapDescriptorFactory.HUE_RED;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (configuration3.equals(configuration4)) {
                configuration = null;
            } else {
                configuration = new Configuration();
                configuration.fontScale = BitmapDescriptorFactory.HUE_RED;
                if (configuration3.diff(configuration4) != 0) {
                    float f6 = configuration3.fontScale;
                    float f10 = configuration4.fontScale;
                    if (f6 != f10) {
                        configuration.fontScale = f10;
                    }
                    int i11 = configuration3.mcc;
                    int i12 = configuration4.mcc;
                    if (i11 != i12) {
                        configuration.mcc = i12;
                    }
                    int i13 = configuration3.mnc;
                    int i14 = configuration4.mnc;
                    if (i13 != i14) {
                        configuration.mnc = i14;
                    }
                    AbstractC4114u.a(configuration3, configuration4, configuration);
                    int i15 = configuration3.touchscreen;
                    int i16 = configuration4.touchscreen;
                    if (i15 != i16) {
                        configuration.touchscreen = i16;
                    }
                    int i17 = configuration3.keyboard;
                    int i18 = configuration4.keyboard;
                    if (i17 != i18) {
                        configuration.keyboard = i18;
                    }
                    int i19 = configuration3.keyboardHidden;
                    int i20 = configuration4.keyboardHidden;
                    if (i19 != i20) {
                        configuration.keyboardHidden = i20;
                    }
                    int i21 = configuration3.navigation;
                    int i22 = configuration4.navigation;
                    if (i21 != i22) {
                        configuration.navigation = i22;
                    }
                    int i23 = configuration3.navigationHidden;
                    int i24 = configuration4.navigationHidden;
                    if (i23 != i24) {
                        configuration.navigationHidden = i24;
                    }
                    int i25 = configuration3.orientation;
                    int i26 = configuration4.orientation;
                    if (i25 != i26) {
                        configuration.orientation = i26;
                    }
                    int i27 = configuration3.screenLayout & 15;
                    int i28 = configuration4.screenLayout & 15;
                    if (i27 != i28) {
                        configuration.screenLayout |= i28;
                    }
                    int i29 = configuration3.screenLayout & 192;
                    int i30 = configuration4.screenLayout & 192;
                    if (i29 != i30) {
                        configuration.screenLayout |= i30;
                    }
                    int i31 = configuration3.screenLayout & 48;
                    int i32 = configuration4.screenLayout & 48;
                    if (i31 != i32) {
                        configuration.screenLayout |= i32;
                    }
                    int i33 = configuration3.screenLayout & 768;
                    int i34 = configuration4.screenLayout & 768;
                    if (i33 != i34) {
                        configuration.screenLayout |= i34;
                    }
                    int i35 = configuration3.colorMode & 3;
                    int i36 = configuration4.colorMode & 3;
                    if (i35 != i36) {
                        configuration.colorMode |= i36;
                    }
                    int i37 = configuration3.colorMode & 12;
                    int i38 = configuration4.colorMode & 12;
                    if (i37 != i38) {
                        configuration.colorMode |= i38;
                    }
                    int i39 = configuration3.uiMode & 15;
                    int i40 = configuration4.uiMode & 15;
                    if (i39 != i40) {
                        configuration.uiMode |= i40;
                    }
                    int i41 = configuration3.uiMode & 48;
                    int i42 = configuration4.uiMode & 48;
                    if (i41 != i42) {
                        configuration.uiMode |= i42;
                    }
                    int i43 = configuration3.screenWidthDp;
                    int i44 = configuration4.screenWidthDp;
                    if (i43 != i44) {
                        configuration.screenWidthDp = i44;
                    }
                    int i45 = configuration3.screenHeightDp;
                    int i46 = configuration4.screenHeightDp;
                    if (i45 != i46) {
                        configuration.screenHeightDp = i46;
                    }
                    int i47 = configuration3.smallestScreenWidthDp;
                    int i48 = configuration4.smallestScreenWidthDp;
                    if (i47 != i48) {
                        configuration.smallestScreenWidthDp = i48;
                    }
                    int i49 = configuration3.densityDpi;
                    int i50 = configuration4.densityDpi;
                    if (i49 != i50) {
                        configuration.densityDpi = i50;
                    }
                }
            }
            Configuration t9 = LayoutInflaterFactory2C4082A.t(context, C9, p10, configuration, true);
            C4546d c4546d = new C4546d(context, com.talabat.R.style.Theme_AppCompat_Empty);
            c4546d.a(t9);
            try {
                if (context.getTheme() != null) {
                    Resources.Theme theme = c4546d.getTheme();
                    if (Build.VERSION.SDK_INT >= 29) {
                        H1.k.a(theme);
                    } else {
                        synchronized (H1.b.f6055e) {
                            if (!H1.b.f6057g) {
                                try {
                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    H1.b.f6056f = declaredMethod;
                                    declaredMethod.setAccessible(true);
                                } catch (NoSuchMethodException unused3) {
                                }
                                H1.b.f6057g = true;
                            }
                            Method method = H1.b.f6056f;
                            if (method != null) {
                                try {
                                    method.invoke(theme, null);
                                } catch (IllegalAccessException | InvocationTargetException unused4) {
                                    H1.b.f6056f = null;
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException unused5) {
            }
            context = c4546d;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC4094a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.a()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // E1.AbstractActivityC0268h, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC4094a supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.l(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i10) {
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) getDelegate();
        layoutInflaterFactory2C4082A.w();
        return (T) layoutInflaterFactory2C4082A.f50994l.findViewById(i10);
    }

    public AbstractC4109p getDelegate() {
        if (this.mDelegate == null) {
            ExecutorC4108o executorC4108o = AbstractC4109p.f51118a;
            this.mDelegate = new LayoutInflaterFactory2C4082A(this, null, this, this);
        }
        return this.mDelegate;
    }

    public InterfaceC4095b getDrawerToggleDelegate() {
        ((LayoutInflaterFactory2C4082A) getDelegate()).getClass();
        return new ie.i(15);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) getDelegate();
        if (layoutInflaterFactory2C4082A.f50996p == null) {
            layoutInflaterFactory2C4082A.A();
            AbstractC4094a abstractC4094a = layoutInflaterFactory2C4082A.f50995o;
            layoutInflaterFactory2C4082A.f50996p = new C4551i(abstractC4094a != null ? abstractC4094a.e() : layoutInflaterFactory2C4082A.f50993k);
        }
        return layoutInflaterFactory2C4082A.f50996p;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = this.mResources;
        if (resources == null) {
            int i10 = m1.f20566a;
        }
        return resources == null ? super.getResources() : resources;
    }

    public AbstractC4094a getSupportActionBar() {
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) getDelegate();
        layoutInflaterFactory2C4082A.A();
        return layoutInflaterFactory2C4082A.f50995o;
    }

    @Override // E1.e0
    public Intent getSupportParentActivityIntent() {
        return AbstractC0265e.c(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().c();
    }

    @Override // e.n, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) getDelegate();
        if (layoutInflaterFactory2C4082A.f50965F && layoutInflaterFactory2C4082A.f51005z) {
            layoutInflaterFactory2C4082A.A();
            AbstractC4094a abstractC4094a = layoutInflaterFactory2C4082A.f50995o;
            if (abstractC4094a != null) {
                abstractC4094a.i();
            }
        }
        C1255u a2 = C1255u.a();
        Context context = layoutInflaterFactory2C4082A.f50993k;
        synchronized (a2) {
            Q0 q02 = a2.f20607a;
            synchronized (q02) {
                C5276t c5276t = (C5276t) q02.f20435b.get(context);
                if (c5276t != null) {
                    c5276t.a();
                }
            }
        }
        layoutInflaterFactory2C4082A.f50980R = new Configuration(layoutInflaterFactory2C4082A.f50993k.getResources().getConfiguration());
        layoutInflaterFactory2C4082A.n(false, false);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(f0 f0Var) {
        f0Var.getClass();
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = AbstractC0265e.c(this);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(f0Var.f3693b.getPackageManager());
            }
            f0Var.f(component);
            f0Var.f3692a.add(supportParentActivityIntent);
        }
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getDelegate().f();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        return super.onKeyDown(i10, keyEvent);
    }

    public void onLocalesChanged(N1.e eVar) {
    }

    @Override // androidx.fragment.app.N, e.n, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        AbstractC4094a supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.d() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i10, Menu menu) {
        return super.onMenuOpened(i10, menu);
    }

    public void onNightModeChanged(int i10) {
    }

    @Override // e.n, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((LayoutInflaterFactory2C4082A) getDelegate()).w();
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) getDelegate();
        layoutInflaterFactory2C4082A.A();
        AbstractC4094a abstractC4094a = layoutInflaterFactory2C4082A.f50995o;
        if (abstractC4094a != null) {
            abstractC4094a.s(true);
        }
    }

    public void onPrepareSupportNavigateUpTaskStack(f0 f0Var) {
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onStart() {
        super.onStart();
        ((LayoutInflaterFactory2C4082A) getDelegate()).n(true, false);
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onStop() {
        super.onStop();
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) getDelegate();
        layoutInflaterFactory2C4082A.A();
        AbstractC4094a abstractC4094a = layoutInflaterFactory2C4082A.f50995o;
        if (abstractC4094a != null) {
            abstractC4094a.s(false);
        }
    }

    @Override // l.InterfaceC4105l
    public void onSupportActionModeFinished(AbstractC4544b abstractC4544b) {
    }

    @Override // l.InterfaceC4105l
    public void onSupportActionModeStarted(AbstractC4544b abstractC4544b) {
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (!supportShouldUpRecreateTask(supportParentActivityIntent)) {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        f0 f0Var = new f0(this);
        onCreateSupportNavigateUpTaskStack(f0Var);
        onPrepareSupportNavigateUpTaskStack(f0Var);
        f0Var.n();
        try {
            finishAffinity();
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        getDelegate().l(charSequence);
    }

    @Override // l.InterfaceC4105l
    public AbstractC4544b onWindowStartingSupportActionMode(InterfaceC4543a interfaceC4543a) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC4094a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.m()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // e.n, android.app.Activity
    public void setContentView(int i10) {
        initializeViewTreeOwners();
        getDelegate().i(i10);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) getDelegate();
        if (layoutInflaterFactory2C4082A.f50992j instanceof Activity) {
            layoutInflaterFactory2C4082A.A();
            AbstractC4094a abstractC4094a = layoutInflaterFactory2C4082A.f50995o;
            if (abstractC4094a instanceof C4093L) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            layoutInflaterFactory2C4082A.f50996p = null;
            if (abstractC4094a != null) {
                abstractC4094a.j();
            }
            layoutInflaterFactory2C4082A.f50995o = null;
            if (toolbar != null) {
                Object obj = layoutInflaterFactory2C4082A.f50992j;
                C4090I c4090i = new C4090I(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : layoutInflaterFactory2C4082A.f50997q, layoutInflaterFactory2C4082A.m);
                layoutInflaterFactory2C4082A.f50995o = c4090i;
                layoutInflaterFactory2C4082A.m.f51134b = c4090i.f51025c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                layoutInflaterFactory2C4082A.m.f51134b = null;
            }
            layoutInflaterFactory2C4082A.c();
        }
    }

    @Deprecated
    public void setSupportProgress(int i10) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z5) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z5) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z5) {
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        super.setTheme(i10);
        ((LayoutInflaterFactory2C4082A) getDelegate()).f50984T = i10;
    }

    public AbstractC4544b startSupportActionMode(InterfaceC4543a interfaceC4543a) {
        return getDelegate().m(interfaceC4543a);
    }

    public void supportInvalidateOptionsMenu() {
        getDelegate().c();
    }

    public void supportNavigateUpTo(Intent intent) {
        navigateUpTo(intent);
    }

    public boolean supportRequestWindowFeature(int i10) {
        return getDelegate().h(i10);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return shouldUpRecreateTask(intent);
    }

    @Override // e.n, android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        getDelegate().j(view);
    }

    public AbstractActivityC4104k(int i10) {
        super(i10);
        getSavedStateRegistry().c(DELEGATE_TAG, new C4102i(this));
        addOnContextAvailableListener(new C4103j(this));
    }

    @Override // e.n, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        getDelegate().k(view, layoutParams);
    }
}
