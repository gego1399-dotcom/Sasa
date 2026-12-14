package Ha;

import android.app.Application;
import android.content.Context;
import android.os.AsyncTask;
import com.shakebugs.shake.internal.d4;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.internal.i8;
import com.shakebugs.shake.internal.l6;
import com.shakebugs.shake.internal.o6;
import com.shakebugs.shake.internal.p6;
import com.shakebugs.shake.internal.r4;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class i extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6306a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6307b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6308c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f6309d;

    public i(Application application, ShakeReport shakeReport, i8 i8Var) {
        this.f6307b = new WeakReference(application);
        this.f6309d = shakeReport;
        this.f6308c = i8Var;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        File d7;
        o6 o6Var;
        p6 f6;
        switch (this.f6306a) {
            case 0:
                String[] args = (String[]) objArr;
                Intrinsics.d(args, "args");
                try {
                    URL url = new URL((String) this.f6307b);
                    int contentLength = url.openConnection().getContentLength();
                    DataInputStream dataInputStream = new DataInputStream(url.openStream());
                    byte[] bArr = new byte[contentLength];
                    dataInputStream.readFully(bArr);
                    dataInputStream.close();
                    DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream((File) this.f6308c));
                    dataOutputStream.write(bArr);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    return Boolean.TRUE;
                } catch (Exception unused) {
                    return Boolean.FALSE;
                }
            default:
                d4.c("Sending report...");
                ShakeReport shakeReport = (ShakeReport) this.f6309d;
                d4.a(shakeReport.toString());
                WeakReference weakReference = (WeakReference) this.f6307b;
                if (weakReference.get() == null) {
                    return new p6(false, "");
                }
                d7 = l6.d((Context) weakReference.get());
                o6Var = l6.f40810f;
                File a2 = o6Var.a(shakeReport, d7);
                f6 = l6.f(a2);
                if (f6.b() || !r4.c((Context) weakReference.get())) {
                    return f6;
                }
                l6.e(a2);
                return f6;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        switch (this.f6306a) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    ((h) this.f6309d).a((File) this.f6308c);
                    break;
                }
                break;
            default:
                p6 p6Var = (p6) obj;
                i8 i8Var = (i8) this.f6308c;
                super.onPostExecute(p6Var);
                l6.f40806b.b();
                if (!p6Var.b()) {
                    if (i8Var != null) {
                        i8Var.a();
                    }
                    d4.c("Failed uploading report.");
                    break;
                } else {
                    d4.c("Report uploaded successfully.");
                    if (i8Var != null) {
                        i8Var.a(p6Var.a());
                        break;
                    }
                }
                break;
        }
    }

    public i(String uriStr, File file, h hVar) {
        Intrinsics.d(uriStr, "uriStr");
        this.f6307b = uriStr;
        this.f6308c = file;
        this.f6309d = hVar;
    }
}
