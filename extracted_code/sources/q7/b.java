package q7;

import Ak.C0113j;
import Ak.C0119p;
import I3.k;
import Qj.g;
import V9.f;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import mi.AbstractC4307q;
import nf.C4430a;
import r2.AbstractC4687a;
import rh.InterfaceC4723b;
import sk.p;
import ug.C4952y;
import uk.G;
import vk.C5070a;
import wk.InterfaceC5126e;
import xk.e;
import xl.l;
import y4.C5316i;
import yk.d;
import yk.h;
import yl.C;

/* loaded from: classes3.dex */
public abstract class b implements InterfaceC4723b {
    public static final void a(Encoder encoder) {
        Intrinsics.d(encoder, "<this>");
        if ((encoder instanceof C ? (C) encoder : null) != null) {
            return;
        }
        throw new IllegalStateException(AbstractC4307q.g(w.f50902a, encoder.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ")));
    }

    public static final l b(Decoder decoder) {
        Intrinsics.d(decoder, "<this>");
        l lVar = decoder instanceof l ? (l) decoder : null;
        if (lVar != null) {
            return lVar;
        }
        throw new IllegalStateException(AbstractC4307q.g(w.f50902a, decoder.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ")));
    }

    public static C4952y c(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.navideck.universal_ble.CharacteristicProperty>");
        List list2 = (List) obj2;
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.List<com.navideck.universal_ble.PeripheralAttributePermission>");
        return new C4952y(str, list2, (List) obj3, (List) list.get(3), (byte[]) list.get(4));
    }

    public static final p d(G proto, InterfaceC5126e nameResolver, k typeTable, boolean z5, boolean z6, boolean z10) {
        Intrinsics.d(proto, "proto");
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(typeTable, "typeTable");
        C0119p propertySignature = xk.k.f57762d;
        Intrinsics.c(propertySignature, "propertySignature");
        e eVar = (e) AbstractC4687a.f(proto, propertySignature);
        if (eVar != null) {
            if (z5) {
                C0113j c0113j = h.f58562a;
                d b7 = h.b(proto, nameResolver, typeTable, z10);
                if (b7 != null) {
                    return C5316i.d(b7);
                }
            } else if (z6 && (eVar.f57716b & 2) == 2) {
                xk.c cVar = eVar.f57718d;
                Intrinsics.c(cVar, "signature.syntheticMethod");
                return new p(nameResolver.getString(cVar.f57703c).concat(nameResolver.getString(cVar.f57704d)));
            }
        }
        return null;
    }

    public static String f() {
        return SharePlusPendingIntent.f42469a;
    }

    public static f g(C4430a c4430a, V9.c imageMapper) {
        Intrinsics.d(imageMapper, "imageMapper");
        return new f(imageMapper);
    }

    public static C5070a h(InputStream inputStream) {
        int collectionSizeOrDefault;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        g gVar = new g(1, dataInputStream.readInt(), 1);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(gVar, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = gVar.iterator();
        while (((Qj.f) it).f12962c) {
            ((x) it).nextInt();
            arrayList.add(Integer.valueOf(dataInputStream.readInt()));
        }
        int[] F02 = CollectionsKt.F0(arrayList);
        return new C5070a(Arrays.copyOf(F02, F02.length));
    }

    public static void i() {
        SharePlusPendingIntent.f42469a = "";
    }
}
