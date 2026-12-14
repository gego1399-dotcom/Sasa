package Q6;

import C6.i;
import E6.E;
import L6.A;
import P6.h;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class c implements a {

    /* renamed from: b, reason: collision with root package name */
    public static final c f12790b = new c(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12791a;

    public /* synthetic */ c(int i10) {
        this.f12791a = i10;
    }

    @Override // Q6.a
    public final E o(E e10, i iVar) {
        Y6.b bVar;
        byte[] bArr;
        switch (this.f12791a) {
            case 0:
                return e10;
            default:
                ByteBuffer asReadOnlyBuffer = ((h) ((P6.c) e10.get()).f12361a.f12360b).f12381a.f1649d.asReadOnlyBuffer();
                AtomicReference atomicReference = Y6.c.f18667a;
                if (asReadOnlyBuffer.isReadOnly() || !asReadOnlyBuffer.hasArray()) {
                    bVar = null;
                } else {
                    bVar = new Y6.b(asReadOnlyBuffer.arrayOffset(), asReadOnlyBuffer.limit(), asReadOnlyBuffer.array());
                }
                if (bVar != null && bVar.f18665b == 0 && bVar.f18666c == bVar.f18664a.length) {
                    bArr = asReadOnlyBuffer.array();
                } else {
                    ByteBuffer asReadOnlyBuffer2 = asReadOnlyBuffer.asReadOnlyBuffer();
                    byte[] bArr2 = new byte[asReadOnlyBuffer2.limit()];
                    asReadOnlyBuffer2.get(bArr2);
                    bArr = bArr2;
                }
                return new A(bArr);
        }
    }
}
