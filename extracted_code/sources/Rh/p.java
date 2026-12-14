package Rh;

import android.location.Location;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.flutter.map.constants.Param;
import g0.AbstractC3328c;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;
import tc.InterfaceC4870f;

/* loaded from: classes4.dex */
public final /* synthetic */ class p implements InterfaceC4870f, w5.a, x5.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14534a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f14535b;

    public /* synthetic */ p(io.flutter.plugin.common.a aVar, int i10) {
        this.f14534a = i10;
        this.f14535b = aVar;
    }

    @Override // x5.n
    public void a(Location location) {
        this.f14535b.success(Qf.b.w(location));
    }

    public void b(int i10) {
        int i11;
        int d7 = AbstractC3328c.d(i10);
        if (d7 != 0) {
            i11 = 1;
            if (d7 != 1) {
                i11 = 2;
                if (d7 != 2) {
                    i11 = 3;
                    if (d7 != 3) {
                        throw new IndexOutOfBoundsException();
                    }
                }
            }
        } else {
            i11 = 0;
        }
        this.f14535b.success(Integer.valueOf(i11));
    }

    public void c(Hi.g gVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(Param.WIDTH, Double.valueOf(gVar.f6663b));
        hashMap.put(Param.HEIGHT, Double.valueOf(gVar.f6664c));
        this.f14535b.success(hashMap);
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task completedTask) {
        switch (this.f14534a) {
            case 1:
                io.flutter.plugin.common.a aVar = this.f14535b;
                Intrinsics.d(completedTask, "completedTask");
                try {
                    aVar.success(completedTask.k(Fb.c.class));
                    break;
                } catch (Exception e10) {
                    aVar.error(String.valueOf(e10 instanceof Fb.c ? ((Fb.c) e10).f5104a.f28743a : -1), e10.getMessage(), null);
                    return;
                }
            default:
                this.f14535b.success(null);
                break;
        }
    }

    @Override // w5.a
    public void onError(int i10) {
        switch (this.f14534a) {
            case 3:
                this.f14535b.error(AbstractC4307q.c(i10), AbstractC4307q.a(i10), null);
                break;
            case 4:
            default:
                this.f14535b.error(AbstractC4307q.c(i10), AbstractC4307q.a(i10), null);
                break;
            case 5:
                this.f14535b.error(AbstractC4307q.c(i10), AbstractC4307q.a(i10), null);
                break;
        }
    }
}
