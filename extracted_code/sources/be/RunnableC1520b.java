package be;

import androidx.room.I;
import com.google.android.recaptcha.internal.I7;
import dc.C2914i0;
import de.H;
import java.util.Arrays;
import java.util.concurrent.ScheduledExecutorService;
import tc.C4874j;
import tc.C4881q;

/* renamed from: be.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1520b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f22998a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f22999b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f23000c;

    public /* synthetic */ RunnableC1520b(s sVar, boolean z5, boolean z6) {
        this.f22998a = sVar;
        this.f22999b = z5;
        this.f23000c = z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f22998a;
        ScheduledExecutorService scheduledExecutorService = sVar.f23073x;
        C2914i0 c2914i0 = sVar.f23074y;
        m mVar = sVar.f23060h;
        kotlin.jvm.internal.j.O(mVar == m.f23022a, "Not in disconnected state: %s", mVar);
        sVar.f23060h = m.f23023b;
        long j10 = sVar.f23047B + 1;
        sVar.f23047B = j10;
        C4874j c4874j = new C4874j();
        c2914i0.i("Trying to fetch auth token", null, new Object[0]);
        Ag.b bVar = sVar.f23071v;
        ((H) bVar.f826b).f(this.f22999b, new I7((ScheduledExecutorService) bVar.f827c, new f(0, c4874j)));
        C4874j c4874j2 = new C4874j();
        c2914i0.i("Trying to fetch app check token", null, new Object[0]);
        Ag.b bVar2 = sVar.f23072w;
        ((H) bVar2.f826b).f(this.f23000c, new I7((ScheduledExecutorService) bVar2.f827c, new f(1, c4874j2)));
        C4881q c4881q = c4874j.f55147a;
        C4881q c4881q2 = c4874j2.f55147a;
        C4881q W12 = I.W1(Arrays.asList(c4881q, c4881q2));
        W12.f(scheduledExecutorService, new Jd.b(sVar, j10, c4881q, c4881q2));
        W12.e(scheduledExecutorService, new C1521c(sVar, j10));
    }
}
