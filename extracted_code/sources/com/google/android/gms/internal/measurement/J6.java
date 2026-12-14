package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public final /* synthetic */ class J6 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29759a = 1;

    /* renamed from: b, reason: collision with root package name */
    public Object f29760b;

    /* renamed from: c, reason: collision with root package name */
    public Object f29761c;

    public /* synthetic */ J6() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29759a) {
            case 0:
                Context context = ((C2369z5) this.f29760b).f30523b;
                hd.q0 q0Var = K6.f29783d;
                if (q0Var == null) {
                    synchronized (K6.f29782c) {
                        q0Var = K6.f29783d;
                        if (q0Var == null) {
                            Ll.g a2 = hd.N.a();
                            try {
                                String[] list = context.getAssets().list("phenotype");
                                if (list != null) {
                                    for (String str : list) {
                                        if (str.endsWith("_package_metadata.binarypb")) {
                                            try {
                                                AssetManager assets = context.getAssets();
                                                StringBuilder sb2 = new StringBuilder(str.length() + 10);
                                                sb2.append("phenotype/");
                                                sb2.append(str);
                                                InputStream open = assets.open(sb2.toString());
                                                try {
                                                    C2155e0 c2155e0 = C2155e0.f30189a;
                                                    int i10 = O.f29847a;
                                                    K6 k62 = new K6(context, L6.u(open, C2155e0.f30190b));
                                                    a2.g(k62.f29785b, k62);
                                                    if (open != null) {
                                                        open.close();
                                                    }
                                                } catch (Throwable th2) {
                                                    if (open != null) {
                                                        try {
                                                            open.close();
                                                        } catch (Throwable th3) {
                                                            th2.addSuppressed(th3);
                                                        }
                                                    }
                                                    throw th2;
                                                    break;
                                                }
                                            } catch (C2364z0 e10) {
                                                StringBuilder sb3 = new StringBuilder(str.length() + 45);
                                                sb3.append("Unable to read Phenotype PackageMetadata for ");
                                                sb3.append(str);
                                                Log.e("PackageInfo", sb3.toString(), e10);
                                            }
                                        }
                                    }
                                }
                            } catch (IOException e11) {
                                Log.e("PackageInfo", "Unable to read Phenotype PackageMetadata from assets.", e11);
                            }
                            hd.q0 d7 = a2.d(true);
                            K6.f29783d = d7;
                            q0Var = d7;
                        }
                    }
                }
                String str2 = (String) this.f29761c;
                if (q0Var.containsKey(str2)) {
                    return;
                }
                StringBuilder sb4 = new StringBuilder(str2.length() + 173);
                sb4.append("Config package ");
                sb4.append(str2);
                sb4.append(" cannot use FILE backing without declarative registration. See go/phenotype-android-integration#phenotype for more information. This will lead to stale flags.");
                Log.e("FilePhenotypeFlags", sb4.toString());
                return;
            default:
                this.f29760b = null;
                this.f29761c = null;
                return;
        }
    }

    public /* synthetic */ J6(C2369z5 c2369z5, String str) {
        this.f29760b = c2369z5;
        this.f29761c = str;
    }
}
