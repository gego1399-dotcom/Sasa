package V9;

import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class h implements L8.a {
    public static Y9.d b(Z9.g gVar) {
        String str = gVar != null ? gVar.f19218a : null;
        if (str == null) {
            str = "";
        }
        Integer num = gVar != null ? gVar.f19219b : null;
        return new Y9.d(androidx.compose.runtime.d.j(str), androidx.compose.runtime.d.j(num), androidx.compose.runtime.d.j(Boolean.valueOf((StringsKt.G1(str) && num == null) ? false : true)));
    }

    @Override // L8.a
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return b((Z9.g) obj);
    }
}
