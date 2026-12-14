package Pk;

import A.D;
import Qk.C0728i;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final class d extends h implements m {

    /* renamed from: d, reason: collision with root package name */
    public volatile io.sentry.internal.debugmeta.b f12487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f12488e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0728i f12489f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l lVar, D d7, Function1 function1, C0728i c0728i) {
        super(lVar, d7);
        this.f12488e = function1;
        this.f12489f = c0728i;
        if (lVar == null) {
            e(0);
            throw null;
        }
        this.f12487d = null;
    }

    public static /* synthetic */ void a(int i10) {
        String str = i10 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i10 != 2 ? 2 : 3];
        if (i10 != 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        } else {
            objArr[0] = AppMeasurementSdk.ConditionalUserProperty.VALUE;
        }
        if (i10 != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        }
        if (i10 == 2) {
            objArr[2] = "doPostCompute";
        }
        String format = String.format(str, objArr);
        if (i10 == 2) {
            throw new IllegalArgumentException(format);
        }
    }

    public static /* synthetic */ void e(int i10) {
        String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 2 ? 3 : 2];
        if (i10 == 1) {
            objArr[0] = "computable";
        } else if (i10 != 2) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        }
        if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        } else {
            objArr[1] = "invoke";
        }
        if (i10 != 2) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i10 == 2) {
            throw new IllegalStateException(format);
        }
    }

    @Override // Pk.h
    public final void b(Object obj) {
        this.f12487d = new io.sentry.internal.debugmeta.b(obj);
        try {
            if (obj != null) {
                this.f12489f.invoke(obj);
            } else {
                a(2);
                throw null;
            }
        } finally {
            this.f12487d = null;
        }
    }

    @Override // Pk.h
    public final Dc.c d(boolean z5) {
        Function1 function1 = this.f12488e;
        return function1 == null ? super.d(z5) : new Dc.c(false, 6, function1.invoke(Boolean.valueOf(z5)));
    }

    @Override // Pk.h, kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object invoke;
        io.sentry.internal.debugmeta.b bVar = this.f12487d;
        if (bVar == null || ((Thread) bVar.f49153c) != Thread.currentThread()) {
            invoke = super.invoke();
        } else {
            if (((Thread) bVar.f49153c) != Thread.currentThread()) {
                throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
            }
            invoke = bVar.f49152b;
        }
        if (invoke != null) {
            return invoke;
        }
        e(2);
        throw null;
    }
}
