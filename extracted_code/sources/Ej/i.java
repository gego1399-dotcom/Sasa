package ej;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes4.dex */
public final class i extends Wi.g {

    /* renamed from: b, reason: collision with root package name */
    public static final k f44214b = new k("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())), false);

    /* renamed from: a, reason: collision with root package name */
    public final ThreadFactory f44215a = f44214b;

    @Override // Wi.g
    public final Wi.f a() {
        return new j(this.f44215a);
    }
}
