package Fi;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    public static final List f5184a = kotlin.collections.o.h("");

    public static final int a(int i10, int i11, String str) {
        boolean z5 = false;
        while (i10 < i11) {
            char charAt = str.charAt(i10);
            if (charAt != ':') {
                if (charAt == '[') {
                    z5 = true;
                } else if (charAt == ']') {
                    z5 = false;
                }
            } else if (!z5) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final void b(D d7, String urlString) {
        Intrinsics.d(d7, "<this>");
        Intrinsics.d(urlString, "urlString");
        if (StringsKt.G1(urlString)) {
            return;
        }
        try {
            c(d7, urlString);
        } catch (Throwable th2) {
            throw new F("Fail to parse url: ".concat(urlString), th2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0110, code lost:
    
        if (r13 >= 128) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:269:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e0 A[LOOP:3: B:58:0x00bd->B:66:0x00e0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e8 A[EDGE_INSN: B:67:0x00e8->B:68:0x00e8 BREAK  A[LOOP:3: B:58:0x00bd->B:66:0x00e0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011c A[LOOP:4: B:71:0x00fe->B:78:0x011c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0121 A[EDGE_INSN: B:79:0x0121->B:84:0x0121 BREAK  A[LOOP:4: B:71:0x00fe->B:78:0x011c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(Fi.D r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 1097
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Fi.G.c(Fi.D, java.lang.String):void");
    }
}
