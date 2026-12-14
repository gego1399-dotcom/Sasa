package Na;

import android.app.ProgressDialog;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ImageView;
import com.adjust.sdk.Constants;
import com.facebook.AccessToken;
import com.facebook.FacebookRequestError;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class V extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final String f10629a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f10630b;

    /* renamed from: c, reason: collision with root package name */
    public Exception[] f10631c = new Exception[0];

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y f10632d;

    public V(Y y6, String str, Bundle bundle) {
        this.f10632d = y6;
        this.f10629a = str;
        this.f10630b = bundle;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [Na.U] */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Void[] p02 = (Void[]) objArr;
        Intrinsics.d(p02, "p0");
        String[] stringArray = this.f10630b.getStringArray("media");
        if (stringArray == null) {
            return null;
        }
        final String[] strArr = new String[stringArray.length];
        this.f10631c = new Exception[stringArray.length];
        final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        Date date = AccessToken.f26711l;
        AccessToken y6 = Vb.c.y();
        try {
            int length = stringArray.length - 1;
            if (length >= 0) {
                final int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    if (isCancelled()) {
                        Iterator it = concurrentLinkedQueue.iterator();
                        while (it.hasNext()) {
                            ((ya.w) it.next()).cancel(true);
                        }
                        return null;
                    }
                    Uri uri = Uri.parse(stringArray[i10]);
                    if (uri == null || !("http".equalsIgnoreCase(uri.getScheme()) || Constants.SCHEME.equalsIgnoreCase(uri.getScheme()) || "fbstaging".equalsIgnoreCase(uri.getScheme()))) {
                        ?? r92 = new ya.s() { // from class: Na.U
                            @Override // ya.s
                            public final void a(ya.y yVar) {
                                FacebookRequestError facebookRequestError;
                                String str;
                                String[] strArr2 = strArr;
                                int i12 = i10;
                                try {
                                    facebookRequestError = yVar.f58472c;
                                    str = "Error staging photo.";
                                } catch (Exception e10) {
                                    this.f10631c[i12] = e10;
                                }
                                if (facebookRequestError != null) {
                                    String a2 = facebookRequestError.a();
                                    if (a2 != null) {
                                        str = a2;
                                    }
                                    throw new ya.j(yVar, str);
                                }
                                JSONObject jSONObject = yVar.f58471b;
                                if (jSONObject == null) {
                                    throw new ya.i("Error staging photo.");
                                }
                                String optString = jSONObject.optString(Param.URI);
                                if (optString == null) {
                                    throw new ya.i("Error staging photo.");
                                }
                                strArr2[i12] = optString;
                                countDownLatch.countDown();
                            }
                        };
                        Intrinsics.c(uri, "uri");
                        concurrentLinkedQueue.add(kotlin.jvm.internal.j.a0(y6, uri, r92).d());
                    } else {
                        strArr[i10] = uri.toString();
                        countDownLatch.countDown();
                    }
                    if (i11 > length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            countDownLatch.await();
            return strArr;
        } catch (Exception unused) {
            Iterator it2 = concurrentLinkedQueue.iterator();
            while (it2.hasNext()) {
                ((ya.w) it2.next()).cancel(true);
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        Y y6 = this.f10632d;
        ProgressDialog progressDialog = y6.f10639e;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        Exception[] excArr = this.f10631c;
        int length = excArr.length;
        int i10 = 0;
        while (i10 < length) {
            Exception exc = excArr[i10];
            i10++;
            if (exc != null) {
                y6.e(exc);
                return;
            }
        }
        if (strArr == null) {
            y6.e(new ya.i("Failed to stage photos for web dialog"));
            return;
        }
        List o3 = ArraysKt.o(strArr);
        if (o3.contains(null)) {
            y6.e(new ya.i("Failed to stage photos for web dialog"));
            return;
        }
        JSONArray jSONArray = new JSONArray((Collection) o3);
        Bundle bundle = this.f10630b;
        Intrinsics.d(bundle, "bundle");
        if (jSONArray instanceof boolean[]) {
            bundle.putBooleanArray("media", (boolean[]) jSONArray);
        } else if (jSONArray instanceof double[]) {
            bundle.putDoubleArray("media", (double[]) jSONArray);
        } else if (jSONArray instanceof int[]) {
            bundle.putIntArray("media", (int[]) jSONArray);
        } else if (jSONArray instanceof long[]) {
            bundle.putLongArray("media", (long[]) jSONArray);
        } else {
            bundle.putString("media", jSONArray.toString());
        }
        y6.f10635a = P4.y.b(A2.k.w(), ya.o.d() + "/dialog/" + this.f10629a, bundle).toString();
        ImageView imageView = y6.f10640f;
        if (imageView == null) {
            throw new IllegalStateException("Required value was null.");
        }
        y6.f((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
    }
}
