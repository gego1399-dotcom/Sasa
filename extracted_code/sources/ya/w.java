package ya;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import nc.C4415t;

/* loaded from: classes3.dex */
public final class w extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final x f58462a;

    /* renamed from: b, reason: collision with root package name */
    public Exception f58463b;

    public w(x xVar) {
        this.f58462a = xVar;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Void[] params = (Void[]) objArr;
        Intrinsics.d(params, "params");
        try {
            x xVar = this.f58462a;
            xVar.getClass();
            String str = v.f58450j;
            return C4415t.f(xVar);
        } catch (Exception e10) {
            this.f58463b = e10;
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        List result = (List) obj;
        Intrinsics.d(result, "result");
        super.onPostExecute(result);
        Exception exc = this.f58463b;
        if (exc != null) {
            String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
            HashSet hashSet = o.f58431a;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        super.onPreExecute();
        HashSet hashSet = o.f58431a;
        x xVar = this.f58462a;
        if (xVar.f58465a == null) {
            xVar.f58465a = Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper());
        }
    }

    public final String toString() {
        String str = "{RequestAsyncTask:  connection: null, requests: " + this.f58462a + "}";
        Intrinsics.c(str, "StringBuilder()\n        .append(\"{RequestAsyncTask: \")\n        .append(\" connection: \")\n        .append(connection)\n        .append(\", requests: \")\n        .append(requests)\n        .append(\"}\")\n        .toString()");
        return str;
    }
}
