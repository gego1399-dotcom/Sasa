package com.facebook;

import Na.C0615k;
import Na.H;
import Va.k;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.C1292a;
import androidx.fragment.app.I;
import androidx.fragment.app.N;
import androidx.fragment.app.k0;
import com.talabat.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import ya.i;
import ya.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/FacebookActivity;", "Landroidx/fragment/app/N;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public class FacebookActivity extends N {
    public I u;

    @Override // androidx.fragment.app.N, android.app.Activity
    public final void dump(String prefix, FileDescriptor fileDescriptor, PrintWriter writer, String[] strArr) {
        Intrinsics.d(prefix, "prefix");
        Intrinsics.d(writer, "writer");
        if (Intrinsics.areEqual(null, Boolean.TRUE)) {
            return;
        }
        super.dump(prefix, fileDescriptor, writer, strArr);
    }

    @Override // e.n, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.d(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        I i10 = this.u;
        if (i10 == null) {
            return;
        }
        i10.onConfigurationChanged(newConfig);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v9, types: [Na.k, androidx.fragment.app.I, androidx.fragment.app.v] */
    @Override // androidx.fragment.app.N, e.n, E1.AbstractActivityC0268h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        k kVar;
        i iVar;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (!o.n.get()) {
            Context applicationContext = getApplicationContext();
            Intrinsics.c(applicationContext, "applicationContext");
            synchronized (o.class) {
                o.i(applicationContext);
            }
        }
        setContentView(R.layout.com_facebook_activity_layout);
        if (Intrinsics.areEqual("PassThrough", intent.getAction())) {
            Intent requestIntent = getIntent();
            ArrayList arrayList = H.f10607a;
            Intrinsics.c(requestIntent, "requestIntent");
            int intExtra = requestIntent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
            Bundle extras = (!ArraysKt.s(H.f10609c, Integer.valueOf(intExtra)) || intExtra < 20140701) ? requestIntent.getExtras() : requestIntent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
            if (extras == null) {
                iVar = null;
            } else {
                String string = extras.getString("error_type");
                if (string == null) {
                    string = extras.getString("com.facebook.platform.status.ERROR_TYPE");
                }
                String string2 = extras.getString("error_description");
                if (string2 == null) {
                    string2 = extras.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
                }
                iVar = (string == null || !string.equalsIgnoreCase("UserCanceled")) ? new i(string2) : new ya.k(string2);
            }
            Intent intent2 = getIntent();
            Intrinsics.c(intent2, "intent");
            setResult(0, H.d(intent2, null, iVar));
            finish();
            return;
        }
        Intent intent3 = getIntent();
        k0 supportFragmentManager = getSupportFragmentManager();
        Intrinsics.c(supportFragmentManager, "supportFragmentManager");
        I D10 = supportFragmentManager.D("SingleFragment");
        if (D10 == null) {
            if (Intrinsics.areEqual("FacebookDialogFragment", intent3.getAction())) {
                ?? c0615k = new C0615k();
                c0615k.setRetainInstance(true);
                c0615k.show(supportFragmentManager, "SingleFragment");
                kVar = c0615k;
            } else {
                k kVar2 = new k();
                kVar2.setRetainInstance(true);
                C1292a c1292a = new C1292a(supportFragmentManager);
                c1292a.e(R.id.com_facebook_fragment_container, kVar2, "SingleFragment", 1);
                c1292a.h();
                kVar = kVar2;
            }
            D10 = kVar;
        }
        this.u = D10;
    }
}
