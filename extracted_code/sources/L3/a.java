package L3;

import C2.P;
import C2.y;
import H3.m;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class a implements m {

    /* renamed from: g, reason: collision with root package name */
    public static final Pattern f9664g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: a, reason: collision with root package name */
    public final boolean f9665a;

    /* renamed from: b, reason: collision with root package name */
    public final J3.b f9666b;

    /* renamed from: d, reason: collision with root package name */
    public LinkedHashMap f9668d;

    /* renamed from: e, reason: collision with root package name */
    public float f9669e = -3.4028235E38f;

    /* renamed from: f, reason: collision with root package name */
    public float f9670f = -3.4028235E38f;

    /* renamed from: c, reason: collision with root package name */
    public final y f9667c = new y();

    public a(List list) {
        if (list == null || list.isEmpty()) {
            this.f9665a = false;
            this.f9666b = null;
            return;
        }
        this.f9665a = true;
        String s6 = P.s((byte[]) list.get(0));
        P4.y.k(s6.startsWith("Format:"));
        J3.b a2 = J3.b.a(s6);
        a2.getClass();
        this.f9666b = a2;
        b(new y((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    public static int a(long j10, ArrayList arrayList, ArrayList arrayList2) {
        int i10;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i10 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j10) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j10) {
                i10 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i10, Long.valueOf(j10));
        arrayList2.add(i10, i10 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i10 - 1)));
        return i10;
    }

    public static long c(String str) {
        Matcher matcher = f9664g.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String group = matcher.group(1);
        String str2 = P.f2293a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(group) * 3600000000L);
    }

    @Override // H3.m
    public final int H() {
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(C2.y r29, java.nio.charset.Charset r30) {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L3.a.b(C2.y, java.nio.charset.Charset):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    @Override // H3.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(byte[] r44, int r45, int r46, H3.l r47, C2.InterfaceC0214g r48) {
        /*
            Method dump skipped, instructions count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L3.a.h(byte[], int, int, H3.l, C2.g):void");
    }
}
