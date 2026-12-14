package com.fingerprintjs.android.fpjs_pro_internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lkotlin/Pair;", "", "", "p0", "a", "(Ljava/util/List;)Ljava/lang/Integer;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.m0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1974m0 extends Lambda implements Function1<List<? extends Pair<? extends String, ? extends Integer>>, Integer> {

    /* renamed from: c, reason: collision with root package name */
    public static final C1974m0 f28282c = new C1974m0(1);

    /* renamed from: d, reason: collision with root package name */
    public static int f28283d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28284e = 1;

    static {
        if (((53 << 1) - 53) % 2 == 0) {
            throw null;
        }
    }

    public C1974m0() {
        super(1);
    }

    public final Integer a(List<Pair<String, Integer>> list) {
        int i10 = f28284e;
        f28283d = (((i10 | 21) << 1) - (i10 ^ 21)) % 128;
        String str = (String) list.get(0).f50799a;
        Pair<String, Integer> pair = list.get(1);
        String str2 = (String) pair.f50799a;
        int intValue = ((Number) pair.f50800b).intValue();
        if (StringsKt.G1(str)) {
            int i11 = f28283d;
            f28284e = ((i11 & 31) + (i11 | 31)) % 128;
            if (StringsKt.G1(str2)) {
                int i12 = f28283d;
                int i13 = (i12 & 51) + (i12 | 51);
                f28284e = i13 % 128;
                if (i13 % 2 != 0) {
                    return Integer.valueOf(intValue);
                }
                int i14 = 70 / 0;
                return Integer.valueOf(intValue);
            }
        }
        int i15 = f28283d + 121;
        f28284e = i15 % 128;
        if (i15 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Integer invoke(List<? extends Pair<? extends String, ? extends Integer>> list) {
        int i10 = f28284e + 95;
        f28283d = i10 % 128;
        List<? extends Pair<? extends String, ? extends Integer>> list2 = list;
        if (i10 % 2 == 0) {
            return a(list2);
        }
        a(list2);
        throw null;
    }
}
