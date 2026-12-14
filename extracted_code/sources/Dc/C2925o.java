package dc;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* renamed from: dc.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2925o extends AbstractC2903d {

    /* renamed from: c, reason: collision with root package name */
    public volatile String f42189c;

    /* renamed from: d, reason: collision with root package name */
    public Future f42190d;

    @Override // dc.AbstractC2903d
    public final void c3() {
    }

    public final boolean e3(Context context, String str) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotMainThread("ClientId should be saved from worker thread");
        FileOutputStream fileOutputStream = null;
        try {
            try {
                N2(str, "Storing clientId");
                fileOutputStream = context.openFileOutput("gaClientId", 0);
                fileOutputStream.write(str.getBytes());
                try {
                    fileOutputStream.close();
                    return true;
                } catch (IOException e10) {
                    X2(e10, "Failed to close clientId writing stream");
                    return true;
                }
            } catch (Throwable th2) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e11) {
                        X2(e11, "Failed to close clientId writing stream");
                    }
                }
                throw th2;
            }
        } catch (FileNotFoundException e12) {
            X2(e12, "Error creating clientId file");
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e13) {
                    X2(e13, "Failed to close clientId writing stream");
                }
            }
            return false;
        } catch (IOException e14) {
            X2(e14, "Error writing to clientId file");
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e15) {
                    X2(e15, "Failed to close clientId writing stream");
                }
            }
            return false;
        }
    }

    public final String f3() {
        String str;
        Future future;
        d3();
        synchronized (this) {
            try {
                if (this.f42189c == null) {
                    wb.i T22 = T2();
                    CallableC2927p callableC2927p = new CallableC2927p(this, 0);
                    T22.getClass();
                    Preconditions.checkNotNull(callableC2927p);
                    if (Thread.currentThread() instanceof wb.h) {
                        FutureTask futureTask = new FutureTask(callableC2927p);
                        futureTask.run();
                        future = futureTask;
                    } else {
                        future = ((C2895N) T22.f56997c).submit(callableC2927p);
                    }
                    this.f42190d = future;
                }
                Future future2 = this.f42190d;
                if (future2 != null) {
                    try {
                        this.f42189c = (String) future2.get();
                    } catch (InterruptedException e10) {
                        W2("ClientId loading or generation was interrupted", e10);
                        this.f42189c = "0";
                    } catch (ExecutionException e11) {
                        X2(e11, "Failed to load or generate client id");
                        this.f42189c = "0";
                    }
                    if (this.f42189c == null) {
                        this.f42189c = "0";
                    }
                    N2(this.f42189c, "Loaded clientId");
                    this.f42190d = null;
                }
                str = this.f42189c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    public final String g3() {
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        try {
            return !e3((Context) T2().f56995a, lowerCase) ? "0" : lowerCase;
        } catch (Exception e10) {
            X2(e10, "Error saving clientId file");
            return "0";
        }
    }
}
