package com.shakebugs.shake.internal;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class p5 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private final List f40970e;

    public /* synthetic */ p5(List list, int i10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? -1 : i10, (i11 & 4) != 0 ? "" : str);
    }

    public final List d() {
        return this.f40970e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(List items, int i10, String tag) {
        super(i10, 9, tag);
        Intrinsics.d(items, "items");
        Intrinsics.d(tag, "tag");
        this.f40970e = items;
    }
}
