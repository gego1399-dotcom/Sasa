package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import gd.C3368a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class A5 implements gd.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29591a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f29592b;

    public /* synthetic */ A5(Context context, int i10) {
        this.f29591a = i10;
        this.f29592b = context;
    }

    @Override // gd.s
    public final Object get() {
        int i10 = this.f29591a;
        Context context = this.f29592b;
        switch (i10) {
            case 0:
                Object obj = C2369z5.f30519j;
                final vd.l lVar = new vd.l();
                lVar.f56806a = context;
                context.getClass();
                if (((gd.s) lVar.f56807b) == null) {
                    lVar.f56807b = C2369z5.m;
                }
                final int i11 = 1;
                if (((gd.s) lVar.f56808c) == null) {
                    lVar.f56808c = Vb.c.K(new A5((Context) lVar.f56806a, i11));
                }
                if (((C2359y5) lVar.f56809d) == null) {
                    lVar.f56809d = new gd.s() { // from class: com.google.android.gms.internal.measurement.y5
                        @Override // gd.s
                        public final Object get() {
                            int i12 = i11;
                            vd.l lVar2 = lVar;
                            switch (i12) {
                                case 0:
                                    Context context2 = (Context) lVar2.f56806a;
                                    Object obj2 = C2369z5.f30519j;
                                    try {
                                        ApplicationInfo applicationInfo = context2.getPackageManager().getApplicationInfo("com.google.android.gms", 0);
                                        applicationInfo.getClass();
                                        return new gd.o(applicationInfo);
                                    } catch (PackageManager.NameNotFoundException unused) {
                                        return C3368a.f45288a;
                                    }
                                default:
                                    return new gd.o(new V6((gd.s) lVar2.f56807b));
                            }
                        }
                    };
                }
                final int i12 = 0;
                if (((gd.s) lVar.f56810e) == null) {
                    Context context2 = (Context) lVar.f56806a;
                    ArrayList arrayList = new ArrayList();
                    C2301s7 c2301s7 = new C2301s7(new E0(context2));
                    new ConcurrentHashMap();
                    Collections.addAll(arrayList, c2301s7, new C2331v7());
                    lVar.f56810e = Vb.c.K(new B5(i12, arrayList));
                }
                if (((C2359y5) lVar.f56811f) == null) {
                    lVar.f56811f = new gd.s() { // from class: com.google.android.gms.internal.measurement.y5
                        @Override // gd.s
                        public final Object get() {
                            int i122 = i12;
                            vd.l lVar2 = lVar;
                            switch (i122) {
                                case 0:
                                    Context context22 = (Context) lVar2.f56806a;
                                    Object obj2 = C2369z5.f30519j;
                                    try {
                                        ApplicationInfo applicationInfo = context22.getPackageManager().getApplicationInfo("com.google.android.gms", 0);
                                        applicationInfo.getClass();
                                        return new gd.o(applicationInfo);
                                    } catch (PackageManager.NameNotFoundException unused) {
                                        return C3368a.f45288a;
                                    }
                                default:
                                    return new gd.o(new V6((gd.s) lVar2.f56807b));
                            }
                        }
                    };
                }
                return new C2369z5((Context) lVar.f56806a, (gd.s) lVar.f56807b, (gd.s) lVar.f56808c, (C2359y5) lVar.f56809d, (gd.s) lVar.f56810e, (C2359y5) lVar.f56811f);
            case 1:
                Object obj2 = C2369z5.f30519j;
                Api api = AbstractC2170f5.f30201a;
                return new U5(new C2230l5(context, AbstractC2170f5.f30201a, Fb.b.f5103U, GoogleApi.Settings.DEFAULT_SETTINGS));
            default:
                Object obj3 = G5.f29686a;
                return AbstractC2339w5.c(context);
        }
    }
}
