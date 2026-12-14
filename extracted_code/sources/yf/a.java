package Yf;

import android.os.AsyncTask;
import vi.C5066c;

/* loaded from: classes4.dex */
public abstract class a extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public C5066c f18831a;

    /* renamed from: b, reason: collision with root package name */
    public final Ve.a f18832b;

    public a(Ve.a aVar) {
        this.f18832b = aVar;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        C5066c c5066c = this.f18831a;
        if (c5066c != null) {
            c5066c.f56858d = null;
            c5066c.q();
        }
    }
}
