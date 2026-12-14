package q0;

import androidx.room.I;
import dc.C2914i0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import y.C5252J;
import y.S;

/* renamed from: q0.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4624g implements InterfaceC4623f {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f54234a;

    /* renamed from: b, reason: collision with root package name */
    public final C5252J f54235b;

    /* renamed from: c, reason: collision with root package name */
    public C5252J f54236c;

    public C4624g(Map map, Function1 function1) {
        C5252J c5252j;
        this.f54234a = function1;
        if (map == null || map.isEmpty()) {
            c5252j = null;
        } else {
            c5252j = new C5252J(map.size());
            for (Map.Entry entry : map.entrySet()) {
                c5252j.m(entry.getKey(), entry.getValue());
            }
        }
        this.f54235b = c5252j;
    }

    @Override // q0.InterfaceC4623f
    public final InterfaceC4622e a(String str, Function0 function0) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!I.o1(str.charAt(i10))) {
                C5252J c5252j = this.f54236c;
                if (c5252j == null) {
                    long[] jArr = S.f57898a;
                    c5252j = new C5252J();
                    this.f54236c = c5252j;
                }
                Object g8 = c5252j.g(str);
                if (g8 == null) {
                    g8 = new ArrayList();
                    c5252j.m(str, g8);
                }
                ((List) g8).add(function0);
                return new C2914i0(17, c5252j, function0, str);
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }

    @Override // q0.InterfaceC4623f
    public final boolean d(Object obj) {
        return ((Boolean) this.f54234a.invoke(obj)).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    @Override // q0.InterfaceC4623f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map e() {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.C4624g.e():java.util.Map");
    }

    @Override // q0.InterfaceC4623f
    public final Object f(String str) {
        C5252J c5252j = this.f54235b;
        List list = c5252j != null ? (List) c5252j.k(str) : null;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && c5252j != null) {
            List subList = list.subList(1, list.size());
            int f6 = c5252j.f(str);
            if (f6 < 0) {
                f6 = ~f6;
            }
            Object[] objArr = c5252j.f57872c;
            Object obj = objArr[f6];
            c5252j.f57871b[f6] = str;
            objArr[f6] = subList;
        }
        return list.get(0);
    }
}
