package C2;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final /* synthetic */ class N implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2290a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2291b;

    public /* synthetic */ N(String str, int i10) {
        this.f2290a = i10;
        this.f2291b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f2290a) {
            case 0:
                return new Thread(runnable, this.f2291b);
            default:
                Thread thread = new Thread(runnable, this.f2291b);
                thread.setPriority(10);
                return thread;
        }
    }
}
