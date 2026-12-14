package Af;

import Y6.m;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class a implements Executor {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a f805b = new a(3);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a f806c = new a(4);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a f807d = new a(5);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a f808e = new a(6);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f809a;

    public /* synthetic */ a(int i10) {
        this.f809a = i10;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f809a) {
            case 0:
                new Handler(Looper.getMainLooper()).post(runnable);
                break;
            case 1:
                m.f().post(runnable);
                break;
            case 2:
                runnable.run();
                break;
            case 3:
                runnable.run();
                break;
            case 4:
                runnable.run();
                break;
            case 5:
                runnable.run();
                break;
            case 6:
                runnable.run();
                break;
            default:
                new Thread(runnable).start();
                break;
        }
    }
}
