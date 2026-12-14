package androidx.fragment.app;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1312k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21512a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0 f21513b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1315n f21514c;

    public /* synthetic */ RunnableC1312k(H0 h02, C1315n c1315n, int i10) {
        this.f21512a = i10;
        this.f21513b = h02;
        this.f21514c = c1315n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21512a) {
            case 0:
                H0 operation = this.f21513b;
                Intrinsics.d(operation, "$operation");
                C1315n this$0 = this.f21514c;
                Intrinsics.d(this$0, "this$0");
                if (k0.L(2)) {
                    operation.toString();
                }
                operation.c(this$0);
                break;
            default:
                H0 operation2 = this.f21513b;
                Intrinsics.d(operation2, "$operation");
                C1315n this$02 = this.f21514c;
                Intrinsics.d(this$02, "this$0");
                if (k0.L(2)) {
                    operation2.toString();
                }
                operation2.c(this$02);
                break;
        }
    }
}
