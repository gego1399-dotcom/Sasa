package dl;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: dl.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3038e {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f42987b = AtomicIntegerFieldUpdater.newUpdater(C3038e.class, "notCompletedCount$volatile");

    /* renamed from: a, reason: collision with root package name */
    public final M[] f42988a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public C3038e(M[] mArr) {
        this.f42988a = mArr;
        this.notCompletedCount$volatile = mArr.length;
    }
}
