package pd;

import Ad.b0;
import O4.M;
import com.google.crypto.tink.shaded.protobuf.AbstractC2606a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.F;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.logging.Logger;
import ji.y;
import od.AbstractC4508m;
import od.C4500e;
import od.InterfaceC4496a;

/* loaded from: classes3.dex */
public final class j implements InterfaceC4496a {

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f53964c = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    public final b0 f53965a;

    /* renamed from: b, reason: collision with root package name */
    public final Bd.d f53966b;

    public j(b0 b0Var, Bd.d dVar) {
        this.f53965a = b0Var;
        this.f53966b = dVar;
    }

    @Override // od.InterfaceC4496a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        AbstractC2606a g8;
        b0 b0Var = this.f53965a;
        Logger logger = AbstractC4508m.f53471a;
        synchronized (AbstractC4508m.class) {
            try {
                M m = ((C4500e) AbstractC4508m.f53472b.get()).a(b0Var.r()).f53455a;
                Class cls = (Class) m.f11089c;
                if (!((Map) m.f11088b).keySet().contains(cls) && !Void.class.equals(cls)) {
                    throw new IllegalArgumentException("Given internalKeyMananger " + m.toString() + " does not support primitive class " + cls.getName());
                }
                if (!((Boolean) AbstractC4508m.f53474d.get(b0Var.r())).booleanValue()) {
                    throw new GeneralSecurityException("newKey-operation not permitted for key type " + b0Var.r());
                }
                AbstractC2615j s6 = b0Var.s();
                try {
                    y f6 = m.f();
                    AbstractC2606a u = f6.u(s6);
                    f6.A(u);
                    g8 = f6.g(u);
                } catch (F e10) {
                    throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) m.f().f50144b).getName()), e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        byte[] c2 = g8.c();
        byte[] a2 = this.f53966b.a(c2, f53964c);
        byte[] a10 = ((InterfaceC4496a) AbstractC4508m.c(this.f53965a.r(), c2)).a(bArr, bArr2);
        return ByteBuffer.allocate(a2.length + 4 + a10.length).putInt(a2.length).put(a2).put(a10).array();
    }

    @Override // od.InterfaceC4496a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            int i10 = wrap.getInt();
            if (i10 <= 0 || i10 > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i10];
            wrap.get(bArr3, 0, i10);
            byte[] bArr4 = new byte[wrap.remaining()];
            wrap.get(bArr4, 0, wrap.remaining());
            return ((InterfaceC4496a) AbstractC4508m.c(this.f53965a.r(), this.f53966b.b(bArr3, f53964c))).b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e10) {
            e = e10;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e11) {
            e = e11;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e12) {
            e = e12;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
