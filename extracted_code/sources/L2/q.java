package L2;

import C2.P;
import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
import u3.C4904b;

/* loaded from: classes3.dex */
public final class q implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final g3.b f9655a;

    /* renamed from: b, reason: collision with root package name */
    public final e f9656b;

    /* renamed from: f, reason: collision with root package name */
    public M2.c f9660f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f9661g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f9662h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f9663i;

    /* renamed from: e, reason: collision with root package name */
    public final TreeMap f9659e = new TreeMap();

    /* renamed from: d, reason: collision with root package name */
    public final Handler f9658d = P.q(this);

    /* renamed from: c, reason: collision with root package name */
    public final C4904b f9657c = new C4904b(false);

    public q(M2.c cVar, e eVar, g3.b bVar) {
        this.f9660f = cVar;
        this.f9656b = eVar;
        this.f9655a = bVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (!this.f9663i) {
            if (message.what != 1) {
                return false;
            }
            o oVar = (o) message.obj;
            long j10 = oVar.f9648a;
            long j11 = oVar.f9649b;
            Long valueOf = Long.valueOf(j11);
            TreeMap treeMap = this.f9659e;
            Long l10 = (Long) treeMap.get(valueOf);
            if (l10 == null) {
                treeMap.put(Long.valueOf(j11), Long.valueOf(j10));
                return true;
            }
            if (l10.longValue() > j10) {
                treeMap.put(Long.valueOf(j11), Long.valueOf(j10));
            }
        }
        return true;
    }
}
