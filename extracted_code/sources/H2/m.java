package h2;

import android.os.Trace;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46098a;

    public /* synthetic */ m(int i10) {
        this.f46098a = i10;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46098a) {
            case 0:
                try {
                    int i10 = N1.g.f10492a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (j.d()) {
                        j.a().e();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th2) {
                    int i11 = N1.g.f10492a;
                    Trace.endSection();
                    throw th2;
                }
            default:
                return;
        }
    }
}
