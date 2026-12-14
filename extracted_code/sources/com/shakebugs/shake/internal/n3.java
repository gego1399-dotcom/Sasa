package com.shakebugs.shake.internal;

import android.os.AsyncTask;
import java.io.File;

/* loaded from: classes4.dex */
public class n3 extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    private final File f40861a;

    public n3(File file) {
        this.f40861a = file;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean doInBackground(Void... voidArr) {
        File file = this.f40861a;
        if (file != null && file.exists()) {
            try {
                n9 Y10 = t7.Y();
                if (Y10 != null && Y10.b(this.f40861a).A().f4411a.b()) {
                    this.f40861a.delete();
                    return Boolean.TRUE;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return Boolean.FALSE;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Boolean bool) {
        bool.getClass();
    }
}
