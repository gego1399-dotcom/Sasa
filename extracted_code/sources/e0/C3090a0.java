package e0;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function0;
import z0.C5364b;

/* renamed from: e0.a0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3090a0 implements L0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43514a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Km.f f43515b;

    public /* synthetic */ C3090a0(Km.f fVar, int i10) {
        this.f43514a = i10;
        this.f43515b = fVar;
    }

    @Override // L0.a
    public final long E(int i10, long j10, long j11) {
        switch (this.f43514a) {
            case 0:
                Km.f fVar = this.f43515b;
                J1 j12 = (J1) fVar.f9360b;
                if (!((Boolean) ((Function0) fVar.f9363e).invoke()).booleanValue()) {
                    return 0L;
                }
                j12.f43258b.g(C5364b.d(j10) + j12.f43258b.e());
                if ((j12.b() == BitmapDescriptorFactory.HUE_RED || j12.b() == j12.c()) && C5364b.d(j10) == BitmapDescriptorFactory.HUE_RED && C5364b.d(j11) > BitmapDescriptorFactory.HUE_RED) {
                    j12.f43258b.g(BitmapDescriptorFactory.HUE_RED);
                }
                j12.d(C5364b.d(j10) + j12.b());
                return 0L;
            default:
                Km.f fVar2 = this.f43515b;
                J1 j13 = (J1) fVar2.f9360b;
                if (((Boolean) ((Function0) fVar2.f9363e).invoke()).booleanValue()) {
                    j13.f43258b.g(C5364b.d(j10) + j13.f43258b.e());
                    if (C5364b.d(j11) < BitmapDescriptorFactory.HUE_RED || C5364b.d(j10) < BitmapDescriptorFactory.HUE_RED) {
                        float b7 = j13.b();
                        j13.d(C5364b.d(j10) + j13.b());
                        return q1.j.c(BitmapDescriptorFactory.HUE_RED, j13.b() - b7);
                    }
                    if (C5364b.d(j10) == BitmapDescriptorFactory.HUE_RED && C5364b.d(j11) > BitmapDescriptorFactory.HUE_RED) {
                        j13.f43258b.g(BitmapDescriptorFactory.HUE_RED);
                    }
                    if (C5364b.d(j11) > BitmapDescriptorFactory.HUE_RED) {
                        float b8 = j13.b();
                        j13.d(C5364b.d(j11) + j13.b());
                        return q1.j.c(BitmapDescriptorFactory.HUE_RED, j13.b() - b8);
                    }
                }
                return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    @Override // L0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(long r12, long r14, kotlin.coroutines.Continuation r16) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C3090a0.j(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // L0.a
    public final long t(int i10, long j10) {
        switch (this.f43514a) {
            case 0:
                Km.f fVar = this.f43515b;
                J1 j12 = (J1) fVar.f9360b;
                if (((Boolean) ((Function0) fVar.f9363e).invoke()).booleanValue()) {
                    float b7 = j12.b();
                    j12.d(C5364b.d(j10) + j12.b());
                    if (b7 != j12.b()) {
                        break;
                    }
                }
                break;
            default:
                Km.f fVar2 = this.f43515b;
                J1 j13 = (J1) fVar2.f9360b;
                if (((Boolean) ((Function0) fVar2.f9363e).invoke()).booleanValue() && C5364b.d(j10) <= BitmapDescriptorFactory.HUE_RED) {
                    float b8 = j13.b();
                    j13.d(C5364b.d(j10) + j13.b());
                    if (b8 != j13.b()) {
                        break;
                    }
                }
                break;
        }
        return C5364b.a(j10, BitmapDescriptorFactory.HUE_RED, 2);
    }
}
