package com.facebook;

import A2.k;
import Fi.N;
import Na.B;
import Na.H;
import P4.y;
import Va.c;
import Va.r;
import Y2.a;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v.i;
import v.j;
import y2.C5290c;
import ya.f;
import ya.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/CustomTabMainActivity;", "Landroid/app/Activity;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class CustomTabMainActivity extends Activity {

    /* renamed from: c, reason: collision with root package name */
    public static final String f26752c = Intrinsics.j(".extra_action", "CustomTabMainActivity");

    /* renamed from: d, reason: collision with root package name */
    public static final String f26753d = Intrinsics.j(".extra_params", "CustomTabMainActivity");

    /* renamed from: e, reason: collision with root package name */
    public static final String f26754e = Intrinsics.j(".extra_chromePackage", "CustomTabMainActivity");

    /* renamed from: f, reason: collision with root package name */
    public static final String f26755f = Intrinsics.j(".extra_url", "CustomTabMainActivity");

    /* renamed from: g, reason: collision with root package name */
    public static final String f26756g = Intrinsics.j(".extra_targetApp", "CustomTabMainActivity");

    /* renamed from: h, reason: collision with root package name */
    public static final String f26757h = Intrinsics.j(".action_refresh", "CustomTabMainActivity");

    /* renamed from: i, reason: collision with root package name */
    public static final String f26758i = Intrinsics.j(".no_activity_exception", "CustomTabMainActivity");

    /* renamed from: a, reason: collision with root package name */
    public boolean f26759a = true;

    /* renamed from: b, reason: collision with root package name */
    public a f26760b;

    public final void a(int i10, Intent intent) {
        Bundle bundle;
        a aVar = this.f26760b;
        if (aVar != null) {
            C5290c.a(this).d(aVar);
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra(f26755f);
            if (stringExtra != null) {
                Uri parse = Uri.parse(stringExtra);
                bundle = y.v0(parse.getQuery());
                bundle.putAll(y.v0(parse.getFragment()));
            } else {
                bundle = new Bundle();
            }
            ArrayList arrayList = H.f10607a;
            Intent intent2 = getIntent();
            Intrinsics.c(intent2, "intent");
            Intent d7 = H.d(intent2, bundle, null);
            if (d7 != null) {
                intent = d7;
            }
            setResult(i10, intent);
        } else {
            ArrayList arrayList2 = H.f10607a;
            Intent intent3 = getIntent();
            Intrinsics.c(intent3, "intent");
            setResult(i10, H.d(intent3, null, null));
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        r rVar;
        N n;
        boolean z5;
        Uri b7;
        super.onCreate(bundle);
        if (Intrinsics.areEqual(CustomTabActivity.f26749b, getIntent().getAction())) {
            setResult(0);
            finish();
            return;
        }
        if (bundle != null || (stringExtra = getIntent().getStringExtra(f26752c)) == null) {
            return;
        }
        Bundle bundleExtra = getIntent().getBundleExtra(f26753d);
        String stringExtra2 = getIntent().getStringExtra(f26754e);
        String stringExtra3 = getIntent().getStringExtra(f26756g);
        r[] valuesCustom = r.valuesCustom();
        int length = valuesCustom.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                rVar = r.FACEBOOK;
                break;
            }
            rVar = valuesCustom[i10];
            i10++;
            if (Intrinsics.areEqual(rVar.f16987a, stringExtra3)) {
                break;
            }
        }
        if (f.f58420a[rVar.ordinal()] == 1) {
            n = new B(stringExtra, bundleExtra);
            if (bundleExtra == null) {
                bundleExtra = new Bundle();
            }
            if (Intrinsics.areEqual(stringExtra, "oauth")) {
                b7 = y.b(k.y(), "oauth/authorize", bundleExtra);
            } else {
                b7 = y.b(k.y(), o.d() + "/dialog/" + stringExtra, bundleExtra);
            }
            n.f5207b = b7;
        } else {
            n = new N(stringExtra, bundleExtra);
        }
        ReentrantLock reentrantLock = c.f16927c;
        reentrantLock.lock();
        v.o oVar = c.f16926b;
        c.f16926b = null;
        reentrantLock.unlock();
        j a2 = new i(oVar).a();
        a2.f56537a.setPackage(stringExtra2);
        try {
            a2.a(this, (Uri) n.f5207b);
            z5 = true;
        } catch (ActivityNotFoundException unused) {
            z5 = false;
        }
        this.f26759a = false;
        if (!z5) {
            setResult(0, getIntent().putExtra(f26758i, true));
            finish();
        } else {
            a aVar = new a(7, this);
            this.f26760b = aVar;
            C5290c.a(this).b(aVar, new IntentFilter(CustomTabActivity.f26749b));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        Intrinsics.d(intent, "intent");
        super.onNewIntent(intent);
        if (Intrinsics.areEqual(f26757h, intent.getAction())) {
            C5290c.a(this).c(new Intent(CustomTabActivity.f26750c));
            a(-1, intent);
        } else if (Intrinsics.areEqual(CustomTabActivity.f26749b, intent.getAction())) {
            a(-1, intent);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f26759a) {
            a(0, null);
        }
        this.f26759a = true;
    }
}
