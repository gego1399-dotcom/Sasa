package Fi;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import pl.C4601a;

/* renamed from: Fi.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0378c {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f5214a;

    /* renamed from: b, reason: collision with root package name */
    public static final Set f5215b;

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f5216c;

    /* renamed from: d, reason: collision with root package name */
    public static final Set f5217d;

    /* renamed from: e, reason: collision with root package name */
    public static final ArrayList f5218e;

    static {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        int collectionSizeOrDefault3;
        ArrayList h02 = CollectionsKt.h0(CollectionsKt.g0(new Qj.c('a', 'z'), new Qj.c('A', 'Z')), new Qj.c('0', '9'));
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(h02, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = h02.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf((byte) ((Character) it.next()).charValue()));
        }
        f5214a = CollectionsKt.K0(arrayList);
        f5215b = CollectionsKt.K0(CollectionsKt.h0(CollectionsKt.g0(new Qj.c('a', 'z'), new Qj.c('A', 'Z')), new Qj.c('0', '9')));
        CollectionsKt.K0(CollectionsKt.h0(CollectionsKt.g0(new Qj.c('a', 'f'), new Qj.c('A', 'F')), new Qj.c('0', '9')));
        Set o02 = ArraysKt.o0(new Character[]{':', '/', '?', '#', '[', ']', '@', '!', '$', '&', '\'', '(', ')', '*', ',', ';', '=', '-', '.', '_', '~', '+'});
        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(o02, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
        Iterator it2 = o02.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Byte.valueOf((byte) ((Character) it2.next()).charValue()));
        }
        f5216c = arrayList2;
        f5217d = ArraysKt.o0(new Character[]{':', '@', '!', '$', '&', '\'', '(', ')', '*', '+', ',', ';', '=', '-', '.', '_', '~'});
        kotlin.collections.G.q(f5215b, ArraysKt.o0(new Character[]{'!', '#', '$', '&', '+', '-', '.', '^', '_', '`', '|', '~'}));
        List listOf = CollectionsKt.listOf('-', '.', '_', '~');
        collectionSizeOrDefault3 = CollectionsKt__IterablesKt.collectionSizeOrDefault(listOf, 10);
        ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault3);
        Iterator it3 = listOf.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Byte.valueOf((byte) ((Character) it3.next()).charValue()));
        }
        f5218e = arrayList3;
    }

    public static final int a(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        if ('a' > c2 || c2 >= 'g') {
            return -1;
        }
        return c2 - 'W';
    }

    public static final String b(String str, int i10, int i11, boolean z5) {
        int i12 = i10;
        while (i12 < i11) {
            char charAt = str.charAt(i12);
            if (charAt == '%' || (z5 && charAt == '+')) {
                int i13 = i11 - i10;
                if (i13 > 255) {
                    i13 /= 3;
                }
                StringBuilder sb2 = new StringBuilder(i13);
                if (i12 > i10) {
                    sb2.append((CharSequence) str, i10, i12);
                }
                byte[] bArr = null;
                while (i12 < i11) {
                    char charAt2 = str.charAt(i12);
                    if (z5 && charAt2 == '+') {
                        sb2.append(' ');
                    } else if (charAt2 == '%') {
                        if (bArr == null) {
                            bArr = new byte[(i11 - i12) / 3];
                        }
                        int i14 = 0;
                        while (i12 < i11 && str.charAt(i12) == '%') {
                            int i15 = i12 + 2;
                            if (i15 >= i11) {
                                StringBuilder sb3 = new StringBuilder("Incomplete trailing HEX escape: ");
                                sb3.append(str.subSequence(i12, str.length()).toString());
                                sb3.append(", in ");
                                sb3.append((Object) str);
                                throw new E(A.B.j(i12, " at ", sb3));
                            }
                            int i16 = i12 + 1;
                            int a2 = a(str.charAt(i16));
                            int a10 = a(str.charAt(i15));
                            if (a2 == -1 || a10 == -1) {
                                throw new E("Wrong HEX escape: %" + str.charAt(i16) + str.charAt(i15) + ", in " + ((Object) str) + ", at " + i12);
                            }
                            bArr[i14] = (byte) ((a2 * 16) + a10);
                            i12 += 3;
                            i14++;
                        }
                        kotlin.collections.o.c(0, i14, bArr.length);
                        sb2.append(new String(bArr, 0, i14, kotlin.text.a.f50919a));
                    } else {
                        sb2.append(charAt2);
                    }
                    i12++;
                }
                String sb4 = sb2.toString();
                Intrinsics.c(sb4, "toString(...)");
                return sb4;
            }
            i12++;
        }
        if (i10 == 0 && i11 == str.length()) {
            return str.toString();
        }
        String substring = str.substring(i10, i11);
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static String c(String str) {
        int length = str.length();
        Charset charset = kotlin.text.a.f50919a;
        Intrinsics.d(str, "<this>");
        Intrinsics.d(charset, "charset");
        return b(str, 0, length, false);
    }

    public static String d(int i10, int i11, int i12, String str) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        boolean z5 = (i12 & 4) == 0;
        Charset charset = kotlin.text.a.f50919a;
        Intrinsics.d(str, "<this>");
        Intrinsics.d(charset, "charset");
        return b(str, i10, i11, z5);
    }

    public static final String e(String str, boolean z5) {
        Intrinsics.d(str, "<this>");
        StringBuilder sb2 = new StringBuilder();
        CharsetEncoder newEncoder = kotlin.text.a.f50919a.newEncoder();
        Intrinsics.c(newEncoder, "newEncoder(...)");
        int length = str.length();
        C4601a c4601a = new C4601a();
        if (length > 0) {
            int i10 = 0;
            do {
                byte[] p10 = com.bumptech.glide.c.p(newEncoder, str, i10, length);
                c4601a.h(p10.length, p10);
                int length2 = p10.length;
                if (length2 < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                i10 += length2;
            } while (i10 < length);
        }
        g(c4601a, new C0377b(z5, 0, sb2));
        return sb2.toString();
    }

    public static String f(int i10, String str) {
        int i11 = 0;
        boolean z5 = (i10 & 1) == 0;
        Intrinsics.d(str, "<this>");
        StringBuilder sb2 = new StringBuilder();
        Charset charset = kotlin.text.a.f50919a;
        while (i11 < str.length()) {
            char charAt = str.charAt(i11);
            if ((!z5 && charAt == '/') || f5215b.contains(Character.valueOf(charAt)) || f5217d.contains(Character.valueOf(charAt))) {
                sb2.append(charAt);
                i11++;
            } else {
                int i12 = (55296 > charAt || charAt >= 57344) ? 1 : 2;
                CharsetEncoder newEncoder = charset.newEncoder();
                Intrinsics.c(newEncoder, "newEncoder(...)");
                int i13 = i12 + i11;
                C4601a c4601a = new C4601a();
                if (i11 < i13) {
                    do {
                        byte[] p10 = com.bumptech.glide.c.p(newEncoder, str, i11, i13);
                        c4601a.h(p10.length, p10);
                        int length = p10.length;
                        if (length < 0) {
                            throw new IllegalStateException("Check failed.");
                        }
                        i11 += length;
                    } while (i11 < i13);
                }
                while (!c4601a.n1()) {
                    while (!c4601a.n1()) {
                        sb2.append(h(c4601a.readByte()));
                        Unit unit = Unit.INSTANCE;
                    }
                }
                i11 = i13;
            }
        }
        return sb2.toString();
    }

    public static final void g(C4601a c4601a, Function1 function1) {
        while (!c4601a.n1()) {
            while (!c4601a.n1()) {
                function1.invoke(Byte.valueOf(c4601a.readByte()));
            }
        }
    }

    public static final String h(byte b7) {
        int i10 = (b7 & 255) >> 4;
        int i11 = b7 & 15;
        return new String(new char[]{'%', (char) ((i10 < 0 || i10 >= 10) ? ((char) (i10 + 65)) - '\n' : i10 + 48), (char) ((i11 < 0 || i11 >= 10) ? ((char) (i11 + 65)) - '\n' : i11 + 48)});
    }
}
