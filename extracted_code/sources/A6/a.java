package A6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Binder;
import android.os.Process;
import android.util.Base64;
import android.view.View;
import com.adjust.sdk.AdjustFactory;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.measurement.C2200i5;
import com.google.android.gms.measurement.internal.zzbh;
import de.C2951b;
import de.C2957h;
import de.F;
import de.M;
import ee.C3203a;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import nc.BinderC4405n0;
import nc.C4372c0;
import nc.E1;
import nc.W;
import x2.RunnableC5180a;

/* loaded from: classes3.dex */
public final class a implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f652a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f653b;

    public /* synthetic */ a(int i10, Object obj) {
        this.f652a = i10;
        this.f653b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f652a) {
            case 0:
                synchronized (((e) this.f653b)) {
                    try {
                        e eVar = (e) this.f653b;
                        if (eVar.f673i == null) {
                            return null;
                        }
                        eVar.o();
                        if (((e) this.f653b).g()) {
                            ((e) this.f653b).l();
                            ((e) this.f653b).f675k = 0;
                        }
                        return null;
                    } finally {
                    }
                }
            case 1:
                View view = (View) ((WeakReference) this.f653b).get();
                if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                    return "";
                }
                Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                view.draw(new Canvas(createBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                createBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
                String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                Intrinsics.c(encodeToString, "encodeToString(outputStream.toByteArray(), Base64.NO_WRAP)");
                return encodeToString;
            case 2:
                F f6 = (F) this.f653b;
                f6.f42346g.o();
                M m = f6.f42341b;
                m.getClass();
                ArrayList arrayList = new ArrayList((ArrayList) m.f42362b);
                m.f42361a = C2951b.f42369b;
                m.f42362b = new ArrayList();
                if (arrayList.isEmpty()) {
                    return Collections.EMPTY_LIST;
                }
                return F.a(f6, new C3203a(C2957h.f42393d, new ge.d(Boolean.TRUE), true));
            case 3:
                return new C2200i5(((C4372c0) this.f653b).m);
            case 4:
                BinderC4405n0 binderC4405n0 = (BinderC4405n0) this.f653b;
                binderC4405n0.f52753a.W();
                W w6 = binderC4405n0.f52753a.f52287i;
                E1.U(w6);
                w6.B();
                throw new IllegalStateException("Unexpected call on client side");
            case 5:
                try {
                    return ((Callable) this.f653b).call();
                } catch (Throwable th2) {
                    AdjustFactory.getLogger().error("Callable error [%s] of type [%s]", th2.getMessage(), th2.getClass().getCanonicalName());
                    return null;
                }
            default:
                RunnableC5180a runnableC5180a = (RunnableC5180a) this.f653b;
                runnableC5180a.f57379d.set(true);
                try {
                    Process.setThreadPriority(10);
                    com.google.android.gms.auth.api.signin.internal.b bVar = runnableC5180a.f57380e;
                    Iterator it = bVar.f28667j.iterator();
                    int i10 = 0;
                    while (it.hasNext()) {
                        if (((GoogleApiClient) it.next()).maybeSignIn(bVar)) {
                            i10++;
                        }
                    }
                    try {
                        bVar.f28666i.tryAcquire(i10, 5L, TimeUnit.SECONDS);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th3) {
                    try {
                        runnableC5180a.f57378c.set(true);
                        throw th3;
                    } finally {
                        runnableC5180a.a(null);
                    }
                }
        }
    }

    public a(BinderC4405n0 binderC4405n0, zzbh zzbhVar, String str) {
        this.f652a = 4;
        this.f653b = binderC4405n0;
    }

    public a(View view) {
        this.f652a = 1;
        this.f653b = new WeakReference(view);
    }
}
