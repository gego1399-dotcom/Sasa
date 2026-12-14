package com.huawei.hms.feature.dynamic;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.huawei.hms.feature.dynamic.LifecycleDelegate;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public abstract class DeferredLifecycleHelper<T extends LifecycleDelegate> {
    public static final int STATUS_ONCREATED = 1;
    public static final int STATUS_ONCREATEVIEW = 2;
    public static final int STATUS_ONINFLATE = 0;
    public static final int STATUS_ONRESUME = 5;
    public static final int STATUS_ONSTART = 4;

    /* renamed from: a, reason: collision with root package name */
    private static final String f33911a = "DeferredLifecycleHelper";

    /* renamed from: b, reason: collision with root package name */
    private T f33912b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f33913c;

    /* renamed from: d, reason: collision with root package name */
    private LinkedList<g> f33914d;

    /* renamed from: e, reason: collision with root package name */
    private OnDelegateCreatedListener<T> f33915e = new a();

    public class a implements OnDelegateCreatedListener<T> {
        public a() {
        }

        @Override // com.huawei.hms.feature.dynamic.OnDelegateCreatedListener
        public void onDelegateCreated(T t9) {
            DeferredLifecycleHelper.this.f33912b = t9;
            Iterator it = DeferredLifecycleHelper.this.f33914d.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(DeferredLifecycleHelper.this.f33912b);
            }
            DeferredLifecycleHelper.this.f33914d.clear();
            DeferredLifecycleHelper.this.f33913c = null;
        }
    }

    public class b implements g {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f33917a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Bundle f33918b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Bundle f33919c;

        public b(Activity activity, Bundle bundle, Bundle bundle2) {
            this.f33917a = activity;
            this.f33918b = bundle;
            this.f33919c = bundle2;
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.g
        public int a() {
            return 0;
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.g
        public void a(LifecycleDelegate lifecycleDelegate) {
            DeferredLifecycleHelper.this.f33912b.onInflate(this.f33917a, this.f33918b, this.f33919c);
        }
    }

    public class c implements g {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Bundle f33921a;

        public c(Bundle bundle) {
            this.f33921a = bundle;
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.g
        public int a() {
            return 1;
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.g
        public void a(LifecycleDelegate lifecycleDelegate) {
            String unused = DeferredLifecycleHelper.f33911a;
            lifecycleDelegate.onCreate(this.f33921a);
        }
    }

    public class d implements g {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FrameLayout f33923a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ LayoutInflater f33924b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f33925c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Bundle f33926d;

        public d(FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            this.f33923a = frameLayout;
            this.f33924b = layoutInflater;
            this.f33925c = viewGroup;
            this.f33926d = bundle;
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.g
        public int a() {
            return 2;
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.g
        public void a(LifecycleDelegate lifecycleDelegate) {
            this.f33923a.removeAllViews();
            this.f33923a.addView(DeferredLifecycleHelper.this.f33912b.onCreateView(this.f33924b, this.f33925c, this.f33926d));
        }
    }

    public class e implements g {
        public e() {
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.g
        public int a() {
            return 4;
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.g
        public void a(LifecycleDelegate lifecycleDelegate) {
            String unused = DeferredLifecycleHelper.f33911a;
            lifecycleDelegate.onStart();
        }
    }

    public class f implements g {
        public f() {
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.g
        public int a() {
            return 5;
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.g
        public void a(LifecycleDelegate lifecycleDelegate) {
            String unused = DeferredLifecycleHelper.f33911a;
            lifecycleDelegate.onResume();
        }
    }

    public interface g {
        int a();

        void a(LifecycleDelegate lifecycleDelegate);
    }

    public abstract void createDelegate(OnDelegateCreatedListener<T> onDelegateCreatedListener);

    public T getDelegate() {
        return this.f33912b;
    }

    public void onCreate(Bundle bundle) {
        a(bundle, new c(bundle));
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        a(bundle, new d(frameLayout, layoutInflater, viewGroup, bundle));
        return frameLayout;
    }

    public void onDestroy() {
        T t9 = this.f33912b;
        if (t9 != null) {
            t9.onDestroy();
        } else {
            a(0);
        }
    }

    public void onDestroyView() {
        T t9 = this.f33912b;
        if (t9 != null) {
            t9.onDestroyView();
        } else {
            a(1);
        }
    }

    public void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
        a(bundle2, new b(activity, bundle, bundle2));
    }

    public void onLowMemory() {
        T t9 = this.f33912b;
        if (t9 != null) {
            t9.onLowMemory();
        }
    }

    public void onPause() {
        T t9 = this.f33912b;
        if (t9 != null) {
            t9.onPause();
        } else {
            a(5);
        }
    }

    public void onResume() {
        a((Bundle) null, new f());
    }

    public void onSaveInstanceState(Bundle bundle) {
        T t9 = this.f33912b;
        if (t9 != null) {
            t9.onSaveInstanceState(bundle);
            return;
        }
        Bundle bundle2 = this.f33913c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    public void onStart() {
        a((Bundle) null, new e());
    }

    public void onStop() {
        T t9 = this.f33912b;
        if (t9 != null) {
            t9.onStop();
        } else {
            a(4);
        }
    }

    private void a(int i10) {
        while (!this.f33914d.isEmpty() && this.f33914d.getLast().a() >= i10) {
            this.f33914d.removeLast();
        }
    }

    private void a(Bundle bundle, g gVar) {
        T t9 = this.f33912b;
        if (t9 != null) {
            gVar.a(t9);
            return;
        }
        if (this.f33914d == null) {
            this.f33914d = new LinkedList<>();
        }
        this.f33914d.add(gVar);
        if (bundle != null) {
            Bundle bundle2 = this.f33913c;
            if (bundle2 == null) {
                Object clone = bundle.clone();
                if (clone != null && (clone instanceof Bundle)) {
                    this.f33913c = (Bundle) clone;
                }
            } else {
                bundle2.putAll(bundle);
            }
        }
        createDelegate(this.f33915e);
    }
}
