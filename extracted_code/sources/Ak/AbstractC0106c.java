package Ak;

import java.io.ByteArrayInputStream;
import java.io.IOException;

/* renamed from: Ak.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0106c implements z {
    static {
        int i10 = C0113j.f926b;
    }

    public final AbstractC0105b b(ByteArrayInputStream byteArrayInputStream, C0113j c0113j) {
        AbstractC0105b abstractC0105b;
        try {
            int read = byteArrayInputStream.read();
            if (read == -1) {
                abstractC0105b = null;
            } else {
                if ((read & 128) != 0) {
                    read &= 127;
                    int i10 = 7;
                    while (true) {
                        if (i10 >= 32) {
                            while (i10 < 64) {
                                int read2 = byteArrayInputStream.read();
                                if (read2 == -1) {
                                    throw C0122t.a();
                                }
                                if ((read2 & 128) != 0) {
                                    i10 += 7;
                                }
                            }
                            throw new C0122t("CodedInputStream encountered a malformed varint.");
                        }
                        int read3 = byteArrayInputStream.read();
                        if (read3 == -1) {
                            throw C0122t.a();
                        }
                        read |= (read3 & 127) << i10;
                        if ((read3 & 128) == 0) {
                            break;
                        }
                        i10 += 7;
                    }
                }
                C0109f c0109f = new C0109f(new C0104a(byteArrayInputStream, read));
                AbstractC0105b abstractC0105b2 = (AbstractC0105b) a(c0109f, c0113j);
                try {
                    c0109f.a(0);
                    abstractC0105b = abstractC0105b2;
                } catch (C0122t e10) {
                    e10.f944a = abstractC0105b2;
                    throw e10;
                }
            }
            if (abstractC0105b == null || abstractC0105b.isInitialized()) {
                return abstractC0105b;
            }
            C0122t c0122t = new C0122t(new K().getMessage());
            c0122t.f944a = abstractC0105b;
            throw c0122t;
        } catch (IOException e11) {
            throw new C0122t(e11.getMessage());
        }
    }
}
