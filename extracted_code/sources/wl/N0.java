package wl;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes4.dex */
public final class N0 implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final N0 f57169a = new N0();

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f57170b = new p0("kotlin.uuid.Uuid", ul.e.f56456o);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        String concat;
        String uuidString = decoder.B();
        Intrinsics.d(uuidString, "uuidString");
        int length = uuidString.length();
        int i10 = 0;
        if (length == 32) {
            long j10 = 0;
            while (i10 < 16) {
                long j11 = j10 << 4;
                char charAt = uuidString.charAt(i10);
                if ((charAt >>> '\b') == 0) {
                    long j12 = kotlin.text.d.f50934b[charAt];
                    if (j12 >= 0) {
                        j10 = j11 | j12;
                        i10++;
                    }
                }
                Rj.J.S(i10, uuidString, "a hexadecimal digit");
                throw null;
            }
            long j13 = 0;
            for (int i11 = 16; i11 < 32; i11++) {
                long j14 = j13 << 4;
                char charAt2 = uuidString.charAt(i11);
                if ((charAt2 >>> '\b') == 0) {
                    long j15 = kotlin.text.d.f50934b[charAt2];
                    if (j15 >= 0) {
                        j13 = j14 | j15;
                    }
                }
                Rj.J.S(i11, uuidString, "a hexadecimal digit");
                throw null;
            }
            if (j10 != 0 || j13 != 0) {
                return new cl.b(j10, j13);
            }
        } else {
            if (length != 36) {
                StringBuilder sb2 = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                if (uuidString.length() <= 64) {
                    concat = uuidString;
                } else {
                    String substring = uuidString.substring(0, 64);
                    Intrinsics.c(substring, "substring(...)");
                    concat = substring.concat("...");
                }
                sb2.append(concat);
                sb2.append("\" of length ");
                sb2.append(uuidString.length());
                throw new IllegalArgumentException(sb2.toString());
            }
            long j16 = 0;
            while (i10 < 8) {
                long j17 = j16 << 4;
                char charAt3 = uuidString.charAt(i10);
                if ((charAt3 >>> '\b') == 0) {
                    long j18 = kotlin.text.d.f50934b[charAt3];
                    if (j18 >= 0) {
                        j16 = j17 | j18;
                        i10++;
                    }
                }
                Rj.J.S(i10, uuidString, "a hexadecimal digit");
                throw null;
            }
            if (uuidString.charAt(8) != '-') {
                Rj.J.S(8, uuidString, "'-' (hyphen)");
                throw null;
            }
            long j19 = 0;
            for (int i12 = 9; i12 < 13; i12++) {
                long j20 = j19 << 4;
                char charAt4 = uuidString.charAt(i12);
                if ((charAt4 >>> '\b') == 0) {
                    long j21 = kotlin.text.d.f50934b[charAt4];
                    if (j21 >= 0) {
                        j19 = j20 | j21;
                    }
                }
                Rj.J.S(i12, uuidString, "a hexadecimal digit");
                throw null;
            }
            if (uuidString.charAt(13) != '-') {
                Rj.J.S(13, uuidString, "'-' (hyphen)");
                throw null;
            }
            long j22 = 0;
            for (int i13 = 14; i13 < 18; i13++) {
                long j23 = j22 << 4;
                char charAt5 = uuidString.charAt(i13);
                if ((charAt5 >>> '\b') == 0) {
                    long j24 = kotlin.text.d.f50934b[charAt5];
                    if (j24 >= 0) {
                        j22 = j23 | j24;
                    }
                }
                Rj.J.S(i13, uuidString, "a hexadecimal digit");
                throw null;
            }
            if (uuidString.charAt(18) != '-') {
                Rj.J.S(18, uuidString, "'-' (hyphen)");
                throw null;
            }
            long j25 = 0;
            for (int i14 = 19; i14 < 23; i14++) {
                long j26 = j25 << 4;
                char charAt6 = uuidString.charAt(i14);
                if ((charAt6 >>> '\b') == 0) {
                    long j27 = kotlin.text.d.f50934b[charAt6];
                    if (j27 >= 0) {
                        j25 = j26 | j27;
                    }
                }
                Rj.J.S(i14, uuidString, "a hexadecimal digit");
                throw null;
            }
            if (uuidString.charAt(23) != '-') {
                Rj.J.S(23, uuidString, "'-' (hyphen)");
                throw null;
            }
            long j28 = 0;
            for (int i15 = 24; i15 < 36; i15++) {
                long j29 = j28 << 4;
                char charAt7 = uuidString.charAt(i15);
                if ((charAt7 >>> '\b') == 0) {
                    long j30 = kotlin.text.d.f50934b[charAt7];
                    if (j30 >= 0) {
                        j28 = j29 | j30;
                    }
                }
                Rj.J.S(i15, uuidString, "a hexadecimal digit");
                throw null;
            }
            long j31 = (j16 << 32) | (j19 << 16) | j22;
            long j32 = (j25 << 48) | j28;
            if (j31 != 0 || j32 != 0) {
                return new cl.b(j31, j32);
            }
        }
        return cl.b.f24113c;
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57170b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        cl.b value = (cl.b) obj;
        Intrinsics.d(value, "value");
        encoder.t(value.toString());
    }
}
