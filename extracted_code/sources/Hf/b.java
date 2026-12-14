package Hf;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import com.bumptech.glide.d;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.internal.auth.AbstractC2093y;
import java.io.FileInputStream;

/* loaded from: classes4.dex */
public final class b extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f6509a = false;

    public static void a() {
        if (f6509a) {
            return;
        }
        Context context = d.f25488b;
        if (context == null) {
            Log.w(AbstractC2093y.h("b"), "checkUpgradeBks, context is null");
            return;
        }
        f6509a = true;
        long j10 = c.p(context).getLong("lastCheckTime", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - j10 <= 432000000) {
            AbstractC2093y.h("b");
            return;
        }
        c.p(context).edit().putLong("lastCheckTime", currentTimeMillis).apply();
        AbstractC2093y.h("b");
        new b().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, d.f25488b);
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        FileInputStream fileInputStream;
        Context[] contextArr = (Context[]) objArr;
        System.currentTimeMillis();
        try {
            fileInputStream = a.i(contextArr[0]);
        } catch (Exception e10) {
            AbstractC2093y.k("b", "doInBackground: exception : " + e10.getMessage());
            fileInputStream = null;
        }
        System.currentTimeMillis();
        if (fileInputStream == null) {
            return Boolean.FALSE;
        }
        AbstractC2083t.g(fileInputStream);
        return Boolean.TRUE;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            AbstractC2093y.h("b");
        } else {
            AbstractC2093y.k("b", "onPostExecute: upate failed");
        }
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
    }

    @Override // android.os.AsyncTask
    public final void onProgressUpdate(Object[] objArr) {
        AbstractC2093y.h("b");
    }
}
