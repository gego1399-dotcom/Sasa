package G2;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public interface q {
    static long a(q qVar) {
        byte[] bArr = (byte[]) ((r) qVar).f5530b.get("exo_len");
        if (bArr != null) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return -1L;
    }
}
