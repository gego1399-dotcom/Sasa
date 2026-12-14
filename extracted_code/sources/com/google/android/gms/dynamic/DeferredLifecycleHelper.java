package com.google.android.gms.dynamic;

import Ib.f;
import P2.u;
import Ub.d;
import Ub.e;
import Ub.g;
import Ub.h;
import Ub.i;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.dynamic.LifecycleDelegate;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public abstract class DeferredLifecycleHelper<T extends LifecycleDelegate> {

    /* renamed from: a, reason: collision with root package name */
    public LifecycleDelegate f29299a;

    /* renamed from: b, reason: collision with root package name */
    public Bundle f29300b;

    /* renamed from: c, reason: collision with root package name */
    public LinkedList f29301c;

    /* renamed from: d, reason: collision with root package name */
    public final u f29302d = new u(19, this);

    public static void showGooglePlayUnavailableMessage(FrameLayout frameLayout) {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        Context context = frameLayout.getContext();
        int isGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(context);
        String c2 = f.c(context, isGooglePlayServicesAvailable);
        String e10 = f.e(context, isGooglePlayServicesAvailable);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(c2);
        linearLayout.addView(textView);
        Intent errorResolutionIntent = googleApiAvailability.getErrorResolutionIntent(context, isGooglePlayServicesAvailable, null);
        if (errorResolutionIntent != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(e10);
            linearLayout.addView(button);
            button.setOnClickListener(new g(context, errorResolutionIntent));
        }
    }

    public final void a(int i10) {
        while (!this.f29301c.isEmpty() && ((i) this.f29301c.getLast()).a() >= i10) {
            this.f29301c.removeLast();
        }
    }

    public final void b(Bundle bundle, i iVar) {
        if (this.f29299a != null) {
            iVar.b();
            return;
        }
        if (this.f29301c == null) {
            this.f29301c = new LinkedList();
        }
        this.f29301c.add(iVar);
        if (bundle != null) {
            Bundle bundle2 = this.f29300b;
            if (bundle2 == null) {
                this.f29300b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        createDelegate(this.f29302d);
    }

    public abstract void createDelegate(OnDelegateCreatedListener<T> onDelegateCreatedListener);

    public T getDelegate() {
        return (T) this.f29299a;
    }

    public void handleGooglePlayUnavailable(FrameLayout frameLayout) {
        showGooglePlayUnavailableMessage(frameLayout);
    }

    public void onCreate(Bundle bundle) {
        b(bundle, new e(this, bundle));
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        b(bundle, new Ub.f(this, frameLayout, layoutInflater, viewGroup, bundle));
        if (this.f29299a == null) {
            handleGooglePlayUnavailable(frameLayout);
        }
        return frameLayout;
    }

    public void onDestroy() {
        LifecycleDelegate lifecycleDelegate = this.f29299a;
        if (lifecycleDelegate != null) {
            lifecycleDelegate.onDestroy();
        } else {
            a(1);
        }
    }

    public void onDestroyView() {
        LifecycleDelegate lifecycleDelegate = this.f29299a;
        if (lifecycleDelegate != null) {
            lifecycleDelegate.onDestroyView();
        } else {
            a(2);
        }
    }

    public void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
        b(bundle2, new d(this, activity, bundle, bundle2));
    }

    public void onLowMemory() {
        LifecycleDelegate lifecycleDelegate = this.f29299a;
        if (lifecycleDelegate != null) {
            lifecycleDelegate.onLowMemory();
        }
    }

    public void onPause() {
        LifecycleDelegate lifecycleDelegate = this.f29299a;
        if (lifecycleDelegate != null) {
            lifecycleDelegate.onPause();
        } else {
            a(5);
        }
    }

    public void onResume() {
        b(null, new h(this, 1));
    }

    public void onSaveInstanceState(Bundle bundle) {
        LifecycleDelegate lifecycleDelegate = this.f29299a;
        if (lifecycleDelegate != null) {
            lifecycleDelegate.onSaveInstanceState(bundle);
            return;
        }
        Bundle bundle2 = this.f29300b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    public void onStart() {
        b(null, new h(this, 0));
    }

    public void onStop() {
        LifecycleDelegate lifecycleDelegate = this.f29299a;
        if (lifecycleDelegate != null) {
            lifecycleDelegate.onStop();
        } else {
            a(4);
        }
    }
}
