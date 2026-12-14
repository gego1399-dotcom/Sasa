package xe;

import C5.i;
import C5.n;
import android.util.Base64OutputStream;
import com.adjust.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: xe.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC5198b implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57510a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5199c f57511b;

    public /* synthetic */ CallableC5198b(C5199c c5199c, int i10) {
        this.f57510a = i10;
        this.f57511b = c5199c;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String byteArrayOutputStream;
        int i10 = this.f57510a;
        C5199c c5199c = this.f57511b;
        switch (i10) {
            case 0:
                synchronized (c5199c) {
                    try {
                        g gVar = (g) c5199c.f57512a.get();
                        ArrayList a2 = gVar.a();
                        synchronized (gVar) {
                            gVar.f57535a.a(new i(10, gVar));
                        }
                        JSONArray jSONArray = new JSONArray();
                        for (int i11 = 0; i11 < a2.size(); i11++) {
                            C5197a c5197a = (C5197a) a2.get(i11);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", c5197a.c());
                            jSONObject.put("dates", new JSONArray((Collection) c5197a.b()));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put("version", "2");
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes(Constants.ENCODING));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                byteArrayOutputStream = byteArrayOutputStream2.toString(Constants.ENCODING);
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return byteArrayOutputStream;
            default:
                synchronized (c5199c) {
                    g gVar2 = (g) c5199c.f57512a.get();
                    long currentTimeMillis = System.currentTimeMillis();
                    String a10 = ((Fe.b) c5199c.f57514c.get()).a();
                    synchronized (gVar2) {
                        gVar2.f57535a.a(new n(gVar2, gVar2.b(currentTimeMillis), a10, za.f.z0(a10), 2));
                    }
                }
                return null;
        }
    }
}
