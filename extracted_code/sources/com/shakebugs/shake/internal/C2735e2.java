package com.shakebugs.shake.internal;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.e2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2735e2 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private List f40454e;

    /* renamed from: f, reason: collision with root package name */
    private final Function0 f40455f;

    /* renamed from: g, reason: collision with root package name */
    private final Function1 f40456g;

    /* renamed from: h, reason: collision with root package name */
    private final Function1 f40457h;

    /* renamed from: i, reason: collision with root package name */
    private final Function1 f40458i;

    /* renamed from: j, reason: collision with root package name */
    private final Function1 f40459j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2735e2(List items, Function0 function0, Function1 function1, Function1 function12, Function1 function13, Function1 function14, int i10, String tag) {
        super(i10, 4, tag);
        Intrinsics.d(items, "items");
        Intrinsics.d(tag, "tag");
        this.f40454e = items;
        this.f40455f = function0;
        this.f40456g = function1;
        this.f40457h = function12;
        this.f40458i = function13;
        this.f40459j = function14;
    }

    public final void a(List list) {
        Intrinsics.d(list, "<set-?>");
        this.f40454e = list;
    }

    public final List d() {
        return this.f40454e;
    }

    public final Function0 e() {
        return this.f40455f;
    }

    public final Function1 f() {
        return this.f40458i;
    }

    public final Function1 g() {
        return this.f40459j;
    }

    public final Function1 h() {
        return this.f40456g;
    }

    public final Function1 i() {
        return this.f40457h;
    }
}
