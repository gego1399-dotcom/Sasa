package com.google.android.gms.internal.measurement;

import A.AbstractC0032a;
import java.util.function.Consumer;

/* renamed from: com.google.android.gms.internal.measurement.i8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2203i8 implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30254a;

    public /* synthetic */ C2203i8(int i10) {
        this.f30254a = i10;
    }

    @Override // java.util.function.Consumer
    public final /* synthetic */ void accept(Object obj) {
        switch (this.f30254a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                Z7 z72 = C2213j8.f30281g;
                throw null;
            default:
                throw AbstractC0032a.d(obj);
        }
    }
}
