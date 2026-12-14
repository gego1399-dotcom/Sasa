package Ib;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class k implements Executor {

    /* renamed from: b, reason: collision with root package name */
    public static volatile k f7764b;

    /* renamed from: c, reason: collision with root package name */
    public static Context f7765c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ k f7766d = new k(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7767a;

    public /* synthetic */ k(int i10) {
        this.f7767a = i10;
    }

    public static k a(Context context) {
        k kVar;
        k kVar2 = f7764b;
        if (kVar2 != null) {
            return kVar2;
        }
        synchronized (k.class) {
            try {
                kVar = f7764b;
                if (kVar == null) {
                    f7765c = (Context) Preconditions.checkNotNull(context.getApplicationContext());
                    kVar = new k(0);
                    f7764b = kVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return kVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f7767a) {
            case 0:
                j.f7763a.post(runnable);
                break;
            case 1:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
