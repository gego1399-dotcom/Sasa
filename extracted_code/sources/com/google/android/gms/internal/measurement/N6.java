package com.google.android.gms.internal.measurement;

import android.os.Process;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* loaded from: classes3.dex */
public final /* synthetic */ class N6 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29843a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29844b;

    public /* synthetic */ N6(int i10, Object obj) {
        this.f29843a = i10;
        this.f29844b = obj;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f29843a) {
            case 0:
                throw new RuntimeException(((ExecutionException) this.f29844b).getCause());
            case 1:
                try {
                    md.M.a((ListenableFuture) this.f29844b);
                    return;
                } catch (ExecutionException e10) {
                    AbstractC2280q5.d().post(new N6(0, e10));
                    return;
                }
            case 2:
                try {
                    md.M.a((md.G) this.f29844b);
                    return;
                } catch (Exception e11) {
                    Log.w("PhFlagUpdateRegistry", "Failed to register flag update listener which may lead to stale flags.", e11);
                    return;
                }
            case 3:
                if (((Boolean) ((V6) this.f29844b).f30026c.get()).booleanValue()) {
                    Process.killProcess(Process.myPid());
                    System.exit(0);
                    return;
                }
                return;
            default:
                try {
                    md.M.a((md.H) this.f29844b);
                    return;
                } catch (Exception unused) {
                    Log.isLoggable("StorageInfoHandler", 3);
                    return;
                }
        }
    }
}
