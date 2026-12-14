package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.y8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2362y8 extends M8 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f30510b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2362y8(int i10) {
        super(0);
        this.f30510b = i10;
    }

    @Override // com.google.android.gms.internal.measurement.M8
    public final /* synthetic */ Object e() {
        switch (this.f30510b) {
            case 0:
                return new C2372z8();
            case 1:
                return new B8();
            case 2:
                return new S8();
            default:
                return new U8();
        }
    }
}
