package F;

import L.C0565h;
import dl.InterfaceC3054m;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;

/* renamed from: F.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0321a {

    /* renamed from: a, reason: collision with root package name */
    public final j0.e f4625a;

    public C0321a(int i10) {
        switch (i10) {
            case 1:
                this.f4625a = new j0.e(new C0565h[16]);
                break;
            default:
                this.f4625a = new j0.e(new C0333g[16]);
                break;
        }
    }

    public void a(CancellationException cancellationException) {
        j0.e eVar = this.f4625a;
        int i10 = eVar.f49737c;
        InterfaceC3054m[] interfaceC3054mArr = new InterfaceC3054m[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC3054mArr[i11] = ((C0333g) eVar.f49735a[i11]).f4662b;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            interfaceC3054mArr[i12].a(cancellationException);
        }
        if (eVar.f49737c == 0) {
            return;
        }
        H.b.c("uncancelled requests present");
    }

    public void b() {
        j0.e eVar = this.f4625a;
        Qj.g U12 = androidx.room.I.U1(0, eVar.f49737c);
        int i10 = U12.f12957a;
        int i11 = U12.f12958b;
        if (i10 <= i11) {
            while (true) {
                ((C0333g) eVar.f49735a[i10]).f4662b.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
                if (i10 == i11) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        eVar.g();
    }
}
