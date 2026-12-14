package com.google.android.gms.internal.measurement;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.measurement.j1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2206j1 implements gd.e {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ C2206j1 f30264b = new C2206j1(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C2206j1 f30265c = new C2206j1(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30266a;

    public /* synthetic */ C2206j1(int i10) {
        this.f30266a = i10;
    }

    @Override // gd.e
    public final Object apply(Object obj) {
        switch (this.f30266a) {
            case 0:
                Context context = (Context) obj;
                String str = AbstractC2216k1.f30287b;
                if (str == null) {
                    synchronized (AbstractC2216k1.class) {
                        try {
                            str = AbstractC2216k1.f30287b;
                            if (str == null) {
                                String b7 = AbstractC2349x5.b(context, "com.google.android.gms.measurement");
                                AbstractC2216k1.f30287b = b7;
                                str = b7;
                            }
                        } finally {
                        }
                    }
                }
                return str;
            default:
                E0 e02 = G6.f29689i;
                return "";
        }
    }
}
