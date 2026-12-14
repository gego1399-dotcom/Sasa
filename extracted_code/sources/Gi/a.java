package Gi;

import Fi.AbstractC0380e;
import Fi.C0382g;
import androidx.room.I;
import dl.G;
import io.ktor.utils.io.InterfaceC3796t;
import java.io.IOException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import ql.C4673a;

/* loaded from: classes4.dex */
public final class a implements G {

    /* renamed from: a, reason: collision with root package name */
    public final Aj.k f5740a;

    public a(Aj.k coroutineContext, InterfaceC3796t channel, String str, Long l10) {
        int i10;
        char c2;
        char c4;
        char c10;
        Intrinsics.d(coroutineContext, "coroutineContext");
        Intrinsics.d(channel, "channel");
        this.f5740a = coroutineContext;
        C4673a c4673a = n.f5779a;
        C0382g c0382g = AbstractC0380e.f5221a;
        boolean z5 = true;
        if (!StringsKt.T1(str, "multipart/", true)) {
            String message = "Failed to parse multipart: Content-Type should be multipart/* but it is " + ((Object) str);
            Intrinsics.d(message, "message");
            throw new Hi.h(message);
        }
        int length = str.length();
        char c11 = 0;
        int i11 = 0;
        while (true) {
            c2 = 3;
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            char charAt = str.charAt(i10);
            if (c11 != 0) {
                if (c11 != 1) {
                    if (c11 == 2) {
                        if (charAt != '\"') {
                            if (charAt != ',') {
                                if (charAt != ';') {
                                }
                                c11 = 1;
                            }
                            c11 = 0;
                        }
                        c11 = 3;
                    } else if (c11 != 3) {
                        if (c11 != 4) {
                        }
                        c11 = 3;
                    } else {
                        if (charAt != '\"') {
                            if (charAt == '\\') {
                                c11 = 4;
                            }
                        }
                        c11 = 1;
                    }
                } else if (charAt == '=') {
                    c11 = 2;
                } else if (charAt != ';') {
                    if (charAt != ',') {
                        if (charAt != ' ') {
                            if (i11 == 0 && StringsKt.S1(i10, str)) {
                                break;
                            } else {
                                i11++;
                            }
                        } else {
                            continue;
                        }
                    }
                    c11 = 0;
                }
            } else {
                i10 = charAt != ';' ? i10 + 1 : 0;
                c11 = 1;
            }
            i11 = 0;
        }
        if (i10 == -1) {
            throw new IOException("Failed to parse multipart: Content-Type's boundary parameter is missing");
        }
        int i12 = i10 + 9;
        byte[] bArr = new byte[74];
        u uVar = new u();
        n.c(uVar, bArr, (byte) 13);
        n.c(uVar, bArr, (byte) 10);
        n.c(uVar, bArr, (byte) 45);
        n.c(uVar, bArr, (byte) 45);
        int length2 = str.length();
        char c12 = 0;
        while (i12 < length2) {
            char charAt2 = str.charAt(i12);
            int i13 = charAt2 & 65535;
            if (i13 > 127) {
                StringBuilder sb2 = new StringBuilder("Failed to parse multipart: wrong boundary byte 0x");
                I.P(16);
                String num = Integer.toString(i13, 16);
                Intrinsics.c(num, "toString(...)");
                sb2.append(num);
                sb2.append(" - should be 7bit character");
                throw new IOException(sb2.toString());
            }
            if (c12 == 0) {
                c4 = ',';
                c10 = ';';
                if (charAt2 == ' ') {
                    continue;
                } else if (charAt2 == '\"') {
                    c12 = 2;
                } else {
                    if (charAt2 == ',' || charAt2 == ';') {
                        break;
                    }
                    n.c(uVar, bArr, (byte) i13);
                    c12 = 1;
                }
                i12++;
                z5 = true;
                c2 = 3;
            } else if (c12 == z5) {
                if (charAt2 == ' ') {
                    break;
                }
                c4 = ',';
                if (charAt2 == ',') {
                    break;
                }
                c10 = ';';
                if (charAt2 == ';') {
                    break;
                }
                n.c(uVar, bArr, (byte) i13);
                i12++;
                z5 = true;
                c2 = 3;
            } else {
                if (c12 == 2) {
                    if (charAt2 == '\"') {
                        break;
                    } else if (charAt2 != '\\') {
                        n.c(uVar, bArr, (byte) i13);
                    } else {
                        c12 = c2;
                    }
                } else if (c12 == c2) {
                    n.c(uVar, bArr, (byte) i13);
                    c12 = 2;
                }
                c4 = ',';
                c10 = ';';
                i12++;
                z5 = true;
                c2 = 3;
            }
        }
        int i14 = uVar.f50900a;
        if (i14 == 4) {
            throw new IOException("Empty multipart boundary is not allowed");
        }
        I.v1(this, new j(channel, new C4673a(0, ArraysKt.copyOfRange(bArr, 0, i14)), l10, null));
    }

    @Override // dl.G
    public final Aj.k getCoroutineContext() {
        return this.f5740a;
    }
}
