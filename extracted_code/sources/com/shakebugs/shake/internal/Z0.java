package com.shakebugs.shake.internal;

import android.os.AsyncTask;
import java.io.File;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Z0 extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final String f40267a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f40268b;

    public Z0(String str, Long l10) {
        this.f40267a = str;
        this.f40268b = l10;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        p6 f6;
        d4.c("Retrying sending report...");
        f6 = l6.f(new File(this.f40267a));
        return f6;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Map map;
        Map map2;
        p6 p6Var = (p6) obj;
        super.onPostExecute(p6Var);
        l6.f40806b.b();
        boolean b7 = p6Var.b();
        String str = this.f40267a;
        if (b7) {
            d4.c("Report uploaded successfully.");
            map = l6.f40807c;
            map.remove(str);
        } else {
            d4.c("Failed uploading report.");
            map2 = l6.f40807c;
            map2.put(str, this.f40268b);
            l6.e(new File(str));
        }
    }
}
