package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.q6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2281q6 extends AbstractC2320u6 {

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f30384e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f30385f;

    public C2281q6(String str, H6 h6, boolean z5) {
        super(str, h6);
        this.f30385f = z5;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ Object a() {
        return Boolean.valueOf(this.f30385f);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ Object b(String str) {
        return Boolean.valueOf(Boolean.parseBoolean(str));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ Object c(Object obj) {
        return (Boolean) obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ Object d() {
        return Boolean.valueOf(this.f30384e);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2320u6
    public final /* synthetic */ void e(Object obj) {
        this.f30384e = ((Boolean) obj).booleanValue();
    }
}
