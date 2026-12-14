package Hi;

import F.Z;
import Fi.v;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6661a = 0;

    static {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        long j10;
        io.sentry.config.a.r(v.f5247f, new Z(7), new Aj.c(3, (byte) 0));
        Qj.g gVar = new Qj.g(0, 255, 1);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(gVar, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = gVar.iterator();
        while (((Qj.f) it).f12962c) {
            int nextInt = ((x) it).nextInt();
            if (48 > nextInt || nextInt >= 58) {
                long j11 = nextInt;
                long j12 = 97;
                if (j11 < 97 || j11 > 102) {
                    j12 = 65;
                    if (j11 < 65 || j11 > 70) {
                        j10 = -1;
                    }
                }
                j10 = 10 + (j11 - j12);
            } else {
                j10 = nextInt - 48;
            }
            arrayList.add(Long.valueOf(j10));
        }
        CollectionsKt.H0(arrayList);
        Qj.g gVar2 = new Qj.g(0, 15, 1);
        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(gVar2, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
        Iterator it2 = gVar2.iterator();
        while (((Qj.f) it2).f12962c) {
            int nextInt2 = ((x) it2).nextInt();
            arrayList2.add(Byte.valueOf((byte) (nextInt2 < 10 ? nextInt2 + 48 : (char) (((char) (nextInt2 + 97)) - '\n'))));
        }
        CollectionsKt.toByteArray(arrayList2);
    }

    public static final int a(CharSequence charSequence, int i10, int i11) {
        Intrinsics.d(charSequence, "<this>");
        int i12 = 0;
        while (i10 < i11) {
            int charAt = charSequence.charAt(i10);
            if (65 <= charAt && charAt < 91) {
                charAt += 32;
            }
            i12 = (i12 * 31) + charAt;
            i10++;
        }
        return i12;
    }

    public static final void b(b bVar, int i10) {
        throw new NumberFormatException("Invalid number: " + ((Object) bVar) + ", wrong digit: " + bVar.charAt(i10) + " at position " + i10);
    }
}
