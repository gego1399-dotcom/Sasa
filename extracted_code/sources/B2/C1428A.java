package b2;

import java.io.File;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: b2.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1428A extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22632c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22633d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1428A(int i10, Object obj) {
        super(1);
        this.f22632c = i10;
        this.f22633d = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f22632c) {
            case 0:
                Throwable th2 = (Throwable) obj;
                C1432E c1432e = (C1432E) this.f22633d;
                Lazy lazy = c1432e.f22652j;
                if (th2 != null) {
                    c1432e.f22650h.d(new O(th2));
                }
                if (lazy.isInitialized()) {
                    ((L) lazy.getValue()).close();
                }
                return Unit.INSTANCE;
            default:
                File it = (File) obj;
                Intrinsics.d(it, "it");
                return new X(((il.d) this.f22633d).f47216a, it);
        }
    }
}
