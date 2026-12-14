package Hl;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6701a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f6702b;

    public /* synthetic */ a(String str, boolean z5) {
        this.f6701a = str;
        this.f6702b = z5;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String name = this.f6701a;
        Intrinsics.d(name, "$name");
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(this.f6702b);
        return thread;
    }
}
