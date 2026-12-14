package Ha;

import C2.C0210c;
import Na.z;
import Od.m;
import Od.p;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import ya.o;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6283a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f6284b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6285c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6286d;

    public /* synthetic */ a(p pVar, long j10, String str) {
        this.f6286d = pVar;
        this.f6284b = j10;
        this.f6285c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0210c c0210c;
        switch (this.f6283a) {
            case 0:
                long j10 = this.f6284b;
                String str = this.f6285c;
                Context appContext = (Context) this.f6286d;
                C0210c c0210c2 = d.f6295f;
                Long l10 = c0210c2 == null ? null : (Long) c0210c2.f2324c;
                if (d.f6295f == null) {
                    d.f6295f = new C0210c(Long.valueOf(j10), null);
                    String[] strArr = k.f6314a;
                    String str2 = d.f6297h;
                    Intrinsics.c(appContext, "appContext");
                    k.e(appContext, str, str2);
                } else if (l10 != null) {
                    long longValue = j10 - l10.longValue();
                    String str3 = d.f6290a;
                    z zVar = z.f10739a;
                    if (longValue > (z.b(o.b()) == null ? 60 : r4.f10721b) * 1000) {
                        String[] strArr2 = k.f6314a;
                        k.f(str, d.f6295f, d.f6297h);
                        String str4 = d.f6297h;
                        Intrinsics.c(appContext, "appContext");
                        k.e(appContext, str, str4);
                        d.f6295f = new C0210c(Long.valueOf(j10), null);
                    } else if (longValue > 1000 && (c0210c = d.f6295f) != null) {
                        c0210c.f2322a++;
                    }
                }
                C0210c c0210c3 = d.f6295f;
                if (c0210c3 != null) {
                    c0210c3.f2324c = Long.valueOf(j10);
                }
                C0210c c0210c4 = d.f6295f;
                if (c0210c4 != null) {
                    c0210c4.g();
                    break;
                }
                break;
            default:
                p pVar = (p) this.f6286d;
                pVar.f11362p.f12447b.a(new m(0, this.f6284b, pVar, this.f6285c));
                break;
        }
    }

    public /* synthetic */ a(Context context, String str, long j10) {
        this.f6284b = j10;
        this.f6285c = str;
        this.f6286d = context;
    }
}
