package nc;

import android.os.Bundle;
import java.util.Objects;

/* renamed from: nc.k0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC4396k0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52716a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f52717b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f52718c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f52719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f52720e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f52721f;

    public RunnableC4396k0(BinderC4405n0 binderC4405n0, String str, String str2, String str3, long j10) {
        this.f52718c = str;
        this.f52719d = str2;
        this.f52720e = str3;
        this.f52717b = j10;
        this.f52721f = binderC4405n0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52716a) {
            case 0:
                String str = (String) this.f52719d;
                BinderC4405n0 binderC4405n0 = (BinderC4405n0) this.f52721f;
                String str2 = (String) this.f52718c;
                if (str2 != null) {
                    V0 v02 = new V0((String) this.f52720e, this.f52717b, str2);
                    E1 e12 = binderC4405n0.f52753a;
                    e12.c().B();
                    String str3 = e12.f52276H;
                    if (str3 != null) {
                        str3.equals(str);
                    }
                    e12.f52276H = str;
                    e12.f52275G = v02;
                    break;
                } else {
                    E1 e13 = binderC4405n0.f52753a;
                    e13.c().B();
                    String str4 = e13.f52276H;
                    if (str4 == null || str4.equals(str)) {
                        e13.f52276H = str;
                        e13.f52275G = null;
                        break;
                    }
                }
                break;
            default:
                Bundle bundle = (Bundle) this.f52718c;
                bundle.remove("screen_name");
                bundle.remove("screen_class");
                Y0 y02 = (Y0) this.f52721f;
                K1 k12 = ((C4390i0) y02.f50144b).f52676j;
                C4390i0.k(k12);
                y02.H((V0) this.f52719d, (V0) this.f52720e, this.f52717b, true, k12.L("screen_view", bundle, null, false));
                break;
        }
    }

    public RunnableC4396k0(Y0 y02, Bundle bundle, V0 v02, V0 v03, long j10) {
        this.f52718c = bundle;
        this.f52719d = v02;
        this.f52720e = v03;
        this.f52717b = j10;
        Objects.requireNonNull(y02);
        this.f52721f = y02;
    }
}
