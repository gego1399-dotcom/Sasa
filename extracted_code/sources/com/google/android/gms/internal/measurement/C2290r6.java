package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.r6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2290r6 extends AbstractC2320u6 {

    /* renamed from: e, reason: collision with root package name */
    public volatile double f30405e;

    public C2290r6(H6 h6) {
        super("measurement.test.double_flag", h6);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ Object a() {
        return Double.valueOf(-3.0d);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ Object b(String str) {
        return Double.valueOf(Double.parseDouble(str));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ Object c(Object obj) {
        return (Double) obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ Object d() {
        return Double.valueOf(this.f30405e);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ void e(Object obj) {
        this.f30405e = ((Double) obj).doubleValue();
    }
}
