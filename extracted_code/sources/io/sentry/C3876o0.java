package io.sentry;

/* renamed from: io.sentry.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3876o0 implements ISpanFactory {

    /* renamed from: b, reason: collision with root package name */
    public static final C3876o0 f49207b = new C3876o0(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49208a;

    public /* synthetic */ C3876o0(int i10) {
        this.f49208a = i10;
    }

    @Override // io.sentry.ISpanFactory
    public final ITransaction a(TransactionContext transactionContext, D0 d02, TransactionOptions transactionOptions, CompositePerformanceCollector compositePerformanceCollector) {
        switch (this.f49208a) {
            case 0:
                return C3878p0.f49215a;
            default:
                return new v1(transactionContext, d02, transactionOptions, compositePerformanceCollector);
        }
    }
}
