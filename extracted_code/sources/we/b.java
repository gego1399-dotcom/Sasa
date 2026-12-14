package We;

import Xe.d;
import android.content.Context;
import android.os.AsyncTask;
import com.shakebugs.shake.internal.d4;
import com.shakebugs.shake.internal.l6;
import com.shakebugs.shake.internal.p6;
import com.shakebugs.shake.internal.r4;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes3.dex */
public final class b extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18004a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f18005b;

    public b(Context context) {
        this.f18005b = new WeakReference(context);
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        int c2;
        p6 f6;
        switch (this.f18004a) {
            case 0:
                Float[] fArr = (Float[]) objArr;
                d dVar = ((c) this.f18005b).f18009d;
                ((ReentrantReadWriteLock) dVar.f1059a).writeLock().lock();
                try {
                    return dVar.f18325b.c3(fArr[0].floatValue());
                } finally {
                    dVar.J2();
                }
            default:
                d4.a("Syncing tickets...");
                WeakReference weakReference = (WeakReference) this.f18005b;
                if (weakReference.get() != null) {
                    StringBuilder sb2 = new StringBuilder("Pending reports: ");
                    c2 = l6.c((Context) weakReference.get());
                    sb2.append(c2);
                    d4.a(sb2.toString());
                    File[] listFiles = l6.e((Context) weakReference.get()).listFiles();
                    if (listFiles != null) {
                        for (File file : listFiles) {
                            File file2 = new File(file, "report.object");
                            if (file2.exists()) {
                                f6 = l6.f(file2);
                                l6.f40806b.b();
                                if (!f6.b() && r4.c((Context) weakReference.get())) {
                                    d4.c("Failed uploading report.");
                                    l6.e(file2);
                                }
                                if (f6.b()) {
                                    d4.c("Report uploaded successfully.");
                                }
                            }
                        }
                    }
                }
                d4.a("Tickets synced.");
                return null;
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        switch (this.f18004a) {
            case 0:
                ((c) this.f18005b).f18010e.e((Set) obj);
                break;
            default:
                super.onPostExecute(obj);
                break;
        }
    }

    public b(c cVar) {
        this.f18005b = cVar;
    }
}
