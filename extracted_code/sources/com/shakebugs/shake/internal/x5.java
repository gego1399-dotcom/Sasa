package com.shakebugs.shake.internal;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class x5 extends AbstractC2777p0 {

    /* renamed from: e, reason: collision with root package name */
    private String f41397e;

    /* renamed from: f, reason: collision with root package name */
    private String f41398f;

    /* renamed from: g, reason: collision with root package name */
    private Integer f41399g;

    /* renamed from: h, reason: collision with root package name */
    private final List f41400h;

    /* renamed from: i, reason: collision with root package name */
    private int f41401i;

    /* renamed from: j, reason: collision with root package name */
    private Function0 f41402j;

    public /* synthetic */ x5(String str, String str2, Integer num, List list, int i10, Function0 function0, int i11, String str3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? null : num, list, i10, (i12 & 32) != 0 ? null : function0, (i12 & 64) != 0 ? -1 : i11, (i12 & 128) != 0 ? "" : str3);
    }

    public final void a(Function0 function0) {
        this.f41402j = function0;
    }

    public final List d() {
        return this.f41400h;
    }

    public final String e() {
        return this.f41397e;
    }

    public final Function0 f() {
        return this.f41402j;
    }

    public final int g() {
        return this.f41401i;
    }

    public final String h() {
        return this.f41398f;
    }

    public final Integer i() {
        return this.f41399g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(String str, String str2, Integer num, List items, int i10, Function0 function0, int i11, String tag) {
        super(i11, 2, tag);
        Intrinsics.d(items, "items");
        Intrinsics.d(tag, "tag");
        this.f41397e = str;
        this.f41398f = str2;
        this.f41399g = num;
        this.f41400h = items;
        this.f41401i = i10;
        this.f41402j = function0;
    }
}
