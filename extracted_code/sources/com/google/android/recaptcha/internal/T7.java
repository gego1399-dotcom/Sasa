package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public final class T7 implements K6 {

    /* renamed from: b, reason: collision with root package name */
    public static final T7 f32035b = new T7(0);

    /* renamed from: c, reason: collision with root package name */
    public static final H6 f32036c = new H6(C2532r6.class, X5.class);

    /* renamed from: d, reason: collision with root package name */
    public static final T7 f32037d = new T7(1);

    /* renamed from: e, reason: collision with root package name */
    public static final H6 f32038e = new H6(C2532r6.class, Y5.class);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32039a;

    public /* synthetic */ T7(int i10) {
        this.f32039a = i10;
    }

    @Override // com.google.android.recaptcha.internal.K6
    public final Class b() {
        switch (this.f32039a) {
            case 0:
                return X5.class;
            default:
                return Y5.class;
        }
    }
}
