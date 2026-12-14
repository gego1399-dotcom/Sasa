package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final /* synthetic */ class O6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ O6 f29851b = new O6(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ O6 f29852c = new O6(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29853a;

    public /* synthetic */ O6(int i10) {
        this.f29853a = i10;
    }

    private final /* synthetic */ void a() {
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f29853a) {
            case 0:
                return;
            default:
                throw new IllegalStateException("Span was closed by an invalid call to SpanEndSignal.run()");
        }
    }
}
