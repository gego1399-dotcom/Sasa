package Bk;

import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public enum u {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);


    /* renamed from: b, reason: collision with root package name */
    public static final Set f2123b;

    /* renamed from: c, reason: collision with root package name */
    public static final Set f2124c;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2138a;

    static {
        u[] values = values();
        ArrayList arrayList = new ArrayList();
        for (u uVar : values) {
            if (uVar.f2138a) {
                arrayList.add(uVar);
            }
        }
        f2123b = CollectionsKt.K0(arrayList);
        f2124c = ArraysKt.o0(values());
    }

    u(boolean z5) {
        this.f2138a = z5;
    }
}
